#!/usr/bin/env bash
# Compile le cœur métier au JDK seul. Les tests s'exécutent avec Maven : `mvn verify`.
set -euo pipefail
cd "$(dirname "$0")/.."
OUT="$(mktemp -d)"; trap 'rm -rf "$OUT"' EXIT
javac --release 21 -d "$OUT" $(find refund-domain/src/main/java refund-application/src/main/java -name '*.java' | sort)
echo "OK : cœur compilé"
