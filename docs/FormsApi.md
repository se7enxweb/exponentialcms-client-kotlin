# FormsApi

All URIs are relative to *http://localhost*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**formsDefinition**](FormsApi.md#formsDefinition) | **GET** /forms/forms/{nodeId} | The fields of a form, its rules (anonymous, unique) and the JSON Schema of a submission. |
| [**formsSubmissions**](FormsApi.md#formsSubmissions) | **GET** /forms/forms/{nodeId}/submissions | The submissions of a form, newest first. |
| [**formsSubmit**](FormsApi.md#formsSubmit) | **POST** /forms/forms/{nodeId}/submissions | Submit a form as the form view does: its rules, the datatypes&#39; validation, the collector&#39;s mail. |


<a id="formsDefinition"></a>
# **formsDefinition**
> FormsDefinition formsDefinition(nodeId, ifNoneMatch)

The fields of a form, its rules (anonymous, unique) and the JSON Schema of a submission.

Optional: part of the feature set forms; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = FormsApi()
val nodeId : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : FormsDefinition = apiInstance.formsDefinition(nodeId, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling FormsApi#formsDefinition")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling FormsApi#formsDefinition")
    e.printStackTrace()
}
```

### Parameters
| **nodeId** | **kotlin.Int**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**FormsDefinition**](FormsDefinition.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="formsSubmissions"></a>
# **formsSubmissions**
> FormsSubmissions formsSubmissions(nodeId, limit, offset, ifNoneMatch)

The submissions of a form, newest first.

Optional: part of the feature set forms; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = FormsApi()
val nodeId : kotlin.Int = 56 // kotlin.Int | 
val limit : kotlin.Int = 56 // kotlin.Int | 
val offset : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : FormsSubmissions = apiInstance.formsSubmissions(nodeId, limit, offset, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling FormsApi#formsSubmissions")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling FormsApi#formsSubmissions")
    e.printStackTrace()
}
```

### Parameters
| **nodeId** | **kotlin.Int**|  | |
| **limit** | **kotlin.Int**|  | [optional] [default to 25] |
| **offset** | **kotlin.Int**|  | [optional] [default to 0] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**FormsSubmissions**](FormsSubmissions.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="formsSubmit"></a>
# **formsSubmit**
> FormsSubmitted formsSubmit(nodeId, formsSubmitRequest)

Submit a form as the form view does: its rules, the datatypes&#39; validation, the collector&#39;s mail.

Optional: part of the feature set forms; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = FormsApi()
val nodeId : kotlin.Int = 56 // kotlin.Int | 
val formsSubmitRequest : FormsSubmitRequest =  // FormsSubmitRequest | 
try {
    val result : FormsSubmitted = apiInstance.formsSubmit(nodeId, formsSubmitRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling FormsApi#formsSubmit")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling FormsApi#formsSubmit")
    e.printStackTrace()
}
```

### Parameters
| **nodeId** | **kotlin.Int**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **formsSubmitRequest** | [**FormsSubmitRequest**](FormsSubmitRequest.md)|  | |

### Return type

[**FormsSubmitted**](FormsSubmitted.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

