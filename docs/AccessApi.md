# AccessApi

All URIs are relative to *http://localhost*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**accessCapabilities**](AccessApi.md#accessCapabilities) | **GET** /access/capabilities | What the requester may do with each node: read, edit, remove, hide, move, locations, create (which classes), translate (which languages). |
| [**accessCheck**](AccessApi.md#accessCheck) | **GET** /access/check | Whether the requester holds module functions (content/create, shop/buy ...): yes, limited or no. |


<a id="accessCapabilities"></a>
# **accessCapabilities**
> AccessCapabilities accessCapabilities(nodeIds, ifNoneMatch)

What the requester may do with each node: read, edit, remove, hide, move, locations, create (which classes), translate (which languages).

Optional: part of the feature set access; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = AccessApi()
val nodeIds : kotlin.collections.List<kotlin.Int> =  // kotlin.collections.List<kotlin.Int> | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : AccessCapabilities = apiInstance.accessCapabilities(nodeIds, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AccessApi#accessCapabilities")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AccessApi#accessCapabilities")
    e.printStackTrace()
}
```

### Parameters
| **nodeIds** | [**kotlin.collections.List&lt;kotlin.Int&gt;**](kotlin.Int.md)|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**AccessCapabilities**](AccessCapabilities.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="accessCheck"></a>
# **accessCheck**
> AccessChecks accessCheck(functions, ifNoneMatch)

Whether the requester holds module functions (content/create, shop/buy ...): yes, limited or no.

Optional: part of the feature set access; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = AccessApi()
val functions : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | module/function pairs.
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : AccessChecks = apiInstance.accessCheck(functions, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AccessApi#accessCheck")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AccessApi#accessCheck")
    e.printStackTrace()
}
```

### Parameters
| **functions** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| module/function pairs. | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**AccessChecks**](AccessChecks.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

