#!/bin/bash
# Uso: ./capture.sh [name] [segundos de espera]
dir="$(cd "$(dirname "$0")" && pwd)"
mkdir -p "$dir/screenshots"
out="$dir/screenshots/${1:-screenshot}-$(date +%Y%m%d-%H%M%S).png"
export SALIDA="$(wslpath -w "$dir/screenshots")\\$(basename "$out")" ESPERA="${2:-8}"
export WSLENV="SALIDA:ESPERA${WSLENV:+:$WSLENV}"
powershell.exe -NoProfile -Command "$(cat "$dir/capture.ps1")"
[ -s "$out" ] && echo "Guardada: $out" || { echo "No se pudo capturar"; exit 1; }
