#!/usr/bin/env bash
# Builds, tests, scans with SonarQube and saves the findings.
# Usage: ./scan.sh vulnerable|fixed
set -euo pipefail
cd "$(dirname "$0")"
version="${1:?Usage: ./scan.sh vulnerable|fixed}"
case "$version" in vulnerable|fixed) ;; *) echo "Usage: ./scan.sh vulnerable|fixed" >&2; exit 1 ;; esac
project="bank-a01-$version"
host=http://localhost:9001

echo "Compilando y probando (descarga dependencias, puede tardar)..."
docker run --rm -u "$(id -u):$(id -g)" -e MAVEN_CONFIG=/tmp/.m2 -v "$PWD/$version/api:/app" -w /app maven:3.9-eclipse-temurin-25 \
  mvn -q -B -Duser.home=/tmp -Dmaven.repo.local=/tmp/m2 clean package dependency:copy-dependencies

if [ -z "${SONAR_TOKEN:-}" ]; then
  read -rsp "Token de SonarQube: " SONAR_TOKEN
  echo
fi
export SONAR_TOKEN

docker run --rm --network host -e SONAR_HOST_URL="$host" -e SONAR_TOKEN \
  -v "$PWD/$version:/usr/src" sonarsource/sonar-scanner-cli -Dsonar.qualitygate.wait=true \
  || echo "El scanner termino con error (puede ser el Quality Gate): revise la salida."

mkdir -p evidence
# The token reaches curl through a descriptor so it never shows in the process list.
query() { curl -sf -K <(printf 'user = "%s:"\n' "$SONAR_TOKEN") "$host/$1"; }
{
  query "api/issues/search?componentKeys=$project&resolved=false&ps=100" | python3 -I -c '
import json, sys
for i in json.load(sys.stdin)["issues"]:
    print(i["rule"], i.get("severity"), i["component"].split(":")[-1], i.get("line"), i["message"], sep=" | ")'
  echo "--- hotspots"
  query "api/hotspots/search?project=$project&ps=100" | python3 -I -c '
import json, sys
for h in json.load(sys.stdin)["hotspots"]:
    print(h["ruleKey"], h["status"], h["component"].split(":")[-1], h.get("line"), h["message"], sep=" | ")'
  echo "--- quality gate"
  query "api/qualitygates/project_status?projectKey=$project" | python3 -I -c '
import json, sys
g = json.load(sys.stdin)["projectStatus"]
print(g["status"])
for c in g.get("conditions", []):
    print(c["metricKey"], c["status"], c.get("actualValue"), sep=" | ")'
  echo "--- measures"
  query "api/measures/component?component=$project&metricKeys=software_quality_security_issues,software_quality_reliability_issues,software_quality_maintainability_issues,security_hotspots,coverage,ncloc" | python3 -I -c '
import json, sys
for m in json.load(sys.stdin)["component"]["measures"]:
    print(m["metric"], m.get("value"), sep=" | ")'
} | tee "evidence/sonar-$version.txt"
