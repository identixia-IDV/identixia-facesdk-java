# Identixia FaceSDK for Java

Java and JNI SDK for face recognition, liveness detection, and biometric verification on server and desktop.

<!-- identixia-sample-links -->
See the [Identixia Face SDK sample apps](https://github.com/identixia-IDV/identixia-face-samples) for platform examples and [release downloads](https://github.com/identixia-IDV/identixia-face-samples/releases).

```xml
<dependency>
  <groupId>com.identixia</groupId>
  <artifactId>facesdk-native</artifactId>
  <version>2.0.4</version>
</dependency>
```

Put the SDK JNI library on `java.library.path`.

## Models, license, and grant

This package does not contain models. Download the edition you licensed:

```
https://downloads.identixia.com/facesdk/2.0.4/models/
```

Ship `catalog.ixm`, the model files, `license.txt`, and `grant.json` with the app or server.
A license key is required to open the models.
