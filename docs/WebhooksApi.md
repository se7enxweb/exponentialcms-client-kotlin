# WebhooksApi

All URIs are relative to *http://localhost*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**webhooksCreate**](WebhooksApi.md#webhooksCreate) | **POST** /webhooks/endpoints | Adds an end point, kept in the database, as Setup &gt; GraphQL does; its signing secret is made, kept in the secret store and answered this once, never again. |
| [**webhooksDelete**](WebhooksApi.md#webhooksDelete) | **DELETE** /webhooks/endpoints/{name} | Removes an end point and its own signing secret; deliveries still waiting for it are given up at the next run. |
| [**webhooksDeliveries**](WebhooksApi.md#webhooksDeliveries) | **GET** /webhooks/deliveries | The delivery log, newest first, by end point and result. |
| [**webhooksEventKinds**](WebhooksApi.md#webhooksEventKinds) | **GET** /webhooks/event-kinds | Every event kind an end point can ask for: content, explicit, test and package kinds. |
| [**webhooksGet**](WebhooksApi.md#webhooksGet) | **GET** /webhooks/endpoints/{name} | One webhook end point. |
| [**webhooksList**](WebhooksApi.md#webhooksList) | **GET** /webhooks/endpoints | The webhook end points with their state, waiting and failed deliveries. |
| [**webhooksReplay**](WebhooksApi.md#webhooksReplay) | **POST** /webhooks/deliveries/replay | Sends a delivery again with its own delivery id (receivers de-duplicate by it), or the deliveries of an end point in a time range; never an event for one recipient. |
| [**webhooksSecretRotate**](WebhooksApi.md#webhooksSecretRotate) | **POST** /webhooks/endpoints/{name}/secret | Replaces the signing secret of an end point with a new one, answered this once; every delivery from now on is signed with it. |
| [**webhooksTest**](WebhooksApi.md#webhooksTest) | **POST** /webhooks/endpoints/{name}/test | Send a signed ping to an end point now and answer what the receiver said. |
| [**webhooksUpdate**](WebhooksApi.md#webhooksUpdate) | **PATCH** /webhooks/endpoints/{name} | Changes an end point: what is named is replaced, the rest stays; the signing secret stays (webhooks.secret.rotate replaces it). |


<a id="webhooksCreate"></a>
# **webhooksCreate**
> WebhooksSaved webhooksCreate(webhooksCreateRequest)

Adds an end point, kept in the database, as Setup &gt; GraphQL does; its signing secret is made, kept in the secret store and answered this once, never again.

Optional: part of the feature set webhooks; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = WebhooksApi()
val webhooksCreateRequest : WebhooksCreateRequest =  // WebhooksCreateRequest | 
try {
    val result : WebhooksSaved = apiInstance.webhooksCreate(webhooksCreateRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WebhooksApi#webhooksCreate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WebhooksApi#webhooksCreate")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **webhooksCreateRequest** | [**WebhooksCreateRequest**](WebhooksCreateRequest.md)|  | |

### Return type

[**WebhooksSaved**](WebhooksSaved.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="webhooksDelete"></a>
# **webhooksDelete**
> WebhooksDeleted webhooksDelete(name)

Removes an end point and its own signing secret; deliveries still waiting for it are given up at the next run.

Optional: part of the feature set webhooks; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = WebhooksApi()
val name : kotlin.String = name_example // kotlin.String | 
try {
    val result : WebhooksDeleted = apiInstance.webhooksDelete(name)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WebhooksApi#webhooksDelete")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WebhooksApi#webhooksDelete")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **name** | **kotlin.String**|  | |

### Return type

[**WebhooksDeleted**](WebhooksDeleted.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="webhooksDeliveries"></a>
# **webhooksDeliveries**
> WebhooksDeliveries webhooksDeliveries(endpoint, result, limit, ifNoneMatch)

The delivery log, newest first, by end point and result.

Optional: part of the feature set webhooks; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = WebhooksApi()
val endpoint : kotlin.String = endpoint_example // kotlin.String | 
val result : kotlin.String = result_example // kotlin.String | 
val limit : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : WebhooksDeliveries = apiInstance.webhooksDeliveries(endpoint, result, limit, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WebhooksApi#webhooksDeliveries")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WebhooksApi#webhooksDeliveries")
    e.printStackTrace()
}
```

### Parameters
| **endpoint** | **kotlin.String**|  | [optional] |
| **result** | **kotlin.String**|  | [optional] [enum: sent, retry, gave-up] |
| **limit** | **kotlin.Int**|  | [optional] [default to 50] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**WebhooksDeliveries**](WebhooksDeliveries.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="webhooksEventKinds"></a>
# **webhooksEventKinds**
> WebhooksEventKinds webhooksEventKinds(ifNoneMatch)

Every event kind an end point can ask for: content, explicit, test and package kinds.

Optional: part of the feature set webhooks; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = WebhooksApi()
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : WebhooksEventKinds = apiInstance.webhooksEventKinds(ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WebhooksApi#webhooksEventKinds")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WebhooksApi#webhooksEventKinds")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**WebhooksEventKinds**](WebhooksEventKinds.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="webhooksGet"></a>
# **webhooksGet**
> WebhooksEndpoint webhooksGet(name, ifNoneMatch)

One webhook end point.

Optional: part of the feature set webhooks; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = WebhooksApi()
val name : kotlin.String = name_example // kotlin.String | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : WebhooksEndpoint = apiInstance.webhooksGet(name, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WebhooksApi#webhooksGet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WebhooksApi#webhooksGet")
    e.printStackTrace()
}
```

### Parameters
| **name** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**WebhooksEndpoint**](WebhooksEndpoint.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="webhooksList"></a>
# **webhooksList**
> WebhooksEndpoints webhooksList(ifNoneMatch)

The webhook end points with their state, waiting and failed deliveries.

Optional: part of the feature set webhooks; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = WebhooksApi()
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : WebhooksEndpoints = apiInstance.webhooksList(ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WebhooksApi#webhooksList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WebhooksApi#webhooksList")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**WebhooksEndpoints**](WebhooksEndpoints.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="webhooksReplay"></a>
# **webhooksReplay**
> WebhooksReplay webhooksReplay(webhooksReplayRequest)

Sends a delivery again with its own delivery id (receivers de-duplicate by it), or the deliveries of an end point in a time range; never an event for one recipient.

Optional: part of the feature set webhooks; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = WebhooksApi()
val webhooksReplayRequest : WebhooksReplayRequest =  // WebhooksReplayRequest | 
try {
    val result : WebhooksReplay = apiInstance.webhooksReplay(webhooksReplayRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WebhooksApi#webhooksReplay")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WebhooksApi#webhooksReplay")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **webhooksReplayRequest** | [**WebhooksReplayRequest**](WebhooksReplayRequest.md)|  | [optional] |

### Return type

[**WebhooksReplay**](WebhooksReplay.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="webhooksSecretRotate"></a>
# **webhooksSecretRotate**
> WebhooksSecret webhooksSecretRotate(name, webhooksSecretRotateRequest)

Replaces the signing secret of an end point with a new one, answered this once; every delivery from now on is signed with it.

Optional: part of the feature set webhooks; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = WebhooksApi()
val name : kotlin.String = name_example // kotlin.String | 
val webhooksSecretRotateRequest : WebhooksSecretRotateRequest =  // WebhooksSecretRotateRequest | 
try {
    val result : WebhooksSecret = apiInstance.webhooksSecretRotate(name, webhooksSecretRotateRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WebhooksApi#webhooksSecretRotate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WebhooksApi#webhooksSecretRotate")
    e.printStackTrace()
}
```

### Parameters
| **name** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **webhooksSecretRotateRequest** | [**WebhooksSecretRotateRequest**](WebhooksSecretRotateRequest.md)|  | [optional] |

### Return type

[**WebhooksSecret**](WebhooksSecret.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="webhooksTest"></a>
# **webhooksTest**
> WebhooksTestResult webhooksTest(name)

Send a signed ping to an end point now and answer what the receiver said.

Optional: part of the feature set webhooks; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = WebhooksApi()
val name : kotlin.String = name_example // kotlin.String | 
try {
    val result : WebhooksTestResult = apiInstance.webhooksTest(name)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WebhooksApi#webhooksTest")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WebhooksApi#webhooksTest")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **name** | **kotlin.String**|  | |

### Return type

[**WebhooksTestResult**](WebhooksTestResult.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="webhooksUpdate"></a>
# **webhooksUpdate**
> WebhooksSaved webhooksUpdate(name, webhooksUpdateRequest)

Changes an end point: what is named is replaced, the rest stays; the signing secret stays (webhooks.secret.rotate replaces it).

Optional: part of the feature set webhooks; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = WebhooksApi()
val name : kotlin.String = name_example // kotlin.String | 
val webhooksUpdateRequest : WebhooksUpdateRequest =  // WebhooksUpdateRequest | 
try {
    val result : WebhooksSaved = apiInstance.webhooksUpdate(name, webhooksUpdateRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WebhooksApi#webhooksUpdate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WebhooksApi#webhooksUpdate")
    e.printStackTrace()
}
```

### Parameters
| **name** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **webhooksUpdateRequest** | [**WebhooksUpdateRequest**](WebhooksUpdateRequest.md)|  | [optional] |

### Return type

[**WebhooksSaved**](WebhooksSaved.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

