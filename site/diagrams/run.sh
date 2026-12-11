#!/usr/bin/env bash
# Regenera los diagramas de archify. Uso (desde site/): bash diagrams/run.sh [ARCHIFY_DIR]
set -u
A="${1:-$HOME/.claude/plugins/synced/00ffe9a6-cc62-4290-a7cc-906fd12ac1e5_87bbca1a-dde6-41a6-8cad-7be90088aba1/archify/skills/archify}"
cd "$(dirname "$0")/.."
python3 diagrams/build.py
rm -rf public/diagrams && mkdir -p public/diagrams
declare -A TYPE=( [web-architecture]=architecture [defense-layers]=tree [breach-lifecycle]=timeline [rosi-calculation]=dataflow
  [ssdlc-phases]=workflow [devsecops-toolchain]=workflow [risk-treatment]=workflow [samm-structure]=tree [microsoft-sdl]=tree [asvs-structure]=tree )
fail=0
for slug in "${!TYPE[@]}"; do for lang in es en; do
  out=$(node "$A/bin/archify.mjs" finalize "${TYPE[$slug]}" "diagrams/$slug/$lang.json" "public/diagrams/$slug.$lang.html" --quality showcase --json 2>&1)
  rc=$?
  if [ $rc -ne 0 ]; then fail=1; echo "FAIL $slug.$lang"; echo "$out" | head -c 1500; echo; else echo "ok   $slug.$lang"; fi
done; done
exit $fail
