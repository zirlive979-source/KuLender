# KuLender product scope

## Product direction
A full professional 3D creation application for Android, based on the real Blender source tree and data model. High resource use is acceptable; correctness and feature depth take priority over a tiny APK.

## Core requirements
- Real Blender scene, object, mesh, edit-mode, modifier, material/node, animation, camera, lighting and rendering systems.
- Native `.blend` load/save with round-trip tests.
- Touch-first mobile UI for viewport navigation, selection, transform gizmos, outliner, properties, timeline, node/material editing and file browser.
- Python integration using Blender's actual `bpy` API.
- Extension/add-on architecture with compatibility declarations.
- MCP bridge to the live Blender process, with permissions and confirmations for destructive or script execution actions.
- Android-first release; iOS/iPadOS is a later platform target and may use Objective-C++ bridge code.
- C, C++, Python, CMake, Kotlin/Java, JNI, Gradle, shader languages and platform-specific code where required.

## Roblox creation workflow
- Native import/export for `.rbxl`, `.rbxlx`, `.rbxm`, `.rbxmx`.
- Export selected mesh/model or whole place.
- Import Roblox models and places into a structured scene hierarchy.
- Roblox material, transform, mesh and hierarchy conversion.
- Luau script text preservation as Script / LocalScript / ModuleScript instances; no automatic execution.
- Explicit compatibility report for features that cannot map exactly.

## Quality gates
No feature is marked complete until it has automated tests and real-file validation. For Roblox formats, test with files saved by Roblox Studio and validate re-opening in Studio. For Blender, test with real `.blend` projects and Blender's own APIs.
