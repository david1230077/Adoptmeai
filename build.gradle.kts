plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "com.david.adoptmeai"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.david.adoptmeai"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "0.1"
    }
}
