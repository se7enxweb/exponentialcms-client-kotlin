# CacheApi

All URIs are relative to *http://localhost*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**cachePurge**](CacheApi.md#cachePurge) | **POST** /cache/purge | Purges Exponential&#39;s HTTP caches by cache tags (or all); dryRun only reports what would be purged. |
| [**cacheStatus**](CacheApi.md#cacheStatus) | **GET** /cache/status | The role-aware HTTP cache (hits, misses, stores) and the API&#39;s response cache. |


<a id="cachePurge"></a>
# **cachePurge**
> CachePurge cachePurge(cachePurgeRequest)

Purges Exponential&#39;s HTTP caches by cache tags (or all); dryRun only reports what would be purged.

Optional: part of the feature set cache; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = CacheApi()
val cachePurgeRequest : CachePurgeRequest =  // CachePurgeRequest | 
try {
    val result : CachePurge = apiInstance.cachePurge(cachePurgeRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling CacheApi#cachePurge")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling CacheApi#cachePurge")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **cachePurgeRequest** | [**CachePurgeRequest**](CachePurgeRequest.md)|  | [optional] |

### Return type

[**CachePurge**](CachePurge.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="cacheStatus"></a>
# **cacheStatus**
> CacheStatus cacheStatus(ifNoneMatch)

The role-aware HTTP cache (hits, misses, stores) and the API&#39;s response cache.

Optional: part of the feature set cache; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = CacheApi()
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : CacheStatus = apiInstance.cacheStatus(ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling CacheApi#cacheStatus")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling CacheApi#cacheStatus")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**CacheStatus**](CacheStatus.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

