package com.identixia;

public final class FaceSdk {
    static { System.loadLibrary("identixia_face"); }

    private FaceSdk() {}

    public static native int abiVersion();
    public static native long nativeOpen(String configJson);
    public static native String nativeExecute(long ctx, String requestJson, String[] names, byte[][] parts);
    public static native void nativeClose(long ctx);
    public static native int nativeActivate(String license);

    public static void activate(String license) {
        if (nativeActivate(license) != 0) throw new IllegalStateException("license was not accepted");
    }

    public static long open(String configJson) {
        if (abiVersion() >>> 16 != 1) throw new IllegalStateException("ABI major is not 1");
        long ctx = nativeOpen(configJson);
        if (ctx == 0) throw new IllegalStateException("open failed");
        return ctx;
    }

    public static String execute(long ctx, String requestJson, String[] names, byte[][] parts) {
        return nativeExecute(ctx, requestJson, names, parts);
    }

    public static void close(long ctx) { nativeClose(ctx); }
}
