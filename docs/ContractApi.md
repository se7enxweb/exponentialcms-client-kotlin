# ContractApi

All URIs are relative to *http://localhost*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**getOpenApiDocument**](ContractApi.md#getOpenApiDocument) | **GET** /openapi.json | This document (also at /api/openapi.json). |
| [**getVersion**](ContractApi.md#getVersion) | **GET** /version | The API version, the kernel version and the schema hashes. |


<a id="getOpenApiDocument"></a>
# **getOpenApiDocument**
> kotlinx.serialization.json.JsonElement getOpenApiDocument(ifNoneMatch)

This document (also at /api/openapi.json).

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = ContractApi()
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : kotlinx.serialization.json.JsonElement = apiInstance.getOpenApiDocument(ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ContractApi#getOpenApiDocument")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ContractApi#getOpenApiDocument")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**kotlinx.serialization.json.JsonElement**](kotlinx.serialization.json.JsonElement.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="getVersion"></a>
# **getVersion**
> Version getVersion(ifNoneMatch)

The API version, the kernel version and the schema hashes.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = ContractApi()
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : Version = apiInstance.getVersion(ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ContractApi#getVersion")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ContractApi#getVersion")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**Version**](Version.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

