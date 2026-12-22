# Android build

## CI

GitHub Actions installs JDK 17, Gradle 8.9, Android API 35, Build Tools 35.0.0,
CMake 3.22.1, and NDK 27.2.12479018, then runs `gradle assembleDebug`.

## Local requirements

- JDK 17
- Gradle 8.9
- Android SDK Platform 35
- Android Build Tools 35.0.0
- Android NDK 27.2.12479018
- CMake 3.22.1

The debug APK output is `app/build/outputs/apk/debug/app-debug.apk`.
Only `arm64-v8a` is currently configured.
