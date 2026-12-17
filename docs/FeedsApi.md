# FeedsApi

All URIs are relative to *http://localhost*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**feedsItems**](FeedsApi.md#feedsItems) | **GET** /feeds/feeds/{name} | One feed as JSON Feed 1.1, the same items as its public address. |
| [**feedsList**](FeedsApi.md#feedsList) | **GET** /feeds/feeds | The active feeds with their public address. |


<a id="feedsItems"></a>
# **feedsItems**
> FeedsJsonFeed feedsItems(name, ifNoneMatch)

One feed as JSON Feed 1.1, the same items as its public address.

Optional: part of the feature set feeds; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = FeedsApi()
val name : kotlin.String = name_example // kotlin.String | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : FeedsJsonFeed = apiInstance.feedsItems(name, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling FeedsApi#feedsItems")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling FeedsApi#feedsItems")
    e.printStackTrace()
}
```

### Parameters
| **name** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**FeedsJsonFeed**](FeedsJsonFeed.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="feedsList"></a>
# **feedsList**
> FeedsFeeds feedsList(ifNoneMatch)

The active feeds with their public address.

Optional: part of the feature set feeds; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = FeedsApi()
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : FeedsFeeds = apiInstance.feedsList(ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling FeedsApi#feedsList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling FeedsApi#feedsList")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**FeedsFeeds**](FeedsFeeds.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

