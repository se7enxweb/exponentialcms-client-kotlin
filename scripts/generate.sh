#!/usr/bin/env bash
# Generates the client from schema/exponential-$CONTRACT.openapi.json with OpenAPI Generator (the pinned image below)
# into build/openapi/, then copies the generated sources into client/ and the generated reference into docs/.
# Never edit the generated files (client/src/main/kotlin/earth/exponential/client/{apis,models,infrastructure},
# docs/, .openapi-generator/): change the generator settings in openapi-generator.yaml and run this again.
# The hand-written parts (ExponentialClient.kt, ExponentialApiException.kt, the tests, the sample) are not touched.
set -euo pipefail
cd "$(dirname "$0")/.."
# CONTRACT=core|extended picks the kernel document (scripts/sync-contract.sh); default extended
CONTRACT=${CONTRACT:-extended}
case "$CONTRACT" in core|extended) ;; *) echo "FAIL CONTRACT=$CONTRACT: use core or extended" >&2; exit 1 ;; esac
IMAGE=docker.io/openapitools/openapi-generator-cli:v7.17.0
out=build/openapi
rm -rf "$out"
mkdir -p "$out"
python3 scripts/flatten-allof.py schema/exponential-$CONTRACT.openapi.json "$out/contract.json"
# A free-form value (the fields of a content, additional properties) is a kotlinx.serialization JsonElement:
# kotlin.Any has no serializer.
# NORMALIZE_31SPEC: OpenAPI 3.1 nullable types (["string", "null"]) become nullable before generation;
# flatten-allof.py keeps them for Content (allOf [ContentBase]) as well.
docker run --rm -u "$(id -u):$(id -g)" -v "$PWD:/w" "$IMAGE" generate --skip-validate-spec \
  --openapi-normalizer NORMALIZE_31SPEC=true \
  -i "/w/$out/contract.json" -g kotlin -c /w/openapi-generator.yaml -o "/w/$out" \
  --type-mappings AnyType=JsonElement,object=JsonElement --import-mappings JsonElement=kotlinx.serialization.json.JsonElement
src="$out/src/main/kotlin/earth/exponential/client"
dst=client/src/main/kotlin/earth/exponential/client
mkdir -p "$dst"
for part in apis models infrastructure; do
  rm -rf "${dst:?}/$part"
  cp -R "$src/$part" "$dst/$part"
done
rm -rf docs .openapi-generator
cp -R "$out/docs" docs
cp -R "$out/.openapi-generator" .openapi-generator
echo "PASS generated with $(cat .openapi-generator/VERSION)"
