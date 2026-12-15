plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "com.taher.aicamera"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.taher.aicamera"
        minSdk = 29
        targetSdk = 35
        versionCode = 5
        versionName = "0.5"
    }
}
dependencies {
    val camerax = "1.4.2"
    implementation("androidx.core:core-ktx:1.15.0")
    implementation("androidx.activity:activity-ktx:1.10.0")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("androidx.camera:camera-core:$camerax")
    implementation("androidx.camera:camera-camera2:$camerax")
    implementation("androidx.camera:camera-lifecycle:$camerax")
    implementation("androidx.camera:camera-view:$camerax")
    // Bundled on-device ML Kit model: scene/image labeling works without a cloud upload.
    implementation("androidx.exifinterface:exifinterface:1.3.7")
    implementation("com.google.mlkit:image-labeling:17.0.9")
    // Google LiteRT runtime (TensorFlow Lite successor)
    implementation("com.google.ai.edge.litert:litert:1.4.1")
}
