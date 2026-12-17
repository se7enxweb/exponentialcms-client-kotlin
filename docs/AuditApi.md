# AuditApi

All URIs are relative to *http://localhost*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**auditChains**](AuditApi.md#auditChains) | **GET** /audit/chains | The state of the hash chain of each channel the requester may read. |
| [**auditEvent**](AuditApi.md#auditEvent) | **GET** /audit/events/{id} | One audit event. |
| [**auditEvents**](AuditApi.md#auditEvents) | **GET** /audit/events | Audit events, newest first, with the filters of the audit console. |


<a id="auditChains"></a>
# **auditChains**
> AuditChains auditChains(ifNoneMatch)

The state of the hash chain of each channel the requester may read.

Optional: part of the feature set audit; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = AuditApi()
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : AuditChains = apiInstance.auditChains(ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AuditApi#auditChains")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AuditApi#auditChains")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**AuditChains**](AuditChains.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="auditEvent"></a>
# **auditEvent**
> AuditEvent auditEvent(id, ifNoneMatch)

One audit event.

Optional: part of the feature set audit; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = AuditApi()
val id : kotlin.String = id_example // kotlin.String | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : AuditEvent = apiInstance.auditEvent(id, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AuditApi#auditEvent")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AuditApi#auditEvent")
    e.printStackTrace()
}
```

### Parameters
| **id** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**AuditEvent**](AuditEvent.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="auditEvents"></a>
# **auditEvents**
> AuditEvents auditEvents(channel, name, user, login, `object`, target, result, severity, request, from, to, q, limit, offset, ifNoneMatch)

Audit events, newest first, with the filters of the audit console.

Optional: part of the feature set audit; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = AuditApi()
val channel : kotlin.String = channel_example // kotlin.String | 
val name : kotlin.String = name_example // kotlin.String | 
val user : kotlin.String = user_example // kotlin.String | 
val login : kotlin.String = login_example // kotlin.String | 
val `object` : kotlin.String = `object`_example // kotlin.String | 
val target : kotlin.String = target_example // kotlin.String | 
val result : kotlin.String = result_example // kotlin.String | 
val severity : kotlin.String = severity_example // kotlin.String | 
val request : kotlin.String = request_example // kotlin.String | 
val from : kotlin.String = from_example // kotlin.String | 
val to : kotlin.String = to_example // kotlin.String | 
val q : kotlin.String = q_example // kotlin.String | 
val limit : kotlin.Int = 56 // kotlin.Int | 
val offset : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : AuditEvents = apiInstance.auditEvents(channel, name, user, login, `object`, target, result, severity, request, from, to, q, limit, offset, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AuditApi#auditEvents")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AuditApi#auditEvents")
    e.printStackTrace()
}
```

### Parameters
| **channel** | **kotlin.String**|  | [optional] |
| **name** | **kotlin.String**|  | [optional] |
| **user** | **kotlin.String**|  | [optional] |
| **login** | **kotlin.String**|  | [optional] |
| **&#x60;object&#x60;** | **kotlin.String**|  | [optional] |
| **target** | **kotlin.String**|  | [optional] |
| **result** | **kotlin.String**|  | [optional] |
| **severity** | **kotlin.String**|  | [optional] |
| **request** | **kotlin.String**|  | [optional] |
| **from** | **kotlin.String**|  | [optional] |
| **to** | **kotlin.String**|  | [optional] |
| **q** | **kotlin.String**|  | [optional] |
| **limit** | **kotlin.Int**|  | [optional] [default to 50] |
| **offset** | **kotlin.Int**|  | [optional] [default to 0] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**AuditEvents**](AuditEvents.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

