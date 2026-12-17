# WorkflowsApi

All URIs are relative to *http://localhost*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**workflowsGet**](WorkflowsApi.md#workflowsGet) | **GET** /workflows/definitions/{id} | One workflow with its events in order and the triggers that start it. |
| [**workflowsList**](WorkflowsApi.md#workflowsList) | **GET** /workflows/definitions | The workflows, by name, with their groups and how many events each has. |
| [**workflowsProcess**](WorkflowsApi.md#workflowsProcess) | **GET** /workflows/processes/{id} | One workflow process and what it waits for. |
| [**workflowsProcesses**](WorkflowsApi.md#workflowsProcesses) | **GET** /workflows/processes | The workflow processes of a status (waiting, stopped or all), oldest first, with the overview of the process list. |
| [**workflowsProcessesCancel**](WorkflowsApi.md#workflowsProcessesCancel) | **POST** /workflows/processes/{id}/cancel | Cancels a process as the process list does: a pending version becomes a draft again, its approval leaves the inbox, nothing is published. |
| [**workflowsTriggers**](WorkflowsApi.md#workflowsTriggers) | **GET** /workflows/triggers | Every trigger: the operation, before or after it, in words, and the workflow it starts. |


<a id="workflowsGet"></a>
# **workflowsGet**
> WorkflowsDetail workflowsGet(id, ifNoneMatch)

One workflow with its events in order and the triggers that start it.

Optional: part of the feature set workflows; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = WorkflowsApi()
val id : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : WorkflowsDetail = apiInstance.workflowsGet(id, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WorkflowsApi#workflowsGet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WorkflowsApi#workflowsGet")
    e.printStackTrace()
}
```

### Parameters
| **id** | **kotlin.Int**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**WorkflowsDetail**](WorkflowsDetail.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="workflowsList"></a>
# **workflowsList**
> WorkflowsList workflowsList(groupId, ifNoneMatch)

The workflows, by name, with their groups and how many events each has.

Optional: part of the feature set workflows; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = WorkflowsApi()
val groupId : kotlin.Int = 56 // kotlin.Int | Only the workflows of this group.
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : WorkflowsList = apiInstance.workflowsList(groupId, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WorkflowsApi#workflowsList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WorkflowsApi#workflowsList")
    e.printStackTrace()
}
```

### Parameters
| **groupId** | **kotlin.Int**| Only the workflows of this group. | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**WorkflowsList**](WorkflowsList.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="workflowsProcess"></a>
# **workflowsProcess**
> WorkflowsProcess workflowsProcess(id, ifNoneMatch)

One workflow process and what it waits for.

Optional: part of the feature set workflows; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = WorkflowsApi()
val id : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : WorkflowsProcess = apiInstance.workflowsProcess(id, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WorkflowsApi#workflowsProcess")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WorkflowsApi#workflowsProcess")
    e.printStackTrace()
}
```

### Parameters
| **id** | **kotlin.Int**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**WorkflowsProcess**](WorkflowsProcess.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="workflowsProcesses"></a>
# **workflowsProcesses**
> WorkflowsProcesses workflowsProcesses(status, limit, offset, ifNoneMatch)

The workflow processes of a status (waiting, stopped or all), oldest first, with the overview of the process list.

Optional: part of the feature set workflows; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = WorkflowsApi()
val status : kotlin.String = status_example // kotlin.String | 
val limit : kotlin.Int = 56 // kotlin.Int | 
val offset : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : WorkflowsProcesses = apiInstance.workflowsProcesses(status, limit, offset, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WorkflowsApi#workflowsProcesses")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WorkflowsApi#workflowsProcesses")
    e.printStackTrace()
}
```

### Parameters
| **status** | **kotlin.String**|  | [optional] [default to Status.WAITING] [enum: waiting, stopped, all] |
| **limit** | **kotlin.Int**|  | [optional] [default to 25] |
| **offset** | **kotlin.Int**|  | [optional] [default to 0] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**WorkflowsProcesses**](WorkflowsProcesses.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="workflowsProcessesCancel"></a>
# **workflowsProcessesCancel**
> WorkflowsCancelled workflowsProcessesCancel(id)

Cancels a process as the process list does: a pending version becomes a draft again, its approval leaves the inbox, nothing is published.

Optional: part of the feature set workflows; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = WorkflowsApi()
val id : kotlin.Int = 56 // kotlin.Int | 
try {
    val result : WorkflowsCancelled = apiInstance.workflowsProcessesCancel(id)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WorkflowsApi#workflowsProcessesCancel")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WorkflowsApi#workflowsProcessesCancel")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**|  | |

### Return type

[**WorkflowsCancelled**](WorkflowsCancelled.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="workflowsTriggers"></a>
# **workflowsTriggers**
> WorkflowsTriggers workflowsTriggers(ifNoneMatch)

Every trigger: the operation, before or after it, in words, and the workflow it starts.

Optional: part of the feature set workflows; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = WorkflowsApi()
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : WorkflowsTriggers = apiInstance.workflowsTriggers(ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WorkflowsApi#workflowsTriggers")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WorkflowsApi#workflowsTriggers")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**WorkflowsTriggers**](WorkflowsTriggers.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

