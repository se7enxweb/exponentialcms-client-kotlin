# ObjectsApi

All URIs are relative to *http://localhost*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**objectsRelations**](ObjectsApi.md#objectsRelations) | **GET** /objects/relations/{objectId} | The objects related to an object, outgoing and reverse, with the kind of relation (common, embed, link, attribute). |
| [**objectsRelationsAdd**](ObjectsApi.md#objectsRelationsAdd) | **POST** /objects/relations/{objectId}/drafts/{version}/add | Relates objects to the requester&#39;s own draft (common relations), as Add related objects of the edit form; the object itself and relations it has already are skipped. |
| [**objectsRelationsRemove**](ObjectsApi.md#objectsRelationsRemove) | **POST** /objects/relations/{objectId}/drafts/{version}/remove | Takes common relations off the requester&#39;s own draft, as Remove of the edit form&#39;s related objects; relations from the fields (embed, link, attribute) stay. |
| [**objectsSections**](ObjectsApi.md#objectsSections) | **GET** /objects/sections | The sections of the installation. |
| [**objectsSectionsAssign**](ObjectsApi.md#objectsSectionsAssign) | **POST** /objects/sections/{sectionId}/assign | Gives a section to the object of a node and, by scope, the objects below it, as the page section/assign does. |
| [**objectsStates**](ObjectsApi.md#objectsStates) | **GET** /objects/states/{objectId} | The object&#39;s state in each state group. |
| [**objectsStatesSet**](ObjectsApi.md#objectsStatesSet) | **PUT** /objects/states/{objectId} | Sets states of an object as the page state/assign does: group/state identifiers, one per group, each one the requester may assign. |
| [**objectsTrash**](ObjectsApi.md#objectsTrash) | **GET** /objects/trash | The trash, newest first, by words in the name. |
| [**objectsTrashPurge**](ObjectsApi.md#objectsTrashPurge) | **POST** /objects/trash/purge | Purges objects of the trash for good, as Remove on the trash page does; an id not in the trash is skipped, never touched. |
| [**objectsTrashRestore**](ObjectsApi.md#objectsTrashRestore) | **POST** /objects/trash/{objectId}/restore | Restores an object of the trash below its original parent, or below parentNodeId, as the page content/restore does. |


<a id="objectsRelations"></a>
# **objectsRelations**
> ObjectsRelations objectsRelations(objectId, direction, limit, ifNoneMatch)

The objects related to an object, outgoing and reverse, with the kind of relation (common, embed, link, attribute).

Optional: part of the feature set objects; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = ObjectsApi()
val objectId : kotlin.Int = 56 // kotlin.Int | 
val direction : kotlin.String = direction_example // kotlin.String | 
val limit : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : ObjectsRelations = apiInstance.objectsRelations(objectId, direction, limit, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ObjectsApi#objectsRelations")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ObjectsApi#objectsRelations")
    e.printStackTrace()
}
```

### Parameters
| **objectId** | **kotlin.Int**|  | |
| **direction** | **kotlin.String**|  | [optional] [default to Direction.BOTH] [enum: out, in, both] |
| **limit** | **kotlin.Int**|  | [optional] [default to 50] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**ObjectsRelations**](ObjectsRelations.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="objectsRelationsAdd"></a>
# **objectsRelationsAdd**
> ObjectsDraftRelations objectsRelationsAdd(objectId, version, objectsRelationsAddRequest)

Relates objects to the requester&#39;s own draft (common relations), as Add related objects of the edit form; the object itself and relations it has already are skipped.

Optional: part of the feature set objects; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = ObjectsApi()
val objectId : kotlin.Int = 56 // kotlin.Int | 
val version : kotlin.Int = 56 // kotlin.Int | 
val objectsRelationsAddRequest : ObjectsRelationsAddRequest =  // ObjectsRelationsAddRequest | 
try {
    val result : ObjectsDraftRelations = apiInstance.objectsRelationsAdd(objectId, version, objectsRelationsAddRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ObjectsApi#objectsRelationsAdd")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ObjectsApi#objectsRelationsAdd")
    e.printStackTrace()
}
```

### Parameters
| **objectId** | **kotlin.Int**|  | |
| **version** | **kotlin.Int**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **objectsRelationsAddRequest** | [**ObjectsRelationsAddRequest**](ObjectsRelationsAddRequest.md)|  | |

### Return type

[**ObjectsDraftRelations**](ObjectsDraftRelations.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="objectsRelationsRemove"></a>
# **objectsRelationsRemove**
> ObjectsDraftRelations objectsRelationsRemove(objectId, version, objectsRelationsRemoveRequest)

Takes common relations off the requester&#39;s own draft, as Remove of the edit form&#39;s related objects; relations from the fields (embed, link, attribute) stay.

Optional: part of the feature set objects; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = ObjectsApi()
val objectId : kotlin.Int = 56 // kotlin.Int | 
val version : kotlin.Int = 56 // kotlin.Int | 
val objectsRelationsRemoveRequest : ObjectsRelationsRemoveRequest =  // ObjectsRelationsRemoveRequest | 
try {
    val result : ObjectsDraftRelations = apiInstance.objectsRelationsRemove(objectId, version, objectsRelationsRemoveRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ObjectsApi#objectsRelationsRemove")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ObjectsApi#objectsRelationsRemove")
    e.printStackTrace()
}
```

### Parameters
| **objectId** | **kotlin.Int**|  | |
| **version** | **kotlin.Int**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **objectsRelationsRemoveRequest** | [**ObjectsRelationsRemoveRequest**](ObjectsRelationsRemoveRequest.md)|  | |

### Return type

[**ObjectsDraftRelations**](ObjectsDraftRelations.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="objectsSections"></a>
# **objectsSections**
> ObjectsSections objectsSections(ifNoneMatch)

The sections of the installation.

Optional: part of the feature set objects; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = ObjectsApi()
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : ObjectsSections = apiInstance.objectsSections(ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ObjectsApi#objectsSections")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ObjectsApi#objectsSections")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**ObjectsSections**](ObjectsSections.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="objectsSectionsAssign"></a>
# **objectsSectionsAssign**
> ObjectsSectionAssigned objectsSectionsAssign(sectionId, objectsSectionsAssignRequest)

Gives a section to the object of a node and, by scope, the objects below it, as the page section/assign does.

Optional: part of the feature set objects; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = ObjectsApi()
val sectionId : kotlin.Int = 56 // kotlin.Int | 
val objectsSectionsAssignRequest : ObjectsSectionsAssignRequest =  // ObjectsSectionsAssignRequest | 
try {
    val result : ObjectsSectionAssigned = apiInstance.objectsSectionsAssign(sectionId, objectsSectionsAssignRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ObjectsApi#objectsSectionsAssign")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ObjectsApi#objectsSectionsAssign")
    e.printStackTrace()
}
```

### Parameters
| **sectionId** | **kotlin.Int**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **objectsSectionsAssignRequest** | [**ObjectsSectionsAssignRequest**](ObjectsSectionsAssignRequest.md)|  | |

### Return type

[**ObjectsSectionAssigned**](ObjectsSectionAssigned.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="objectsStates"></a>
# **objectsStates**
> ObjectsStates objectsStates(objectId, ifNoneMatch)

The object&#39;s state in each state group.

Optional: part of the feature set objects; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = ObjectsApi()
val objectId : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : ObjectsStates = apiInstance.objectsStates(objectId, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ObjectsApi#objectsStates")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ObjectsApi#objectsStates")
    e.printStackTrace()
}
```

### Parameters
| **objectId** | **kotlin.Int**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**ObjectsStates**](ObjectsStates.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="objectsStatesSet"></a>
# **objectsStatesSet**
> ObjectsStatesSet objectsStatesSet(objectId, objectsStatesSetRequest)

Sets states of an object as the page state/assign does: group/state identifiers, one per group, each one the requester may assign.

Optional: part of the feature set objects; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = ObjectsApi()
val objectId : kotlin.Int = 56 // kotlin.Int | 
val objectsStatesSetRequest : ObjectsStatesSetRequest =  // ObjectsStatesSetRequest | 
try {
    val result : ObjectsStatesSet = apiInstance.objectsStatesSet(objectId, objectsStatesSetRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ObjectsApi#objectsStatesSet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ObjectsApi#objectsStatesSet")
    e.printStackTrace()
}
```

### Parameters
| **objectId** | **kotlin.Int**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **objectsStatesSetRequest** | [**ObjectsStatesSetRequest**](ObjectsStatesSetRequest.md)|  | |

### Return type

[**ObjectsStatesSet**](ObjectsStatesSet.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="objectsTrash"></a>
# **objectsTrash**
> ObjectsTrash objectsTrash(q, limit, offset, ifNoneMatch)

The trash, newest first, by words in the name.

Optional: part of the feature set objects; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = ObjectsApi()
val q : kotlin.String = q_example // kotlin.String | 
val limit : kotlin.Int = 56 // kotlin.Int | 
val offset : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : ObjectsTrash = apiInstance.objectsTrash(q, limit, offset, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ObjectsApi#objectsTrash")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ObjectsApi#objectsTrash")
    e.printStackTrace()
}
```

### Parameters
| **q** | **kotlin.String**|  | [optional] |
| **limit** | **kotlin.Int**|  | [optional] [default to 25] |
| **offset** | **kotlin.Int**|  | [optional] [default to 0] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**ObjectsTrash**](ObjectsTrash.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="objectsTrashPurge"></a>
# **objectsTrashPurge**
> ObjectsPurged objectsTrashPurge(objectsTrashPurgeRequest)

Purges objects of the trash for good, as Remove on the trash page does; an id not in the trash is skipped, never touched.

Optional: part of the feature set objects; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = ObjectsApi()
val objectsTrashPurgeRequest : ObjectsTrashPurgeRequest =  // ObjectsTrashPurgeRequest | 
try {
    val result : ObjectsPurged = apiInstance.objectsTrashPurge(objectsTrashPurgeRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ObjectsApi#objectsTrashPurge")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ObjectsApi#objectsTrashPurge")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **objectsTrashPurgeRequest** | [**ObjectsTrashPurgeRequest**](ObjectsTrashPurgeRequest.md)|  | |

### Return type

[**ObjectsPurged**](ObjectsPurged.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="objectsTrashRestore"></a>
# **objectsTrashRestore**
> ObjectsRestored objectsTrashRestore(objectId, objectsTrashRestoreRequest)

Restores an object of the trash below its original parent, or below parentNodeId, as the page content/restore does.

Optional: part of the feature set objects; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = ObjectsApi()
val objectId : kotlin.Int = 56 // kotlin.Int | 
val objectsTrashRestoreRequest : ObjectsTrashRestoreRequest =  // ObjectsTrashRestoreRequest | 
try {
    val result : ObjectsRestored = apiInstance.objectsTrashRestore(objectId, objectsTrashRestoreRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ObjectsApi#objectsTrashRestore")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ObjectsApi#objectsTrashRestore")
    e.printStackTrace()
}
```

### Parameters
| **objectId** | **kotlin.Int**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **objectsTrashRestoreRequest** | [**ObjectsTrashRestoreRequest**](ObjectsTrashRestoreRequest.md)|  | [optional] |

### Return type

[**ObjectsRestored**](ObjectsRestored.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

