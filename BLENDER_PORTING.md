# Blender Core Android porting plan

## Non-negotiable rule
Use upstream Blender source and its actual data model / operators / Python API. Do not replace it with Three.js, a custom toy mesh editor, or a UI mockup and call that Blender.

## Stages
1. **Upstream audit** — pin a Blender release/commit; enumerate platform assumptions, third-party libraries, Python, OpenGL/Vulkan, windowing, audio, and filesystem dependencies.
2. **Android platform layer** — implement Android entry point, lifecycle, touch/input mapping, surface handling, asset/data paths, and graphics context.
3. **Dependency cross-build** — build every required dependency for Android ABIs with a consistent NDK toolchain.
4. **Core build** — configure and compile the relevant Blender source modules; resolve unsupported desktop APIs. A desktop `libblender` is not an Android library.
5. **Viewport and editor integration** — render through the real Blender viewport pipeline and map touch gestures to Blender operators and editors.
6. **Python and extensions** — package a compatible Python runtime and Blender modules; define add-on compatibility.
7. **Project IO** — validate `.blend` open/save round trips and external asset paths.
8. **Render / animation** — validate supported render engines and animation workflows; document unsupported features honestly.
9. **MCP** — expose narrow typed tools that call Blender APIs. Require confirmation for destructive operations and script execution.

## Acceptance tests
- Open a real `.blend` made by desktop Blender.
- Inspect and edit an actual mesh using Blender data structures/operators.
- Add and apply a real Blender modifier.
- Save and reopen `.blend` with changes preserved.
- Run a controlled Python operation through Blender's Python API.
- Render a scene using an actually compiled supported render engine.
- Repeat on each declared Android ABI/device class.

## Build host note
A Linux CI runner or workstation with substantial RAM, disk, and build time is the practical route. An Android phone can be used to edit source and install/test APKs, but should not be assumed capable of building the entire Blender dependency stack locally.
