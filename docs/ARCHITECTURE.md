# Architecture

## Current implementation

- `app`: Android application shell.
- `NativeBridge.kt`: Kotlin JNI declaration and safe library loading.
- `native_bridge.cpp`: minimal native status function.
- `app/src/main/cpp/CMakeLists.txt`: builds the native shared library.
- `.github/workflows/android.yml`: builds a debug APK on GitHub Actions.

## Planned engine integration

The real Blender source tree should be integrated as an isolated upstream dependency.
Do not copy random Blender binaries or treat a placeholder library as Blender.

Before enabling the engine:
1. Select and document a specific Blender upstream release/commit.
2. Review Blender's Android/platform support and dependency requirements.
3. Build compatible dependencies for Android arm64.
4. Port or adapt required platform abstractions.
5. Expose a narrow, versioned C/C++ interface to Kotlin through JNI.
6. Add automated smoke tests and verify an actual `.blend` file can be opened and saved.

A successful Android shell build is not proof that Blender Core is running.
