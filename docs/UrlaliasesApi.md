# UrlaliasesApi

All URIs are relative to *http://localhost*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**urlaliasesNode**](UrlaliasesApi.md#urlaliasesNode) | **GET** /urlaliases/nodes/{nodeId} | The addresses of a node: the generated one per language and its custom aliases, paged. |
| [**urlaliasesNodeAdd**](UrlaliasesApi.md#urlaliasesNodeAdd) | **POST** /urlaliases/nodes/{nodeId}/aliases | Adds a custom alias to a node, as the URL alias page does; the text is cleaned up the same way. |
| [**urlaliasesNodeRemove**](UrlaliasesApi.md#urlaliasesNodeRemove) | **DELETE** /urlaliases/nodes/{nodeId}/aliases/{key} | Removes one custom alias of a node. |
| [**urlaliasesWildcards**](UrlaliasesApi.md#urlaliasesWildcards) | **GET** /urlaliases/wildcards | The URL wildcards, by text and kind, as the wildcard page lists them. |
| [**urlaliasesWildcardsAdd**](UrlaliasesApi.md#urlaliasesWildcardsAdd) | **POST** /urlaliases/wildcards | Creates a wildcard, as the wildcard page does: every {n} of the destination needs its n-th * in the pattern. |
| [**urlaliasesWildcardsRemove**](UrlaliasesApi.md#urlaliasesWildcardsRemove) | **DELETE** /urlaliases/wildcards/{id} | Removes one wildcard. |


<a id="urlaliasesNode"></a>
# **urlaliasesNode**
> UrlaliasesNode urlaliasesNode(nodeId, limit, offset, ifNoneMatch)

The addresses of a node: the generated one per language and its custom aliases, paged.

Optional: part of the feature set urlaliases; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = UrlaliasesApi()
val nodeId : kotlin.Int = 56 // kotlin.Int | 
val limit : kotlin.Int = 56 // kotlin.Int | 
val offset : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : UrlaliasesNode = apiInstance.urlaliasesNode(nodeId, limit, offset, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling UrlaliasesApi#urlaliasesNode")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling UrlaliasesApi#urlaliasesNode")
    e.printStackTrace()
}
```

### Parameters
| **nodeId** | **kotlin.Int**|  | |
| **limit** | **kotlin.Int**|  | [optional] [default to 25] |
| **offset** | **kotlin.Int**|  | [optional] [default to 0] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**UrlaliasesNode**](UrlaliasesNode.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="urlaliasesNodeAdd"></a>
# **urlaliasesNodeAdd**
> UrlaliasesAdded urlaliasesNodeAdd(nodeId, urlaliasesNodeAddRequest)

Adds a custom alias to a node, as the URL alias page does; the text is cleaned up the same way.

Optional: part of the feature set urlaliases; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = UrlaliasesApi()
val nodeId : kotlin.Int = 56 // kotlin.Int | 
val urlaliasesNodeAddRequest : UrlaliasesNodeAddRequest =  // UrlaliasesNodeAddRequest | 
try {
    val result : UrlaliasesAdded = apiInstance.urlaliasesNodeAdd(nodeId, urlaliasesNodeAddRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling UrlaliasesApi#urlaliasesNodeAdd")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling UrlaliasesApi#urlaliasesNodeAdd")
    e.printStackTrace()
}
```

### Parameters
| **nodeId** | **kotlin.Int**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **urlaliasesNodeAddRequest** | [**UrlaliasesNodeAddRequest**](UrlaliasesNodeAddRequest.md)|  | |

### Return type

[**UrlaliasesAdded**](UrlaliasesAdded.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="urlaliasesNodeRemove"></a>
# **urlaliasesNodeRemove**
> UrlaliasesRemoved urlaliasesNodeRemove(nodeId, key)

Removes one custom alias of a node.

Optional: part of the feature set urlaliases; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = UrlaliasesApi()
val nodeId : kotlin.Int = 56 // kotlin.Int | 
val key : kotlin.String = key_example // kotlin.String | 
try {
    val result : UrlaliasesRemoved = apiInstance.urlaliasesNodeRemove(nodeId, key)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling UrlaliasesApi#urlaliasesNodeRemove")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling UrlaliasesApi#urlaliasesNodeRemove")
    e.printStackTrace()
}
```

### Parameters
| **nodeId** | **kotlin.Int**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **key** | **kotlin.String**|  | |

### Return type

[**UrlaliasesRemoved**](UrlaliasesRemoved.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="urlaliasesWildcards"></a>
# **urlaliasesWildcards**
> UrlaliasesWildcards urlaliasesWildcards(q, kind, limit, offset, ifNoneMatch)

The URL wildcards, by text and kind, as the wildcard page lists them.

Optional: part of the feature set urlaliases; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = UrlaliasesApi()
val q : kotlin.String = q_example // kotlin.String | Text the pattern or the destination contains.
val kind : kotlin.String = kind_example // kotlin.String | 
val limit : kotlin.Int = 56 // kotlin.Int | 
val offset : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : UrlaliasesWildcards = apiInstance.urlaliasesWildcards(q, kind, limit, offset, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling UrlaliasesApi#urlaliasesWildcards")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling UrlaliasesApi#urlaliasesWildcards")
    e.printStackTrace()
}
```

### Parameters
| **q** | **kotlin.String**| Text the pattern or the destination contains. | [optional] |
| **kind** | **kotlin.String**|  | [optional] [default to Kind.ALL] [enum: all, redirect, direct] |
| **limit** | **kotlin.Int**|  | [optional] [default to 25] |
| **offset** | **kotlin.Int**|  | [optional] [default to 0] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**UrlaliasesWildcards**](UrlaliasesWildcards.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="urlaliasesWildcardsAdd"></a>
# **urlaliasesWildcardsAdd**
> UrlaliasesWildcard urlaliasesWildcardsAdd(urlaliasesWildcardsAddRequest)

Creates a wildcard, as the wildcard page does: every {n} of the destination needs its n-th * in the pattern.

Optional: part of the feature set urlaliases; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = UrlaliasesApi()
val urlaliasesWildcardsAddRequest : UrlaliasesWildcardsAddRequest =  // UrlaliasesWildcardsAddRequest | 
try {
    val result : UrlaliasesWildcard = apiInstance.urlaliasesWildcardsAdd(urlaliasesWildcardsAddRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling UrlaliasesApi#urlaliasesWildcardsAdd")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling UrlaliasesApi#urlaliasesWildcardsAdd")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **urlaliasesWildcardsAddRequest** | [**UrlaliasesWildcardsAddRequest**](UrlaliasesWildcardsAddRequest.md)|  | |

### Return type

[**UrlaliasesWildcard**](UrlaliasesWildcard.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="urlaliasesWildcardsRemove"></a>
# **urlaliasesWildcardsRemove**
> UrlaliasesRemoved urlaliasesWildcardsRemove(id)

Removes one wildcard.

Optional: part of the feature set urlaliases; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = UrlaliasesApi()
val id : kotlin.Int = 56 // kotlin.Int | 
try {
    val result : UrlaliasesRemoved = apiInstance.urlaliasesWildcardsRemove(id)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling UrlaliasesApi#urlaliasesWildcardsRemove")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling UrlaliasesApi#urlaliasesWildcardsRemove")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**|  | |

### Return type

[**UrlaliasesRemoved**](UrlaliasesRemoved.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

