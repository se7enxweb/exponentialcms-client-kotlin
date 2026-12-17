# ViewApi

All URIs are relative to *http://localhost*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**viewResolve**](ViewApi.md#viewResolve) | **GET** /view/resolve | The view of an address or a location as the site renders it: the location, the view mode, the template override content/view picks, the view parameters; redirects and not found as seo.resolve. |


<a id="viewResolve"></a>
# **viewResolve**
> ViewResolution viewResolve(path, nodeId, viewMode, query, ifNoneMatch)

The view of an address or a location as the site renders it: the location, the view mode, the template override content/view picks, the view parameters; redirects and not found as seo.resolve.

Optional: part of the feature set view; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = ViewApi()
val path : kotlin.String = path_example // kotlin.String | The path inside the siteaccess, with view parameters if any (/about/(offset)/10); / is the start page.
val nodeId : kotlin.Int = 56 // kotlin.Int | A location instead of a path.
val viewMode : kotlin.String = viewMode_example // kotlin.String | The view mode (full, line, embed ...); default full, or the mode a path content/view/<mode>/<id> names.
val query : kotlin.String = query_example // kotlin.String | The query of the address, for redirects of old addresses with one.
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : ViewResolution = apiInstance.viewResolve(path, nodeId, viewMode, query, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ViewApi#viewResolve")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ViewApi#viewResolve")
    e.printStackTrace()
}
```

### Parameters
| **path** | **kotlin.String**| The path inside the siteaccess, with view parameters if any (/about/(offset)/10); / is the start page. | [optional] |
| **nodeId** | **kotlin.Int**| A location instead of a path. | [optional] |
| **viewMode** | **kotlin.String**| The view mode (full, line, embed ...); default full, or the mode a path content/view/&lt;mode&gt;/&lt;id&gt; names. | [optional] |
| **query** | **kotlin.String**| The query of the address, for redirects of old addresses with one. | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**ViewResolution**](ViewResolution.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

