# Changelog

## 0.0.3

- Updated: `ExponentialClient.resolve` sends the address as both `urlAlias` and `path`. 0.0.2 sent only `urlAlias`,
  which installations on a kernel before the 6.0.15 contract do not know (they answer "path is required"); the kernel
  takes `urlAlias` when both are sent.

## 0.0.2

- Updated: The client is generated from the kernel's extended contract `share/api/exponential-extended.openapi.json`
  (schema `50720e4973cc`, se7enxweb/exponential `d867300022`), every kernel feature set, instead of the core document (schema
  `da5fb4df49c5`). The scripts take `CONTRACT=core|extended`; this client defaults to extended.
- Added: The operations of the editorial, media and access feature sets (drafts, versions, diff, locks, locations,
  translations, approval, scheduling, preview tokens, uploads, image aliases and focal points, access checks) and every
  other kernel feature set of the extended contract.
- Updated: `GET /resolve` takes `urlAlias`; `path` is deprecated and still accepted.
- Updated: `Content` is one object schema instead of an `allOf`, every cacheable GET takes `If-None-Match`, and eztags
  fields carry `<field>_tags`.
- Updated: `ExponentialClient.resolve` sends the address as `urlAlias` (before: `path`), and passes no `If-None-Match`
  where the generated operations now take one (version, children, search, classes).
- Updated: `Content` follows the contract without `allOf`: `fields` is one `JsonElement` (a JSON object; read it with
  `fields.jsonObject`), and the values the contract allows to be null (`published`, `url`, `location` ...) are nullable.

## 0.0.1

- Added: The Kotlin and Java client of the content REST API `/api/content/v1`, generated from the kernel's core
  contract (OpenAPI 3.1, schema da5fb4df49c5) with OpenAPI Generator 7.17.0 (jvm-okhttp4, kotlinx.serialization),
  for Android API 24+ and Java 11+.
- Added: `ExponentialClient`: `suspend` functions for Kotlin, `CompletableFuture` variants with overloads for Java,
  conditional requests (`ExponentialResponse`) and RFC 9457 problems as `ExponentialApiException`.
- Added: A tiny Android reader app (`sample-android`) built in CI.
- Added: CI validates the contract, checks that the generated client is current, tests on JDK 11 and 21 (Kotlin and
  Java callers, MockWebServer) and builds the Android sample; the Contract workflow regenerates the client from the
  kernel's current contract and opens a pull request; the release workflow publishes a tag to GitHub Releases,
  GitHub Packages and (once set up) Maven Central.
