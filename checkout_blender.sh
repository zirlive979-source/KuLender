#!/usr/bin/env bash
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
BLENDER_DIR="$ROOT/blender/upstream"
if [ -d "$BLENDER_DIR/.git" ]; then
  echo "Blender source already exists at $BLENDER_DIR"
  exit 0
fi
mkdir -p "$ROOT/blender"
git clone --depth 1 https://github.com/blender/blender.git "$BLENDER_DIR"
echo "Checked out current upstream HEAD. For reproducible builds, pin a reviewed release tag or commit before building."
