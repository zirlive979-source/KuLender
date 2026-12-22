# KuLender MCP bridge — contract

MCP tools operate on the live Blender process through Blender's real Python API, not a parallel fake scene model.

## Read-only tools
- `scene_summary`
- `list_objects`
- `get_object_transform`
- `get_mesh_statistics`
- `inspect_material_nodes`

## Write tools (confirmation required)
- `create_object`
- `set_transform`
- `add_modifier`
- `apply_modifier`
- `import_asset`
- `export_blend_file`
- `export_roblox_model`
- `export_roblox_place`

## High-risk tools
- arbitrary Python execution
- deleting objects / collections
- overwriting project files
- running external converters

These require explicit user confirmation, scoped paths, and audit logging. Do not expose arbitrary shell execution through MCP. Roblox exports must go through the Roblox Scene Adapter and validated serializers.
