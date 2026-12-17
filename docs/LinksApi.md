# LinksApi

All URIs are relative to *http://localhost*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**linksGet**](LinksApi.md#linksGet) | **GET** /links/{id} | One link and the content that uses it. |
| [**linksList**](LinksApi.md#linksList) | **GET** /links | The external links of published content, by state and text. |
| [**linksSetValid**](LinksApi.md#linksSetValid) | **PATCH** /links/{id} | Marks a link valid or invalid, as \&quot;Set valid\&quot; and \&quot;Set invalid\&quot; of the URL management do. |


<a id="linksGet"></a>
# **linksGet**
> LinksDetail linksGet(id, ifNoneMatch)

One link and the content that uses it.

Optional: part of the feature set links; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = LinksApi()
val id : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : LinksDetail = apiInstance.linksGet(id, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling LinksApi#linksGet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling LinksApi#linksGet")
    e.printStackTrace()
}
```

### Parameters
| **id** | **kotlin.Int**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**LinksDetail**](LinksDetail.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="linksList"></a>
# **linksList**
> LinksList linksList(valid, checked, q, sort, limit, offset, ifNoneMatch)

The external links of published content, by state and text.

Optional: part of the feature set links; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = LinksApi()
val valid : kotlin.Boolean = true // kotlin.Boolean | true: only valid links; false: only broken ones.
val checked : kotlin.String = checked_example // kotlin.String | never: links the link check has not seen yet.
val q : kotlin.String = q_example // kotlin.String | Text the address contains (any case).
val sort : kotlin.String = sort_example // kotlin.String | 
val limit : kotlin.Int = 56 // kotlin.Int | 
val offset : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : LinksList = apiInstance.linksList(valid, checked, q, sort, limit, offset, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling LinksApi#linksList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling LinksApi#linksList")
    e.printStackTrace()
}
```

### Parameters
| **valid** | **kotlin.Boolean**| true: only valid links; false: only broken ones. | [optional] |
| **checked** | **kotlin.String**| never: links the link check has not seen yet. | [optional] [enum: never, checked] |
| **q** | **kotlin.String**| Text the address contains (any case). | [optional] |
| **sort** | **kotlin.String**|  | [optional] [default to Sort.ADDRESS] [enum: address, checked, modified, id] |
| **limit** | **kotlin.Int**|  | [optional] [default to 50] |
| **offset** | **kotlin.Int**|  | [optional] [default to 0] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**LinksList**](LinksList.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="linksSetValid"></a>
# **linksSetValid**
> LinksLink linksSetValid(id, linksSetValidRequest)

Marks a link valid or invalid, as \&quot;Set valid\&quot; and \&quot;Set invalid\&quot; of the URL management do.

Optional: part of the feature set links; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = LinksApi()
val id : kotlin.Int = 56 // kotlin.Int | 
val linksSetValidRequest : LinksSetValidRequest =  // LinksSetValidRequest | 
try {
    val result : LinksLink = apiInstance.linksSetValid(id, linksSetValidRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling LinksApi#linksSetValid")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling LinksApi#linksSetValid")
    e.printStackTrace()
}
```

### Parameters
| **id** | **kotlin.Int**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **linksSetValidRequest** | [**LinksSetValidRequest**](LinksSetValidRequest.md)|  | |

### Return type

[**LinksLink**](LinksLink.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

