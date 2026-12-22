# KuLender ↔ Roblox interchange

KuLender will support Roblox project interchange as a first-class workflow, alongside native `.blend` projects.

## Required file types

| Extension | Meaning | KuLender operation |
|---|---|---|
| `.rbxl` | Binary Roblox place | Import/export complete place hierarchy |
| `.rbxlx` | XML Roblox place | Import/export complete place hierarchy |
| `.rbxm` | Binary Roblox model | Import/export selected model or collection |
| `.rbxmx` | XML Roblox model | Import/export selected model or collection |
| `.obj`, `.fbx`, `.glb`, `.gltf` | 3D interchange | Import/export geometry and supported materials |

## Architecture

`Blender Scene` → `Roblox Scene Adapter` → `Roblox Instance Graph` → `Format backend`

The adapter must not write Roblox files by renaming a `.blend`, `.obj`, or `.glb` file. It must build a valid Roblox instance tree and serialize it using a format-aware implementation.

Recommended separation:
- `roblox_types`: typed Roblox instance/property representation.
- `roblox_scene_adapter`: maps Blender objects, collections, meshes, transforms, materials and supported metadata to Roblox instances.
- `roblox_xml`: `.rbxlx` / `.rbxmx` XML reader and writer.
- `roblox_binary`: `.rbxl` / `.rbxm` binary reader and writer.
- `roblox_validation`: validates required properties, references, IDs, and serialization round trips.

A Rust interoperability layer is a strong candidate for the binary/XML backends, with a narrow C ABI exposed to the C++ Blender integration. Pin and audit dependency versions before production use. The binary and XML formats are community-documented / reverse-engineered, not a public official Roblox SDK contract; test against files created by Roblox Studio.

## Blender-to-Roblox mapping

| Blender concept | Roblox target | Notes |
|---|---|---|
| Collection | Model / Folder | Hierarchy and names preserved |
| Mesh object | MeshPart or supported Part | Mesh asset conversion may be required |
| Empty | Folder / Attachment / pivot helper | User chooses mapping |
| Material | Material + supported SurfaceAppearance data | Not every Blender shader node has a Roblox equivalent |
| Camera | Camera-like metadata / export preset | Roblox scene camera semantics differ |
| Armature / animation | Rig / animation asset pipeline | Requires dedicated rig and animation conversion |
| Text object | TextLabel / BillboardGui / geometry | Explicit export choice |
| Blender modifiers | Applied mesh result | Preserve live modifier stack only in `.blend` |
| Python scripts | Not automatically converted | Blender Python is not Luau |
| Luau source | Script / LocalScript / ModuleScript | Preserve source as text; do not execute on import |

## Export profiles

1. **Model export** — selected object(s) or collection to `.rbxm` / `.rbxmx`.
2. **Place export** — complete Roblox hierarchy to `.rbxl` / `.rbxlx`.
3. **Geometry export** — selected meshes to `.fbx`, `.glb`, `.gltf`, or `.obj`.
4. **Round-trip validation** — export, reopen with the matching reader, compare hierarchy and supported properties.

## Data-loss reporting

Every export must show a report:
- converted successfully
- approximated / baked
- unsupported and omitted
- requires external mesh or texture asset upload

Never silently claim that Blender procedural materials, geometry nodes, constraints, modifiers, rigging, or Python scripts are fully represented in Roblox.
