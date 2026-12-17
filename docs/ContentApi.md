# ContentApi

All URIs are relative to *http://localhost*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**getContent**](ContentApi.md#getContent) | **GET** /content/{contentId} | Content by its id. |
| [**getContentByRemoteId**](ContentApi.md#getContentByRemoteId) | **GET** /content/remote/{remoteId} | Content by its remote id. |
| [**getLocation**](ContentApi.md#getLocation) | **GET** /locations/{locationId} | The content at a location. |
| [**listChildren**](ContentApi.md#listChildren) | **GET** /locations/{locationId}/children | The content below a location. |
| [**resolvePath**](ContentApi.md#resolvePath) | **GET** /resolve | The content at a URL alias of the site (/about/company). |
| [**search**](ContentApi.md#search) | **GET** /search | Search with the search engine of the site. |


<a id="getContent"></a>
# **getContent**
> Content getContent(contentId, lang, imageAliases, ifNoneMatch)

Content by its id.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = ContentApi()
val contentId : kotlin.Int = 56 // kotlin.Int | The content object id.
val lang : kotlin.String = lang_example // kotlin.String | The translation to read (eng-GB); default: the siteaccess languages in order.
val imageAliases : kotlin.String = imageAliases_example // kotlin.String | Comma separated image aliases each image field lists (default rest.ini ImageAliases[]).
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : Content = apiInstance.getContent(contentId, lang, imageAliases, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ContentApi#getContent")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ContentApi#getContent")
    e.printStackTrace()
}
```

### Parameters
| **contentId** | **kotlin.Int**| The content object id. | |
| **lang** | **kotlin.String**| The translation to read (eng-GB); default: the siteaccess languages in order. | [optional] |
| **imageAliases** | **kotlin.String**| Comma separated image aliases each image field lists (default rest.ini ImageAliases[]). | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**Content**](Content.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="getContentByRemoteId"></a>
# **getContentByRemoteId**
> Content getContentByRemoteId(remoteId, lang, imageAliases, ifNoneMatch)

Content by its remote id.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = ContentApi()
val remoteId : kotlin.String = remoteId_example // kotlin.String | The remote id of the content object.
val lang : kotlin.String = lang_example // kotlin.String | The translation to read (eng-GB); default: the siteaccess languages in order.
val imageAliases : kotlin.String = imageAliases_example // kotlin.String | Comma separated image aliases each image field lists (default rest.ini ImageAliases[]).
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : Content = apiInstance.getContentByRemoteId(remoteId, lang, imageAliases, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ContentApi#getContentByRemoteId")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ContentApi#getContentByRemoteId")
    e.printStackTrace()
}
```

### Parameters
| **remoteId** | **kotlin.String**| The remote id of the content object. | |
| **lang** | **kotlin.String**| The translation to read (eng-GB); default: the siteaccess languages in order. | [optional] |
| **imageAliases** | **kotlin.String**| Comma separated image aliases each image field lists (default rest.ini ImageAliases[]). | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**Content**](Content.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="getLocation"></a>
# **getLocation**
> Content getLocation(locationId, lang, imageAliases, ifNoneMatch)

The content at a location.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = ContentApi()
val locationId : kotlin.Int = 56 // kotlin.Int | The location (node) id.
val lang : kotlin.String = lang_example // kotlin.String | The translation to read (eng-GB); default: the siteaccess languages in order.
val imageAliases : kotlin.String = imageAliases_example // kotlin.String | Comma separated image aliases each image field lists (default rest.ini ImageAliases[]).
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : Content = apiInstance.getLocation(locationId, lang, imageAliases, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ContentApi#getLocation")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ContentApi#getLocation")
    e.printStackTrace()
}
```

### Parameters
| **locationId** | **kotlin.Int**| The location (node) id. | |
| **lang** | **kotlin.String**| The translation to read (eng-GB); default: the siteaccess languages in order. | [optional] |
| **imageAliases** | **kotlin.String**| Comma separated image aliases each image field lists (default rest.ini ImageAliases[]). | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**Content**](Content.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="listChildren"></a>
# **listChildren**
> ContentPage listChildren(locationId, lang, imageAliases, limit, offset, cursor, sort, order, propertyClass, depth, ifNoneMatch)

The content below a location.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = ContentApi()
val locationId : kotlin.Int = 56 // kotlin.Int | The location (node) id.
val lang : kotlin.String = lang_example // kotlin.String | The translation to read (eng-GB); default: the siteaccess languages in order.
val imageAliases : kotlin.String = imageAliases_example // kotlin.String | Comma separated image aliases each image field lists (default rest.ini ImageAliases[]).
val limit : kotlin.Int = 56 // kotlin.Int | Items per page (rest.ini DefaultLimit, at most MaxLimit).
val offset : kotlin.Int = 56 // kotlin.Int | Items to skip.
val cursor : kotlin.String = cursor_example // kotlin.String | The nextCursor of the page before (instead of offset).
val sort : kotlin.String = sort_example // kotlin.String | What the list is sorted by; default: the sorting of the parent location.
val order : kotlin.String = order_example // kotlin.String | ASC or DESC (with sort).
val propertyClass : kotlin.String = propertyClass_example // kotlin.String | Comma separated class identifiers: only these.
val depth : kotlin.Int = 56 // kotlin.Int | How deep (default 1: the children).
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : ContentPage = apiInstance.listChildren(locationId, lang, imageAliases, limit, offset, cursor, sort, order, propertyClass, depth, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ContentApi#listChildren")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ContentApi#listChildren")
    e.printStackTrace()
}
```

### Parameters
| **locationId** | **kotlin.Int**| The location (node) id. | |
| **lang** | **kotlin.String**| The translation to read (eng-GB); default: the siteaccess languages in order. | [optional] |
| **imageAliases** | **kotlin.String**| Comma separated image aliases each image field lists (default rest.ini ImageAliases[]). | [optional] |
| **limit** | **kotlin.Int**| Items per page (rest.ini DefaultLimit, at most MaxLimit). | [optional] |
| **offset** | **kotlin.Int**| Items to skip. | [optional] |
| **cursor** | **kotlin.String**| The nextCursor of the page before (instead of offset). | [optional] |
| **sort** | **kotlin.String**| What the list is sorted by; default: the sorting of the parent location. | [optional] [enum: PATH, PUBLISHED, MODIFIED, SECTION, DEPTH, CLASS_IDENTIFIER, CLASS_NAME, PRIORITY, NAME, NODE_ID] |
| **order** | **kotlin.String**| ASC or DESC (with sort). | [optional] [enum: ASC, DESC] |
| **propertyClass** | **kotlin.String**| Comma separated class identifiers: only these. | [optional] |
| **depth** | **kotlin.Int**| How deep (default 1: the children). | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**ContentPage**](ContentPage.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="resolvePath"></a>
# **resolvePath**
> Content resolvePath(urlAlias, path, lang, imageAliases, ifNoneMatch)

The content at a URL alias of the site (/about/company).

Send urlAlias; path is the same parameter under its old name, deprecated. One of them is required (400 without).

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = ContentApi()
val urlAlias : kotlin.String = urlAlias_example // kotlin.String | The URL alias; / is the root of the siteaccess.
val path : kotlin.String = path_example // kotlin.String | Deprecated since 6.0.15, use urlAlias: the URL alias; urlAlias wins when both are sent.
val lang : kotlin.String = lang_example // kotlin.String | The translation to read (eng-GB); default: the siteaccess languages in order.
val imageAliases : kotlin.String = imageAliases_example // kotlin.String | Comma separated image aliases each image field lists (default rest.ini ImageAliases[]).
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : Content = apiInstance.resolvePath(urlAlias, path, lang, imageAliases, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ContentApi#resolvePath")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ContentApi#resolvePath")
    e.printStackTrace()
}
```

### Parameters
| **urlAlias** | **kotlin.String**| The URL alias; / is the root of the siteaccess. | [optional] |
| **path** | **kotlin.String**| Deprecated since 6.0.15, use urlAlias: the URL alias; urlAlias wins when both are sent. | [optional] |
| **lang** | **kotlin.String**| The translation to read (eng-GB); default: the siteaccess languages in order. | [optional] |
| **imageAliases** | **kotlin.String**| Comma separated image aliases each image field lists (default rest.ini ImageAliases[]). | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**Content**](Content.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="search"></a>
# **search**
> ContentPage search(q, propertyClass, parentLocationId, lang, imageAliases, limit, offset, cursor, ifNoneMatch)

Search with the search engine of the site.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = ContentApi()
val q : kotlin.String = q_example // kotlin.String | The words to search for.
val propertyClass : kotlin.String = propertyClass_example // kotlin.String | Comma separated class identifiers: only these.
val parentLocationId : kotlin.Int = 56 // kotlin.Int | Only items below this location (default: the root of the siteaccess).
val lang : kotlin.String = lang_example // kotlin.String | The translation to read (eng-GB); default: the siteaccess languages in order.
val imageAliases : kotlin.String = imageAliases_example // kotlin.String | Comma separated image aliases each image field lists (default rest.ini ImageAliases[]).
val limit : kotlin.Int = 56 // kotlin.Int | Items per page (rest.ini DefaultLimit, at most MaxLimit).
val offset : kotlin.Int = 56 // kotlin.Int | Items to skip.
val cursor : kotlin.String = cursor_example // kotlin.String | The nextCursor of the page before (instead of offset).
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : ContentPage = apiInstance.search(q, propertyClass, parentLocationId, lang, imageAliases, limit, offset, cursor, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ContentApi#search")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ContentApi#search")
    e.printStackTrace()
}
```

### Parameters
| **q** | **kotlin.String**| The words to search for. | |
| **propertyClass** | **kotlin.String**| Comma separated class identifiers: only these. | [optional] |
| **parentLocationId** | **kotlin.Int**| Only items below this location (default: the root of the siteaccess). | [optional] |
| **lang** | **kotlin.String**| The translation to read (eng-GB); default: the siteaccess languages in order. | [optional] |
| **imageAliases** | **kotlin.String**| Comma separated image aliases each image field lists (default rest.ini ImageAliases[]). | [optional] |
| **limit** | **kotlin.Int**| Items per page (rest.ini DefaultLimit, at most MaxLimit). | [optional] |
| **offset** | **kotlin.Int**| Items to skip. | [optional] |
| **cursor** | **kotlin.String**| The nextCursor of the page before (instead of offset). | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**ContentPage**](ContentPage.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

