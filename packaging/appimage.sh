#!/bin/bash
# Usage: appimage.sh <app folder> <appimagetool> <runtime file> <out folder>
set -euo pipefail
top="$(cd "$(dirname "$0")/.." && pwd)"; version="$(sed -n 's/\r$//;s/^app\.version=//p' "$top/gradle.properties")"; dir="$(mktemp -d)/BloodyMusic.AppDir"
mkdir -p "$dir/usr/share/icons/hicolor/256x256/apps"; cp -r "$1/." "$dir/usr/"; cp "$top/packaging/bloody-music.desktop" "$dir/"; cp "$top/desktop/icons/256.png" "$dir/bloody-music.png"; cp "$top/desktop/icons/256.png" "$dir/usr/share/icons/hicolor/256x256/apps/bloody-music.png"
printf '#!/bin/sh\nexec "$(dirname "$(readlink -f "$0")")/usr/bin/Bloody Music" "$@"\n' > "$dir/AppRun"; chmod 755 "$dir/AppRun"; mkdir -p "$4"
ARCH=x86_64 "$2" --appimage-extract-and-run --no-appstream --runtime-file "$3" "$dir" "$4/BloodyMusic-$version-Linux-x86_64.AppImage"
