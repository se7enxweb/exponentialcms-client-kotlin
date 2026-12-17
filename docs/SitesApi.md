# SitesApi

All URIs are relative to *http://localhost*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**sitesConfig**](SitesApi.md#sitesConfig) | **GET** /sites/sites/{name}/config | The reviewed settings of a siteaccess that ExposedSettingList[] opens. |
| [**sitesList**](SitesApi.md#sitesList) | **GET** /sites/sites | The siteaccesses the requester may see. |
| [**sitesSite**](SitesApi.md#sitesSite) | **GET** /sites/sites/{name} | One siteaccess: languages, root node, design, address. |


<a id="sitesConfig"></a>
# **sitesConfig**
> SitesConfig sitesConfig(name, ifNoneMatch)

The reviewed settings of a siteaccess that ExposedSettingList[] opens.

Optional: part of the feature set sites; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = SitesApi()
val name : kotlin.String = name_example // kotlin.String | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : SitesConfig = apiInstance.sitesConfig(name, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SitesApi#sitesConfig")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SitesApi#sitesConfig")
    e.printStackTrace()
}
```

### Parameters
| **name** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**SitesConfig**](SitesConfig.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="sitesList"></a>
# **sitesList**
> SitesSites sitesList(ifNoneMatch)

The siteaccesses the requester may see.

Optional: part of the feature set sites; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = SitesApi()
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : SitesSites = apiInstance.sitesList(ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SitesApi#sitesList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SitesApi#sitesList")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**SitesSites**](SitesSites.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="sitesSite"></a>
# **sitesSite**
> SitesSite sitesSite(name, ifNoneMatch)

One siteaccess: languages, root node, design, address.

Optional: part of the feature set sites; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = SitesApi()
val name : kotlin.String = name_example // kotlin.String | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : SitesSite = apiInstance.sitesSite(name, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SitesApi#sitesSite")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SitesApi#sitesSite")
    e.printStackTrace()
}
```

### Parameters
| **name** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**SitesSite**](SitesSite.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

