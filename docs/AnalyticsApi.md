# AnalyticsApi

All URIs are relative to *http://localhost*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**analyticsPopular**](AnalyticsApi.md#analyticsPopular) | **GET** /analytics/popular | The most viewed locations of a subtree that the requester may read. |
| [**analyticsPublishing**](AnalyticsApi.md#analyticsPublishing) | **GET** /analytics/publishing | Content published per day and class over a period (up to 366 days). |
| [**analyticsViews**](AnalyticsApi.md#analyticsViews) | **GET** /analytics/views/{nodeId} | The view count of a location. |


<a id="analyticsPopular"></a>
# **analyticsPopular**
> AnalyticsPopular analyticsPopular(subtree, classes, limit, ifNoneMatch)

The most viewed locations of a subtree that the requester may read.

Optional: part of the feature set analytics; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = AnalyticsApi()
val subtree : kotlin.Int = 56 // kotlin.Int | 
val classes : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | 
val limit : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : AnalyticsPopular = apiInstance.analyticsPopular(subtree, classes, limit, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AnalyticsApi#analyticsPopular")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AnalyticsApi#analyticsPopular")
    e.printStackTrace()
}
```

### Parameters
| **subtree** | **kotlin.Int**|  | [optional] [default to 2] |
| **classes** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)|  | [optional] |
| **limit** | **kotlin.Int**|  | [optional] [default to 10] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**AnalyticsPopular**](AnalyticsPopular.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="analyticsPublishing"></a>
# **analyticsPublishing**
> AnalyticsPublishing analyticsPublishing(from, to, classes, ifNoneMatch)

Content published per day and class over a period (up to 366 days).

Optional: part of the feature set analytics; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = AnalyticsApi()
val from : kotlin.String = from_example // kotlin.String | 
val to : kotlin.String = to_example // kotlin.String | 
val classes : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : AnalyticsPublishing = apiInstance.analyticsPublishing(from, to, classes, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AnalyticsApi#analyticsPublishing")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AnalyticsApi#analyticsPublishing")
    e.printStackTrace()
}
```

### Parameters
| **from** | **kotlin.String**|  | |
| **to** | **kotlin.String**|  | |
| **classes** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)|  | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**AnalyticsPublishing**](AnalyticsPublishing.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="analyticsViews"></a>
# **analyticsViews**
> AnalyticsViewCount analyticsViews(nodeId, ifNoneMatch)

The view count of a location.

Optional: part of the feature set analytics; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = AnalyticsApi()
val nodeId : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : AnalyticsViewCount = apiInstance.analyticsViews(nodeId, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AnalyticsApi#analyticsViews")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AnalyticsApi#analyticsViews")
    e.printStackTrace()
}
```

### Parameters
| **nodeId** | **kotlin.Int**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**AnalyticsViewCount**](AnalyticsViewCount.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

