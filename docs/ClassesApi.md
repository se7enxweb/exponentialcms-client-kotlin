# ClassesApi

All URIs are relative to *http://localhost*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**getClass**](ClassesApi.md#getClass) | **GET** /classes/{identifier} | One content class. |
| [**listClasses**](ClassesApi.md#listClasses) | **GET** /classes | The content classes of the API and their fields. |


<a id="getClass"></a>
# **getClass**
> ContentClass getClass(identifier, ifNoneMatch)

One content class.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = ClassesApi()
val identifier : kotlin.String = identifier_example // kotlin.String | The class identifier.
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : ContentClass = apiInstance.getClass(identifier, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ClassesApi#getClass")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ClassesApi#getClass")
    e.printStackTrace()
}
```

### Parameters
| **identifier** | **kotlin.String**| The class identifier. | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**ContentClass**](ContentClass.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="listClasses"></a>
# **listClasses**
> ContentClassList listClasses(ifNoneMatch)

The content classes of the API and their fields.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = ClassesApi()
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : ContentClassList = apiInstance.listClasses(ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ClassesApi#listClasses")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ClassesApi#listClasses")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**ContentClassList**](ContentClassList.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

