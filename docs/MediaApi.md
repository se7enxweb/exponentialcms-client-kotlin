# MediaApi

All URIs are relative to *http://localhost*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**mediaAliases**](MediaApi.md#mediaAliases) | **GET** /media/aliases | The image aliases of the site: sizes, filters and the formats it negotiates. |
| [**mediaFocalPointSet**](MediaApi.md#mediaFocalPointSet) | **POST** /media/images/{contentId}/{attribute}/focal-point | Sets (or removes, with null) the focal point and the crop rectangle of an image field in a draft of the requester. |
| [**mediaImage**](MediaApi.md#mediaImage) | **GET** /media/images/{contentId}/{attribute} | An image field: its variations, a srcset, the focal point and crop, the alternative text. |
| [**mediaMetadata**](MediaApi.md#mediaMetadata) | **GET** /media/files/{contentId}/{attribute} | An image or file field: name, type, size, dimensions, PDF pages and EXIF without position. |
| [**mediaUploadCommit**](MediaApi.md#mediaUploadCommit) | **POST** /media/uploads/{uploadId}/commit | Writes a received and checked upload into its field of the draft (the draft is not published). |
| [**mediaUploadSign**](MediaApi.md#mediaUploadSign) | **POST** /media/uploads | A short-lived signed address to send one file to, for a file field of a draft of the requester. |
| [**mediaUploadStatus**](MediaApi.md#mediaUploadStatus) | **GET** /media/uploads/{uploadId} | An upload of the requester: received, refused with the reason, committed. |


<a id="mediaAliases"></a>
# **mediaAliases**
> MediaAliases mediaAliases(ifNoneMatch)

The image aliases of the site: sizes, filters and the formats it negotiates.

Optional: part of the feature set media; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = MediaApi()
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : MediaAliases = apiInstance.mediaAliases(ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MediaApi#mediaAliases")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MediaApi#mediaAliases")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**MediaAliases**](MediaAliases.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="mediaFocalPointSet"></a>
# **mediaFocalPointSet**
> MediaFocalPointResult mediaFocalPointSet(contentId, attribute, mediaFocalPointSetRequest)

Sets (or removes, with null) the focal point and the crop rectangle of an image field in a draft of the requester.

Optional: part of the feature set media; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = MediaApi()
val contentId : kotlin.Int = 56 // kotlin.Int | 
val attribute : kotlin.String = attribute_example // kotlin.String | 
val mediaFocalPointSetRequest : MediaFocalPointSetRequest =  // MediaFocalPointSetRequest | 
try {
    val result : MediaFocalPointResult = apiInstance.mediaFocalPointSet(contentId, attribute, mediaFocalPointSetRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MediaApi#mediaFocalPointSet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MediaApi#mediaFocalPointSet")
    e.printStackTrace()
}
```

### Parameters
| **contentId** | **kotlin.Int**|  | |
| **attribute** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **mediaFocalPointSetRequest** | [**MediaFocalPointSetRequest**](MediaFocalPointSetRequest.md)|  | |

### Return type

[**MediaFocalPointResult**](MediaFocalPointResult.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="mediaImage"></a>
# **mediaImage**
> MediaImage mediaImage(contentId, attribute, language, aliases, ifNoneMatch)

An image field: its variations, a srcset, the focal point and crop, the alternative text.

Optional: part of the feature set media; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = MediaApi()
val contentId : kotlin.Int = 56 // kotlin.Int | 
val attribute : kotlin.String = attribute_example // kotlin.String | 
val language : kotlin.String = language_example // kotlin.String | 
val aliases : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | The aliases to answer (default: every alias of AliasList[]).
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : MediaImage = apiInstance.mediaImage(contentId, attribute, language, aliases, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MediaApi#mediaImage")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MediaApi#mediaImage")
    e.printStackTrace()
}
```

### Parameters
| **contentId** | **kotlin.Int**|  | |
| **attribute** | **kotlin.String**|  | |
| **language** | **kotlin.String**|  | [optional] |
| **aliases** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| The aliases to answer (default: every alias of AliasList[]). | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**MediaImage**](MediaImage.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="mediaMetadata"></a>
# **mediaMetadata**
> MediaMetadata mediaMetadata(contentId, attribute, language, ifNoneMatch)

An image or file field: name, type, size, dimensions, PDF pages and EXIF without position.

Optional: part of the feature set media; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = MediaApi()
val contentId : kotlin.Int = 56 // kotlin.Int | 
val attribute : kotlin.String = attribute_example // kotlin.String | 
val language : kotlin.String = language_example // kotlin.String | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : MediaMetadata = apiInstance.mediaMetadata(contentId, attribute, language, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MediaApi#mediaMetadata")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MediaApi#mediaMetadata")
    e.printStackTrace()
}
```

### Parameters
| **contentId** | **kotlin.Int**|  | |
| **attribute** | **kotlin.String**|  | |
| **language** | **kotlin.String**|  | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**MediaMetadata**](MediaMetadata.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="mediaUploadCommit"></a>
# **mediaUploadCommit**
> MediaUpload mediaUploadCommit(uploadId, mediaUploadCommitRequest)

Writes a received and checked upload into its field of the draft (the draft is not published).

Optional: part of the feature set media; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = MediaApi()
val uploadId : kotlin.String = uploadId_example // kotlin.String | 
val mediaUploadCommitRequest : MediaUploadCommitRequest =  // MediaUploadCommitRequest | 
try {
    val result : MediaUpload = apiInstance.mediaUploadCommit(uploadId, mediaUploadCommitRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MediaApi#mediaUploadCommit")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MediaApi#mediaUploadCommit")
    e.printStackTrace()
}
```

### Parameters
| **uploadId** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **mediaUploadCommitRequest** | [**MediaUploadCommitRequest**](MediaUploadCommitRequest.md)|  | [optional] |

### Return type

[**MediaUpload**](MediaUpload.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="mediaUploadSign"></a>
# **mediaUploadSign**
> MediaUploadSigned mediaUploadSign(mediaUploadSignRequest)

A short-lived signed address to send one file to, for a file field of a draft of the requester.

Optional: part of the feature set media; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = MediaApi()
val mediaUploadSignRequest : MediaUploadSignRequest =  // MediaUploadSignRequest | 
try {
    val result : MediaUploadSigned = apiInstance.mediaUploadSign(mediaUploadSignRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MediaApi#mediaUploadSign")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MediaApi#mediaUploadSign")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **mediaUploadSignRequest** | [**MediaUploadSignRequest**](MediaUploadSignRequest.md)|  | |

### Return type

[**MediaUploadSigned**](MediaUploadSigned.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="mediaUploadStatus"></a>
# **mediaUploadStatus**
> MediaUpload mediaUploadStatus(uploadId, ifNoneMatch)

An upload of the requester: received, refused with the reason, committed.

Optional: part of the feature set media; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = MediaApi()
val uploadId : kotlin.String = uploadId_example // kotlin.String | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : MediaUpload = apiInstance.mediaUploadStatus(uploadId, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MediaApi#mediaUploadStatus")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MediaApi#mediaUploadStatus")
    e.printStackTrace()
}
```

### Parameters
| **uploadId** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**MediaUpload**](MediaUpload.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

