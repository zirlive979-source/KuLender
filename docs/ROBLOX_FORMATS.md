# Roblox format interoperability

Planned formats:
- Place: `.rbxl` (binary), `.rbxlx` (XML)
- Model: `.rbxm` (binary), `.rbxmx` (XML)

Implementation is **not present yet**. A valid implementation must parse and serialize the
actual Roblox file structures, preserve supported instances/properties/references, validate
input, and include compatibility fixtures. Never implement this by changing file extensions.

Suggested modules:
- `roblox/parser`: format detection and safe parsing.
- `roblox/model`: normalized scene representation.
- `roblox/importer`: conversion to Blender data.
- `roblox/exporter`: conversion from Blender data.
- `roblox/tests`: fixtures and round-trip tests.
