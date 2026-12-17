# CommunityApi

All URIs are relative to *http://localhost*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**communityCommentsAdd**](CommunityApi.md#communityCommentsAdd) | **POST** /community/comments | Comments on a node, as the requester (anonymous when the anonymous role may). |
| [**communityCommentsList**](CommunityApi.md#communityCommentsList) | **GET** /community/comments | The comments below a node, oldest or newest first. |
| [**communityCommentsModerate**](CommunityApi.md#communityCommentsModerate) | **POST** /community/comments/{nodeId}/moderate | Hides or reveals a comment or a review (moderation). |
| [**communityPollsResults**](CommunityApi.md#communityPollsResults) | **GET** /community/polls/{nodeId}/results | The votes of a poll per choice; vote with forms.submit. |
| [**communityReviewsAdd**](CommunityApi.md#communityReviewsAdd) | **POST** /community/reviews | Reviews a product: the fields of the review class, rating 1 to 5. |
| [**communityReviewsList**](CommunityApi.md#communityReviewsList) | **GET** /community/reviews | The reviews of a product, newest first, with the average and the stars. |


<a id="communityCommentsAdd"></a>
# **communityCommentsAdd**
> CommunityEntry communityCommentsAdd(communityCommentsAddRequest)

Comments on a node, as the requester (anonymous when the anonymous role may).

Optional: part of the feature set community; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = CommunityApi()
val communityCommentsAddRequest : CommunityCommentsAddRequest =  // CommunityCommentsAddRequest | 
try {
    val result : CommunityEntry = apiInstance.communityCommentsAdd(communityCommentsAddRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling CommunityApi#communityCommentsAdd")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling CommunityApi#communityCommentsAdd")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **communityCommentsAddRequest** | [**CommunityCommentsAddRequest**](CommunityCommentsAddRequest.md)|  | |

### Return type

[**CommunityEntry**](CommunityEntry.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="communityCommentsList"></a>
# **communityCommentsList**
> CommunityEntries communityCommentsList(nodeId, order, limit, offset, ifNoneMatch)

The comments below a node, oldest or newest first.

Optional: part of the feature set community; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = CommunityApi()
val nodeId : kotlin.Int = 56 // kotlin.Int | 
val order : kotlin.String = order_example // kotlin.String | 
val limit : kotlin.Int = 56 // kotlin.Int | 
val offset : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : CommunityEntries = apiInstance.communityCommentsList(nodeId, order, limit, offset, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling CommunityApi#communityCommentsList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling CommunityApi#communityCommentsList")
    e.printStackTrace()
}
```

### Parameters
| **nodeId** | **kotlin.Int**|  | |
| **order** | **kotlin.String**|  | [optional] [default to Order.OLDEST] [enum: oldest, newest] |
| **limit** | **kotlin.Int**|  | [optional] [default to 25] |
| **offset** | **kotlin.Int**|  | [optional] [default to 0] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**CommunityEntries**](CommunityEntries.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="communityCommentsModerate"></a>
# **communityCommentsModerate**
> CommunityEntry communityCommentsModerate(nodeId, communityCommentsModerateRequest)

Hides or reveals a comment or a review (moderation).

Optional: part of the feature set community; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = CommunityApi()
val nodeId : kotlin.Int = 56 // kotlin.Int | 
val communityCommentsModerateRequest : CommunityCommentsModerateRequest =  // CommunityCommentsModerateRequest | 
try {
    val result : CommunityEntry = apiInstance.communityCommentsModerate(nodeId, communityCommentsModerateRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling CommunityApi#communityCommentsModerate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling CommunityApi#communityCommentsModerate")
    e.printStackTrace()
}
```

### Parameters
| **nodeId** | **kotlin.Int**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **communityCommentsModerateRequest** | [**CommunityCommentsModerateRequest**](CommunityCommentsModerateRequest.md)|  | |

### Return type

[**CommunityEntry**](CommunityEntry.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="communityPollsResults"></a>
# **communityPollsResults**
> CommunityPollResults communityPollsResults(nodeId, ifNoneMatch)

The votes of a poll per choice; vote with forms.submit.

Optional: part of the feature set community; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = CommunityApi()
val nodeId : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : CommunityPollResults = apiInstance.communityPollsResults(nodeId, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling CommunityApi#communityPollsResults")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling CommunityApi#communityPollsResults")
    e.printStackTrace()
}
```

### Parameters
| **nodeId** | **kotlin.Int**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**CommunityPollResults**](CommunityPollResults.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="communityReviewsAdd"></a>
# **communityReviewsAdd**
> CommunityEntry communityReviewsAdd(communityReviewsAddRequest)

Reviews a product: the fields of the review class, rating 1 to 5.

Optional: part of the feature set community; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = CommunityApi()
val communityReviewsAddRequest : CommunityReviewsAddRequest =  // CommunityReviewsAddRequest | 
try {
    val result : CommunityEntry = apiInstance.communityReviewsAdd(communityReviewsAddRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling CommunityApi#communityReviewsAdd")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling CommunityApi#communityReviewsAdd")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **communityReviewsAddRequest** | [**CommunityReviewsAddRequest**](CommunityReviewsAddRequest.md)|  | |

### Return type

[**CommunityEntry**](CommunityEntry.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="communityReviewsList"></a>
# **communityReviewsList**
> CommunityReviews communityReviewsList(nodeId, limit, ifNoneMatch)

The reviews of a product, newest first, with the average and the stars.

Optional: part of the feature set community; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = CommunityApi()
val nodeId : kotlin.Int = 56 // kotlin.Int | 
val limit : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : CommunityReviews = apiInstance.communityReviewsList(nodeId, limit, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling CommunityApi#communityReviewsList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling CommunityApi#communityReviewsList")
    e.printStackTrace()
}
```

### Parameters
| **nodeId** | **kotlin.Int**|  | |
| **limit** | **kotlin.Int**|  | [optional] [default to 25] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**CommunityReviews**](CommunityReviews.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

