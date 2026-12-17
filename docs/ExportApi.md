# ExportApi

All URIs are relative to *http://localhost*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**exportPdf**](ExportApi.md#exportPdf) | **POST** /export/pdf | Plans a PDF of a node (dryRun: nothing written) or starts the job that draws it. |
| [**exportPdfDownload**](ExportApi.md#exportPdfDownload) | **GET** /export/pdf/{id}/download | A short-lived signed address of the finished PDF, for the user who asked for it or content/jobs. |
| [**exportPdfJob**](ExportApi.md#exportPdfJob) | **GET** /export/pdf/{id} | A PDF job: its state and progress. |


<a id="exportPdf"></a>
# **exportPdf**
> ExportPdfStart exportPdf(exportPdfRequest)

Plans a PDF of a node (dryRun: nothing written) or starts the job that draws it.

Optional: part of the feature set export; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = ExportApi()
val exportPdfRequest : ExportPdfRequest =  // ExportPdfRequest | 
try {
    val result : ExportPdfStart = apiInstance.exportPdf(exportPdfRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ExportApi#exportPdf")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ExportApi#exportPdf")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **exportPdfRequest** | [**ExportPdfRequest**](ExportPdfRequest.md)|  | |

### Return type

[**ExportPdfStart**](ExportPdfStart.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="exportPdfDownload"></a>
# **exportPdfDownload**
> ExportPdfDownload exportPdfDownload(id, ifNoneMatch)

A short-lived signed address of the finished PDF, for the user who asked for it or content/jobs.

Optional: part of the feature set export; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = ExportApi()
val id : kotlin.String = id_example // kotlin.String | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : ExportPdfDownload = apiInstance.exportPdfDownload(id, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ExportApi#exportPdfDownload")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ExportApi#exportPdfDownload")
    e.printStackTrace()
}
```

### Parameters
| **id** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**ExportPdfDownload**](ExportPdfDownload.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="exportPdfJob"></a>
# **exportPdfJob**
> ExportPdfJob exportPdfJob(id, ifNoneMatch)

A PDF job: its state and progress.

Optional: part of the feature set export; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = ExportApi()
val id : kotlin.String = id_example // kotlin.String | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : ExportPdfJob = apiInstance.exportPdfJob(id, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ExportApi#exportPdfJob")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ExportApi#exportPdfJob")
    e.printStackTrace()
}
```

### Parameters
| **id** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**ExportPdfJob**](ExportPdfJob.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

