#!/usr/bin/env python3
"""Writes the contract for the generator: a schema that is only allOf of one $ref (Content: allOf [ContentBase]) is
replaced by a copy of the schema it names, keeping its own description. OpenAPI Generator copies the properties of
such an allOf without their OpenAPI 3.1 nullable types, so Content would claim published, location ... are never
null. The contract in schema/ is not changed. Usage: scripts/flatten-allof.py <in.json> <out.json>"""
import copy
import json
import sys

source, target = sys.argv[1], sys.argv[2]
document = json.load(open(source))
schemas = document["components"]["schemas"]
for name, schema in list(schemas.items()):
    parts = schema.get("allOf")
    if not parts or len(parts) != 1 or "$ref" not in parts[0] or set(schema) - {"allOf", "description"}:
        continue
    base = parts[0]["$ref"].rsplit("/", 1)[-1]
    flat = copy.deepcopy(schemas[base])
    if "description" in schema:
        flat["description"] = schema["description"]
    schemas[name] = flat
    print(f"{name}: allOf [{base}] flattened")
json.dump(document, open(target, "w"), indent=2)
