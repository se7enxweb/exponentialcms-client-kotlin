# BulkApi

All URIs are relative to *http://localhost*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**bulkContentJobTypes**](BulkApi.md#bulkContentJobTypes) | **GET** /bulk/content-job-types | The content job types the API may start, with their parameters. |
| [**bulkContentJobsCancel**](BulkApi.md#bulkContentJobsCancel) | **POST** /bulk/content-jobs/{id}/cancel | Cancels a content job: a queued or failed one at once, a running one after its current batch. |
| [**bulkContentJobsDownload**](BulkApi.md#bulkContentJobsDownload) | **GET** /bulk/content-jobs/{id}/download | A short-lived signed address of the file of a finished export (contentexport), for its owner or content/jobs. |
| [**bulkContentJobsGet**](BulkApi.md#bulkContentJobsGet) | **GET** /bulk/content-jobs/{id} | One content job with its progress and result. |
| [**bulkContentJobsList**](BulkApi.md#bulkContentJobsList) | **GET** /bulk/content-jobs | Content jobs, newest first: the requester&#39;s own, or everybody&#39;s with content/jobs. |
| [**bulkContentJobsStart**](BulkApi.md#bulkContentJobsStart) | **POST** /bulk/content-jobs | Plans a content job (dryRun: nodes, locks, nothing written) or creates it and starts its worker. |


<a id="bulkContentJobTypes"></a>
# **bulkContentJobTypes**
> BulkContentJobTypes bulkContentJobTypes(ifNoneMatch)

The content job types the API may start, with their parameters.

Optional: part of the feature set bulk; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = BulkApi()
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : BulkContentJobTypes = apiInstance.bulkContentJobTypes(ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BulkApi#bulkContentJobTypes")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BulkApi#bulkContentJobTypes")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**BulkContentJobTypes**](BulkContentJobTypes.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="bulkContentJobsCancel"></a>
# **bulkContentJobsCancel**
> BulkContentJob bulkContentJobsCancel(id)

Cancels a content job: a queued or failed one at once, a running one after its current batch.

Optional: part of the feature set bulk; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = BulkApi()
val id : kotlin.String = id_example // kotlin.String | 
try {
    val result : BulkContentJob = apiInstance.bulkContentJobsCancel(id)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BulkApi#bulkContentJobsCancel")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BulkApi#bulkContentJobsCancel")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.String**|  | |

### Return type

[**BulkContentJob**](BulkContentJob.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="bulkContentJobsDownload"></a>
# **bulkContentJobsDownload**
> BulkContentJobDownload bulkContentJobsDownload(id, ifNoneMatch)

A short-lived signed address of the file of a finished export (contentexport), for its owner or content/jobs.

Optional: part of the feature set bulk; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = BulkApi()
val id : kotlin.String = id_example // kotlin.String | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : BulkContentJobDownload = apiInstance.bulkContentJobsDownload(id, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BulkApi#bulkContentJobsDownload")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BulkApi#bulkContentJobsDownload")
    e.printStackTrace()
}
```

### Parameters
| **id** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**BulkContentJobDownload**](BulkContentJobDownload.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="bulkContentJobsGet"></a>
# **bulkContentJobsGet**
> BulkContentJob bulkContentJobsGet(id, ifNoneMatch)

One content job with its progress and result.

Optional: part of the feature set bulk; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = BulkApi()
val id : kotlin.String = id_example // kotlin.String | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : BulkContentJob = apiInstance.bulkContentJobsGet(id, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BulkApi#bulkContentJobsGet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BulkApi#bulkContentJobsGet")
    e.printStackTrace()
}
```

### Parameters
| **id** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**BulkContentJob**](BulkContentJob.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="bulkContentJobsList"></a>
# **bulkContentJobsList**
> BulkContentJobPage bulkContentJobsList(state, all, limit, offset, ifNoneMatch)

Content jobs, newest first: the requester&#39;s own, or everybody&#39;s with content/jobs.

Optional: part of the feature set bulk; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = BulkApi()
val state : kotlin.String = state_example // kotlin.String | 
val all : kotlin.Boolean = true // kotlin.Boolean | Everybody's jobs (content/jobs).
val limit : kotlin.Int = 56 // kotlin.Int | 
val offset : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : BulkContentJobPage = apiInstance.bulkContentJobsList(state, all, limit, offset, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BulkApi#bulkContentJobsList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BulkApi#bulkContentJobsList")
    e.printStackTrace()
}
```

### Parameters
| **state** | **kotlin.String**|  | [optional] [default to State.ALL] [enum: all, queued, running, done, failed, cancelled] |
| **all** | **kotlin.Boolean**| Everybody&#39;s jobs (content/jobs). | [optional] [default to false] |
| **limit** | **kotlin.Int**|  | [optional] [default to 20] |
| **offset** | **kotlin.Int**|  | [optional] [default to 0] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**BulkContentJobPage**](BulkContentJobPage.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="bulkContentJobsStart"></a>
# **bulkContentJobsStart**
> BulkContentJobStart bulkContentJobsStart(bulkContentJobsStartRequest)

Plans a content job (dryRun: nodes, locks, nothing written) or creates it and starts its worker.

Optional: part of the feature set bulk; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = BulkApi()
val bulkContentJobsStartRequest : BulkContentJobsStartRequest =  // BulkContentJobsStartRequest | 
try {
    val result : BulkContentJobStart = apiInstance.bulkContentJobsStart(bulkContentJobsStartRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BulkApi#bulkContentJobsStart")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BulkApi#bulkContentJobsStart")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **bulkContentJobsStartRequest** | [**BulkContentJobsStartRequest**](BulkContentJobsStartRequest.md)|  | |

### Return type

[**BulkContentJobStart**](BulkContentJobStart.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

