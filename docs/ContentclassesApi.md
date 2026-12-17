# ContentclassesApi

All URIs are relative to *http://localhost*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**contentclassesDatatypes**](ContentclassesApi.md#contentclassesDatatypes) | **GET** /contentclasses/datatypes | The datatypes a class attribute can have here (content.ini AvailableDataTypes[]), with what each supports and how often it is used. |
| [**contentclassesGet**](ContentclassesApi.md#contentclassesGet) | **GET** /contentclasses/{id} | One class with its patterns, default sort, translations, groups, a draft in the class editor and every attribute definition. |
| [**contentclassesGroups**](ContentclassesApi.md#contentclassesGroups) | **GET** /contentclasses/groups | The class groups by name, with how many classes each has. |
| [**contentclassesList**](ContentclassesApi.md#contentclassesList) | **GET** /contentclasses | The defined content classes by name: ids, groups, object counts, whether the content API serves them. |


<a id="contentclassesDatatypes"></a>
# **contentclassesDatatypes**
> ContentclassesDatatypes contentclassesDatatypes(ifNoneMatch)

The datatypes a class attribute can have here (content.ini AvailableDataTypes[]), with what each supports and how often it is used.

Optional: part of the feature set contentclasses; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = ContentclassesApi()
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : ContentclassesDatatypes = apiInstance.contentclassesDatatypes(ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ContentclassesApi#contentclassesDatatypes")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ContentclassesApi#contentclassesDatatypes")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**ContentclassesDatatypes**](ContentclassesDatatypes.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="contentclassesGet"></a>
# **contentclassesGet**
> ContentclassesClass contentclassesGet(id, ifNoneMatch)

One class with its patterns, default sort, translations, groups, a draft in the class editor and every attribute definition.

Optional: part of the feature set contentclasses; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = ContentclassesApi()
val id : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : ContentclassesClass = apiInstance.contentclassesGet(id, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ContentclassesApi#contentclassesGet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ContentclassesApi#contentclassesGet")
    e.printStackTrace()
}
```

### Parameters
| **id** | **kotlin.Int**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**ContentclassesClass**](ContentclassesClass.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="contentclassesGroups"></a>
# **contentclassesGroups**
> ContentclassesGroups contentclassesGroups(ifNoneMatch)

The class groups by name, with how many classes each has.

Optional: part of the feature set contentclasses; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = ContentclassesApi()
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : ContentclassesGroups = apiInstance.contentclassesGroups(ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ContentclassesApi#contentclassesGroups")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ContentclassesApi#contentclassesGroups")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**ContentclassesGroups**](ContentclassesGroups.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="contentclassesList"></a>
# **contentclassesList**
> ContentclassesList contentclassesList(groupId, q, remoteId, container, ifNoneMatch)

The defined content classes by name: ids, groups, object counts, whether the content API serves them.

Optional: part of the feature set contentclasses; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = ContentclassesApi()
val groupId : kotlin.Int = 56 // kotlin.Int | Only the classes of this group.
val q : kotlin.String = q_example // kotlin.String | Text the name or identifier contains.
val remoteId : kotlin.String = remoteId_example // kotlin.String | Only the class with this remote id.
val container : kotlin.Boolean = true // kotlin.Boolean | Only containers (true) or only the others (false).
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : ContentclassesList = apiInstance.contentclassesList(groupId, q, remoteId, container, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ContentclassesApi#contentclassesList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ContentclassesApi#contentclassesList")
    e.printStackTrace()
}
```

### Parameters
| **groupId** | **kotlin.Int**| Only the classes of this group. | [optional] |
| **q** | **kotlin.String**| Text the name or identifier contains. | [optional] |
| **remoteId** | **kotlin.String**| Only the class with this remote id. | [optional] |
| **container** | **kotlin.Boolean**| Only containers (true) or only the others (false). | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**ContentclassesList**](ContentclassesList.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

