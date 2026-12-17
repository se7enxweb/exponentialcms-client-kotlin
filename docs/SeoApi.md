# SeoApi

All URIs are relative to *http://localhost*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**seoAlternates**](SeoApi.md#seoAlternates) | **GET** /seo/alternates/{nodeId} | The address of a location in each language it is translated into (hreflang). |
| [**seoRedirects**](SeoApi.md#seoRedirects) | **GET** /seo/redirects | The redirects of old addresses (exp_url_redirect), newest change first. |
| [**seoResolve**](SeoApi.md#seoResolve) | **GET** /seo/resolve | What the site does with an address: content, a redirect with its status and target, a module, or not found. |
| [**seoSitemap**](SeoApi.md#seoSitemap) | **GET** /seo/sitemap | The visible locations of a subtree the requester may read, paged, with address and last change. |


<a id="seoAlternates"></a>
# **seoAlternates**
> SeoAlternates seoAlternates(nodeId, ifNoneMatch)

The address of a location in each language it is translated into (hreflang).

Optional: part of the feature set seo; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = SeoApi()
val nodeId : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : SeoAlternates = apiInstance.seoAlternates(nodeId, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SeoApi#seoAlternates")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SeoApi#seoAlternates")
    e.printStackTrace()
}
```

### Parameters
| **nodeId** | **kotlin.Int**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**SeoAlternates**](SeoAlternates.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="seoRedirects"></a>
# **seoRedirects**
> SeoRedirects seoRedirects(limit, offset, ifNoneMatch)

The redirects of old addresses (exp_url_redirect), newest change first.

Optional: part of the feature set seo; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = SeoApi()
val limit : kotlin.Int = 56 // kotlin.Int | 
val offset : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : SeoRedirects = apiInstance.seoRedirects(limit, offset, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SeoApi#seoRedirects")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SeoApi#seoRedirects")
    e.printStackTrace()
}
```

### Parameters
| **limit** | **kotlin.Int**|  | [optional] [default to 100] |
| **offset** | **kotlin.Int**|  | [optional] [default to 0] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**SeoRedirects**](SeoRedirects.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="seoResolve"></a>
# **seoResolve**
> SeoResolution seoResolve(path, query, ifNoneMatch)

What the site does with an address: content, a redirect with its status and target, a module, or not found.

Optional: part of the feature set seo; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = SeoApi()
val path : kotlin.String = path_example // kotlin.String | The path inside the siteaccess (/about/company); / is the start page.
val query : kotlin.String = query_example // kotlin.String | The query of the address, for redirects of old addresses with one (id=12).
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : SeoResolution = apiInstance.seoResolve(path, query, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SeoApi#seoResolve")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SeoApi#seoResolve")
    e.printStackTrace()
}
```

### Parameters
| **path** | **kotlin.String**| The path inside the siteaccess (/about/company); / is the start page. | |
| **query** | **kotlin.String**| The query of the address, for redirects of old addresses with one (id&#x3D;12). | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**SeoResolution**](SeoResolution.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="seoSitemap"></a>
# **seoSitemap**
> SeoSitemap seoSitemap(subtree, classes, limit, offset, ifNoneMatch)

The visible locations of a subtree the requester may read, paged, with address and last change.

Optional: part of the feature set seo; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = SeoApi()
val subtree : kotlin.Int = 56 // kotlin.Int | A node id (default: the root node of the siteaccess).
val classes : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | 
val limit : kotlin.Int = 56 // kotlin.Int | 
val offset : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : SeoSitemap = apiInstance.seoSitemap(subtree, classes, limit, offset, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SeoApi#seoSitemap")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SeoApi#seoSitemap")
    e.printStackTrace()
}
```

### Parameters
| **subtree** | **kotlin.Int**| A node id (default: the root node of the siteaccess). | [optional] |
| **classes** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)|  | [optional] |
| **limit** | **kotlin.Int**|  | [optional] [default to 500] |
| **offset** | **kotlin.Int**|  | [optional] [default to 0] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**SeoSitemap**](SeoSitemap.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

