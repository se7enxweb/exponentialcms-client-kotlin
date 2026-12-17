# NavigationApi

All URIs are relative to *http://localhost*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**navigationBreadcrumb**](NavigationApi.md#navigationBreadcrumb) | **GET** /navigation/breadcrumb | The path from the site&#39;s root to a node, as the requester may read it. |
| [**navigationMenu**](NavigationApi.md#navigationMenu) | **GET** /navigation/menu | The menu below a node (the site&#39;s root by default), up to four levels, as the parent sorts its children. |


<a id="navigationBreadcrumb"></a>
# **navigationBreadcrumb**
> NavigationBreadcrumb navigationBreadcrumb(nodeId, ifNoneMatch)

The path from the site&#39;s root to a node, as the requester may read it.

Optional: part of the feature set navigation; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = NavigationApi()
val nodeId : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : NavigationBreadcrumb = apiInstance.navigationBreadcrumb(nodeId, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling NavigationApi#navigationBreadcrumb")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling NavigationApi#navigationBreadcrumb")
    e.printStackTrace()
}
```

### Parameters
| **nodeId** | **kotlin.Int**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**NavigationBreadcrumb**](NavigationBreadcrumb.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="navigationMenu"></a>
# **navigationMenu**
> NavigationMenu navigationMenu(rootNodeId, kind, classes, depth, limit, ifNoneMatch)

The menu below a node (the site&#39;s root by default), up to four levels, as the parent sorts its children.

Optional: part of the feature set navigation; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = NavigationApi()
val rootNodeId : kotlin.Int = 56 // kotlin.Int | 
val kind : kotlin.String = kind_example // kotlin.String | top or left: the classes of menu.ini [MenuContentSettings]; all: every class.
val classes : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | These classes instead of the kind's.
val depth : kotlin.Int = 56 // kotlin.Int | 
val limit : kotlin.Int = 56 // kotlin.Int | Children per level at most.
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : NavigationMenu = apiInstance.navigationMenu(rootNodeId, kind, classes, depth, limit, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling NavigationApi#navigationMenu")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling NavigationApi#navigationMenu")
    e.printStackTrace()
}
```

### Parameters
| **rootNodeId** | **kotlin.Int**|  | [optional] |
| **kind** | **kotlin.String**| top or left: the classes of menu.ini [MenuContentSettings]; all: every class. | [optional] [default to Kind.TOP] [enum: top, left, all] |
| **classes** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| These classes instead of the kind&#39;s. | [optional] |
| **depth** | **kotlin.Int**|  | [optional] [default to 1] |
| **limit** | **kotlin.Int**| Children per level at most. | [optional] [default to 50] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**NavigationMenu**](NavigationMenu.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

