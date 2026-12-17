# I18nApi

All URIs are relative to *http://localhost*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**i18nCoverage**](I18nApi.md#i18nCoverage) | **GET** /i18n/coverage | How many content items of a subtree are translated, per language. |
| [**i18nLanguages**](I18nApi.md#i18nLanguages) | **GET** /i18n/languages | The languages of the siteaccess in fallback order, and every content language. |
| [**i18nStatus**](I18nApi.md#i18nStatus) | **GET** /i18n/status/{contentId} | The translations of a content item: present, outdated against the main language, missing. |


<a id="i18nCoverage"></a>
# **i18nCoverage**
> I18nCoverage i18nCoverage(subtree, all, ifNoneMatch)

How many content items of a subtree are translated, per language.

Optional: part of the feature set i18n; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = I18nApi()
val subtree : kotlin.Int = 56 // kotlin.Int | A node id (default 2, the content root).
val all : kotlin.Boolean = true // kotlin.Boolean | Every content language, not only those of the siteaccess.
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : I18nCoverage = apiInstance.i18nCoverage(subtree, all, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling I18nApi#i18nCoverage")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling I18nApi#i18nCoverage")
    e.printStackTrace()
}
```

### Parameters
| **subtree** | **kotlin.Int**| A node id (default 2, the content root). | [optional] [default to 2] |
| **all** | **kotlin.Boolean**| Every content language, not only those of the siteaccess. | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**I18nCoverage**](I18nCoverage.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="i18nLanguages"></a>
# **i18nLanguages**
> I18nLanguages i18nLanguages(ifNoneMatch)

The languages of the siteaccess in fallback order, and every content language.

Optional: part of the feature set i18n; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = I18nApi()
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : I18nLanguages = apiInstance.i18nLanguages(ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling I18nApi#i18nLanguages")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling I18nApi#i18nLanguages")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**I18nLanguages**](I18nLanguages.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="i18nStatus"></a>
# **i18nStatus**
> I18nStatus i18nStatus(contentId, ifNoneMatch)

The translations of a content item: present, outdated against the main language, missing.

Optional: part of the feature set i18n; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = I18nApi()
val contentId : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : I18nStatus = apiInstance.i18nStatus(contentId, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling I18nApi#i18nStatus")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling I18nApi#i18nStatus")
    e.printStackTrace()
}
```

### Parameters
| **contentId** | **kotlin.Int**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**I18nStatus**](I18nStatus.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

