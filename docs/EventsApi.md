# EventsApi

All URIs are relative to *http://localhost*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**eventsFeed**](EventsApi.md#eventsFeed) | **GET** /events/feed | The events after a cursor that the requester may read, oldest first; without after: none, and the position of the end. |
| [**eventsKinds**](EventsApi.md#eventsKinds) | **GET** /events/kinds | The event kinds this requester may receive: the content kinds, the explicit ones and the kinds of packages. |


<a id="eventsFeed"></a>
# **eventsFeed**
> EventsFeed eventsFeed(after, events, classes, subtreeId, limit, ifNoneMatch)

The events after a cursor that the requester may read, oldest first; without after: none, and the position of the end.

Optional: part of the feature set events; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = EventsApi()
val after : kotlin.String = after_example // kotlin.String | The position of an earlier answer.
val events : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | The kinds; none: the content kinds. Explicit and package kinds only by name.
val classes : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | 
val subtreeId : kotlin.Int = 56 // kotlin.Int | Only content at or below this node.
val limit : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : EventsFeed = apiInstance.eventsFeed(after, events, classes, subtreeId, limit, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EventsApi#eventsFeed")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EventsApi#eventsFeed")
    e.printStackTrace()
}
```

### Parameters
| **after** | **kotlin.String**| The position of an earlier answer. | [optional] |
| **events** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| The kinds; none: the content kinds. Explicit and package kinds only by name. | [optional] |
| **classes** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)|  | [optional] |
| **subtreeId** | **kotlin.Int**| Only content at or below this node. | [optional] |
| **limit** | **kotlin.Int**|  | [optional] [default to 50] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**EventsFeed**](EventsFeed.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="eventsKinds"></a>
# **eventsKinds**
> EventsKinds eventsKinds(ifNoneMatch)

The event kinds this requester may receive: the content kinds, the explicit ones and the kinds of packages.

Optional: part of the feature set events; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = EventsApi()
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : EventsKinds = apiInstance.eventsKinds(ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EventsApi#eventsKinds")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EventsApi#eventsKinds")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**EventsKinds**](EventsKinds.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

