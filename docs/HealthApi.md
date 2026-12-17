# HealthApi

All URIs are relative to *http://localhost*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**healthLive**](HealthApi.md#healthLive) | **GET** /health/live | Whether the site answers at all (no database). |
| [**healthReady**](HealthApi.md#healthReady) | **GET** /health/ready | Whether the site can serve: database, var, cache and storage. |
| [**healthStatus**](HealthApi.md#healthStatus) | **GET** /health/status | Versions, contract hashes, extensions, job queue, webhooks and search engine. |


<a id="healthLive"></a>
# **healthLive**
> HealthLive healthLive(ifNoneMatch)

Whether the site answers at all (no database).

Optional: part of the feature set health; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = HealthApi()
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : HealthLive = apiInstance.healthLive(ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling HealthApi#healthLive")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling HealthApi#healthLive")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**HealthLive**](HealthLive.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="healthReady"></a>
# **healthReady**
> HealthReady healthReady(ifNoneMatch)

Whether the site can serve: database, var, cache and storage.

Answers 503 (unavailable) when a check fails. The checks are listed by name for users with setup/system_info only. Optional: part of the feature set health; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = HealthApi()
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : HealthReady = apiInstance.healthReady(ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling HealthApi#healthReady")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling HealthApi#healthReady")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**HealthReady**](HealthReady.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="healthStatus"></a>
# **healthStatus**
> HealthStatus healthStatus(ifNoneMatch)

Versions, contract hashes, extensions, job queue, webhooks and search engine.

Optional: part of the feature set health; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = HealthApi()
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : HealthStatus = apiInstance.healthStatus(ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling HealthApi#healthStatus")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling HealthApi#healthStatus")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**HealthStatus**](HealthStatus.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

