plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "com.kulender.app"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.kulender.app"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "0.1.0-foundation"
        externalNativeBuild {
            cmake { cppFlags += listOf("-std=c++20", "-fexceptions", "-frtti") }
        }
    }
    externalNativeBuild { cmake { path = file("../native/CMakeLists.txt"); version = "3.22.1" } }
}
