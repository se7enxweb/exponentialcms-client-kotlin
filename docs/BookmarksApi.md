# BookmarksApi

All URIs are relative to *http://localhost*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**bookmarksAdd**](BookmarksApi.md#bookmarksAdd) | **POST** /bookmarks/bookmarks | Bookmarks a node the user may read, optionally in one of their folders. |
| [**bookmarksFolders**](BookmarksApi.md#bookmarksFolders) | **GET** /bookmarks/folders | The user&#39;s bookmark folders. |
| [**bookmarksList**](BookmarksApi.md#bookmarksList) | **GET** /bookmarks/bookmarks | The user&#39;s bookmarks: all of them, or those of one folder (0: the top level). |
| [**bookmarksRemove**](BookmarksApi.md#bookmarksRemove) | **DELETE** /bookmarks/bookmarks/{id} | Removes one of the user&#39;s bookmarks. |


<a id="bookmarksAdd"></a>
# **bookmarksAdd**
> BookmarksBookmark bookmarksAdd(bookmarksAddRequest)

Bookmarks a node the user may read, optionally in one of their folders.

Optional: part of the feature set bookmarks; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = BookmarksApi()
val bookmarksAddRequest : BookmarksAddRequest =  // BookmarksAddRequest | 
try {
    val result : BookmarksBookmark = apiInstance.bookmarksAdd(bookmarksAddRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BookmarksApi#bookmarksAdd")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BookmarksApi#bookmarksAdd")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **bookmarksAddRequest** | [**BookmarksAddRequest**](BookmarksAddRequest.md)|  | |

### Return type

[**BookmarksBookmark**](BookmarksBookmark.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="bookmarksFolders"></a>
# **bookmarksFolders**
> BookmarksFolders bookmarksFolders(ifNoneMatch)

The user&#39;s bookmark folders.

Optional: part of the feature set bookmarks; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = BookmarksApi()
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : BookmarksFolders = apiInstance.bookmarksFolders(ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BookmarksApi#bookmarksFolders")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BookmarksApi#bookmarksFolders")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**BookmarksFolders**](BookmarksFolders.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="bookmarksList"></a>
# **bookmarksList**
> BookmarksBookmarks bookmarksList(folderId, limit, offset, ifNoneMatch)

The user&#39;s bookmarks: all of them, or those of one folder (0: the top level).

Optional: part of the feature set bookmarks; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = BookmarksApi()
val folderId : kotlin.Int = 56 // kotlin.Int | 
val limit : kotlin.Int = 56 // kotlin.Int | 
val offset : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : BookmarksBookmarks = apiInstance.bookmarksList(folderId, limit, offset, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BookmarksApi#bookmarksList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BookmarksApi#bookmarksList")
    e.printStackTrace()
}
```

### Parameters
| **folderId** | **kotlin.Int**|  | [optional] |
| **limit** | **kotlin.Int**|  | [optional] [default to 50] |
| **offset** | **kotlin.Int**|  | [optional] [default to 0] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**BookmarksBookmarks**](BookmarksBookmarks.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="bookmarksRemove"></a>
# **bookmarksRemove**
> BookmarksBookmarks bookmarksRemove(id)

Removes one of the user&#39;s bookmarks.

Optional: part of the feature set bookmarks; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = BookmarksApi()
val id : kotlin.Int = 56 // kotlin.Int | 
try {
    val result : BookmarksBookmarks = apiInstance.bookmarksRemove(id)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BookmarksApi#bookmarksRemove")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BookmarksApi#bookmarksRemove")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**|  | |

### Return type

[**BookmarksBookmarks**](BookmarksBookmarks.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

