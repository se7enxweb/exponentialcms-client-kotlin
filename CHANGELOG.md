# Changelog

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
