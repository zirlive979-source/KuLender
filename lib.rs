//! KuLender Roblox interchange bridge.
//!
//! This is an integration boundary, not yet a serializer. Implement the typed
//! instance graph and format backends here, then expose a stable C ABI to JNI
//! and the Blender C++ adapter. Never write a Roblox extension around unrelated
//! file bytes.

#[derive(Debug, Clone, Copy)]
pub enum RobloxFileKind {
    PlaceBinary, // .rbxl
    PlaceXml,    // .rbxlx
    ModelBinary, // .rbxm
    ModelXml,    // .rbxmx
}

#[derive(Debug)]
pub enum BridgeError {
    NotImplemented,
    InvalidInput,
    UnsupportedFeature,
}

/// Deliberately fails closed until a real parser/writer is implemented.
pub fn validate_backend_ready() -> Result<(), BridgeError> {
    Err(BridgeError::NotImplemented)
}
