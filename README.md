# KuLender

**KuLender** is an open-source, Android-first 3D application project intended to integrate the
real [Blender](https://www.blender.org/) engine and provide a mobile-friendly workflow.

> **Project status: early development scaffold.** This repository currently contains an Android
> application shell, a small JNI/C++ native bridge, build automation, and architecture documents.
> It does **not** contain Blender source code, a Blender port, a production 3D viewport, or working
> Roblox file import/export yet.

## Goals

- Android-first application with a touch-oriented editor interface.
- Native C/C++ integration through JNI.
- CMake-based native build.
- Future integration of the actual Blender source tree and Python API.
- Future Roblox place/model interoperability: `.rbxl`, `.rbxlx`, `.rbxm`, `.rbxmx`.
- Future MCP bridge with explicit permission checks for operations that modify projects or execute scripts.

## Technology

| Area | Technology |
|---|---|
| Android app | Kotlin |
| Native bridge | C++ / JNI |
| Native build | CMake |
| Android build | Gradle |
| Planned 3D core | Blender source code |
| Planned scripting | Blender Python API |
| Planned graphics integration | Blender-supported graphics backends |
| Planned AI integration | MCP |

## Repository layout

```text
KuLender/
├── .github/workflows/android.yml
├── app/
│   └── src/main/
│       ├── cpp/
│       │   ├── CMakeLists.txt
│       │   └── native_bridge.cpp
│       ├── java/com/kulender/app/
│       │   ├── MainActivity.kt
│       │   └── NativeBridge.kt
│       └── AndroidManifest.xml
├── blender/                  # Integration notes; Blender source is not vendored
├── docs/
├── roblox/                   # Format implementation plan; not implemented yet
├── settings.gradle.kts
├── build.gradle.kts
└── README.md
```

## Build on GitHub

1. Create a new GitHub repository named `KuLender`.
2. Upload/push the contents of this folder to the repository root.
3. Open **Actions** and allow GitHub Actions if prompted.
4. Run **Android CI** or push a commit to `main`.
5. Download the generated `KuLender-debug-apk` artifact from the workflow run.

The workflow installs Android SDK components and CMake on GitHub's hosted Ubuntu runner.
It does not depend on the SDK layout on your Android device.

## Build locally

Requirements:
- JDK 17
- Android SDK Platform 35
- Android Build Tools 35.0.0
- Android NDK `27.2.12479018`
- CMake 3.22.1
- Gradle 8.9

Set `ANDROID_HOME` to your SDK path and use Gradle 8.9:

```bash
export JAVA_HOME=/path/to/jdk-17
export ANDROID_HOME=/path/to/android-sdk
export PATH="$JAVA_HOME/bin:$PATH"
gradle assembleDebug
```

The APK is produced at:

```text
app/build/outputs/apk/debug/app-debug.apk
```

## Development principles

- Do not describe placeholder functionality as implemented.
- Do not rename unrelated files and claim they are valid Blender or Roblox files.
- Keep Blender integration isolated in its own module and document upstream changes.
- Validate imported files and keep script execution behind explicit user permission.
- Add tests before marking import/export or native engine features as complete.

## License

The project scaffold is licensed under GNU GPL v3 or later. See [LICENSE](LICENSE).
Blender is a separate upstream project; when integrating or distributing Blender components,
follow Blender's license notices and comply with all applicable GPL obligations.
