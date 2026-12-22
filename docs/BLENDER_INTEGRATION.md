# Blender integration plan

This repository does not bundle Blender source code or claim to be a Blender Android port.

Recommended integration sequence:
1. Pin an upstream Blender release/commit and record it in this document.
2. Review upstream licensing, platform requirements, build dependencies, and patches.
3. Establish a reproducible Linux/Android cross-build environment.
4. Build the required Blender libraries for Android arm64.
5. Create a dedicated adapter layer; avoid exposing unstable Blender internals directly to Kotlin.
6. Implement file open/save, scene lifecycle, viewport drawing, input mapping, and resource cleanup.
7. Test with real `.blend` projects on physical Android devices.

Keep local patches in `blender/patches/` and document each patch with its reason and upstream status.
