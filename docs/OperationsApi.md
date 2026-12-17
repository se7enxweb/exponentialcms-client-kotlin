# OperationsApi

All URIs are relative to *http://localhost*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**operationsGet**](OperationsApi.md#operationsGet) | **GET** /operations/{id} | One operation this request may call, with its input and output schema. |
| [**operationsList**](OperationsApi.md#operationsList) | **GET** /operations | The sets and operations of the contract this request may call. |


<a id="operationsGet"></a>
# **operationsGet**
> OperationsDetail operationsGet(id, ifNoneMatch)

One operation this request may call, with its input and output schema.

Optional: part of the feature set operations; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = OperationsApi()
val id : kotlin.String = id_example // kotlin.String | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : OperationsDetail = apiInstance.operationsGet(id, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling OperationsApi#operationsGet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling OperationsApi#operationsGet")
    e.printStackTrace()
}
```

### Parameters
| **id** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**OperationsDetail**](OperationsDetail.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="operationsList"></a>
# **operationsList**
> OperationsList operationsList(set, ifNoneMatch)

The sets and operations of the contract this request may call.

Optional: part of the feature set operations; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = OperationsApi()
val set : kotlin.String = set_example // kotlin.String | Only the operations of this set.
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : OperationsList = apiInstance.operationsList(set, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling OperationsApi#operationsList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling OperationsApi#operationsList")
    e.printStackTrace()
}
```

### Parameters
| **set** | **kotlin.String**| Only the operations of this set. | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**OperationsList**](OperationsList.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

