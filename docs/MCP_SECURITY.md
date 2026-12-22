# MCP security model

MCP integration is planned and is not implemented in this scaffold.

Required safeguards:
- Read-only tools by default.
- Explicit confirmation before deleting, overwriting, exporting, or changing a project.
- Script execution disabled until the user grants permission.
- Clear display of tool name, arguments, and affected project.
- Restrict file access to user-selected project directories.
- Validate paths and reject traversal outside approved roots.
- Log actions locally without storing secrets.
