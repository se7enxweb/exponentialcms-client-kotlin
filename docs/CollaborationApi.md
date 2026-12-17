# CollaborationApi

All URIs are relative to *http://localhost*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**collaborationGroups**](CollaborationApi.md#collaborationGroups) | **GET** /collaboration/groups | The requester&#39;s collaboration groups, with their item and unread counts. |
| [**collaborationGroupsCreate**](CollaborationApi.md#collaborationGroupsCreate) | **POST** /collaboration/groups | Creates a group of the requester, as the collaboration page does. |
| [**collaborationGroupsDelete**](CollaborationApi.md#collaborationGroupsDelete) | **DELETE** /collaboration/groups/{id} | Deletes a group of the requester and its subgroups; their items go to the main group, never away. |
| [**collaborationGroupsRename**](CollaborationApi.md#collaborationGroupsRename) | **PATCH** /collaboration/groups/{id} | Renames a group of the requester; never the main group. |
| [**collaborationItem**](CollaborationApi.md#collaborationItem) | **GET** /collaboration/items/{id} | One item with its participants and messages (by user id and name only). Reading it does not mark it read. |
| [**collaborationItems**](CollaborationApi.md#collaborationItems) | **GET** /collaboration/items | The requester&#39;s collaboration items by group, state, role, type and read state, newest first. |
| [**collaborationItemsMarkRead**](CollaborationApi.md#collaborationItemsMarkRead) | **POST** /collaboration/items/{id}/read | Marks an item and its messages read for the requester, as opening it on the collaboration page does. |
| [**collaborationItemsMove**](CollaborationApi.md#collaborationItemsMove) | **POST** /collaboration/items/{id}/group | Files an item the requester takes part in into one of the requester&#39;s groups. |
| [**collaborationMessagesAdd**](CollaborationApi.md#collaborationMessagesAdd) | **POST** /collaboration/items/{id}/messages | Adds a message to an item, as the comment of the approval page does: only while the item is open or waiting. |


<a id="collaborationGroups"></a>
# **collaborationGroups**
> CollaborationGroups collaborationGroups(ifNoneMatch)

The requester&#39;s collaboration groups, with their item and unread counts.

Optional: part of the feature set collaboration; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = CollaborationApi()
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : CollaborationGroups = apiInstance.collaborationGroups(ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling CollaborationApi#collaborationGroups")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling CollaborationApi#collaborationGroups")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**CollaborationGroups**](CollaborationGroups.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="collaborationGroupsCreate"></a>
# **collaborationGroupsCreate**
> CollaborationGroup collaborationGroupsCreate(collaborationGroupsCreateRequest)

Creates a group of the requester, as the collaboration page does.

Optional: part of the feature set collaboration; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = CollaborationApi()
val collaborationGroupsCreateRequest : CollaborationGroupsCreateRequest =  // CollaborationGroupsCreateRequest | 
try {
    val result : CollaborationGroup = apiInstance.collaborationGroupsCreate(collaborationGroupsCreateRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling CollaborationApi#collaborationGroupsCreate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling CollaborationApi#collaborationGroupsCreate")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **collaborationGroupsCreateRequest** | [**CollaborationGroupsCreateRequest**](CollaborationGroupsCreateRequest.md)|  | |

### Return type

[**CollaborationGroup**](CollaborationGroup.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="collaborationGroupsDelete"></a>
# **collaborationGroupsDelete**
> CollaborationGroupDeleted collaborationGroupsDelete(id)

Deletes a group of the requester and its subgroups; their items go to the main group, never away.

Optional: part of the feature set collaboration; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = CollaborationApi()
val id : kotlin.Int = 56 // kotlin.Int | 
try {
    val result : CollaborationGroupDeleted = apiInstance.collaborationGroupsDelete(id)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling CollaborationApi#collaborationGroupsDelete")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling CollaborationApi#collaborationGroupsDelete")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**|  | |

### Return type

[**CollaborationGroupDeleted**](CollaborationGroupDeleted.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="collaborationGroupsRename"></a>
# **collaborationGroupsRename**
> CollaborationGroup collaborationGroupsRename(id, collaborationGroupsRenameRequest)

Renames a group of the requester; never the main group.

Optional: part of the feature set collaboration; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = CollaborationApi()
val id : kotlin.Int = 56 // kotlin.Int | 
val collaborationGroupsRenameRequest : CollaborationGroupsRenameRequest =  // CollaborationGroupsRenameRequest | 
try {
    val result : CollaborationGroup = apiInstance.collaborationGroupsRename(id, collaborationGroupsRenameRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling CollaborationApi#collaborationGroupsRename")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling CollaborationApi#collaborationGroupsRename")
    e.printStackTrace()
}
```

### Parameters
| **id** | **kotlin.Int**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **collaborationGroupsRenameRequest** | [**CollaborationGroupsRenameRequest**](CollaborationGroupsRenameRequest.md)|  | |

### Return type

[**CollaborationGroup**](CollaborationGroup.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="collaborationItem"></a>
# **collaborationItem**
> CollaborationItemDetail collaborationItem(id, messageLimit, messageOffset, ifNoneMatch)

One item with its participants and messages (by user id and name only). Reading it does not mark it read.

Optional: part of the feature set collaboration; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = CollaborationApi()
val id : kotlin.Int = 56 // kotlin.Int | 
val messageLimit : kotlin.Int = 56 // kotlin.Int | 
val messageOffset : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : CollaborationItemDetail = apiInstance.collaborationItem(id, messageLimit, messageOffset, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling CollaborationApi#collaborationItem")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling CollaborationApi#collaborationItem")
    e.printStackTrace()
}
```

### Parameters
| **id** | **kotlin.Int**|  | |
| **messageLimit** | **kotlin.Int**|  | [optional] [default to 50] |
| **messageOffset** | **kotlin.Int**|  | [optional] [default to 0] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**CollaborationItemDetail**](CollaborationItemDetail.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="collaborationItems"></a>
# **collaborationItems**
> CollaborationItems collaborationItems(groupId, status, role, type, read, limit, offset, ifNoneMatch)

The requester&#39;s collaboration items by group, state, role, type and read state, newest first.

Optional: part of the feature set collaboration; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = CollaborationApi()
val groupId : kotlin.Int = 56 // kotlin.Int | 0: every group.
val status : kotlin.String = status_example // kotlin.String | 
val role : kotlin.String = role_example // kotlin.String | 
val type : kotlin.String = type_example // kotlin.String | A collaboration type (ezapprove ...).
val read : kotlin.String = read_example // kotlin.String | 
val limit : kotlin.Int = 56 // kotlin.Int | 
val offset : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : CollaborationItems = apiInstance.collaborationItems(groupId, status, role, type, read, limit, offset, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling CollaborationApi#collaborationItems")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling CollaborationApi#collaborationItems")
    e.printStackTrace()
}
```

### Parameters
| **groupId** | **kotlin.Int**| 0: every group. | [optional] [default to 0] |
| **status** | **kotlin.String**|  | [optional] [default to Status.ALL] [enum: all, waiting, approved, denied, open, closed] |
| **role** | **kotlin.String**|  | [optional] [default to Role.ALL] [enum: all, approver, author] |
| **type** | **kotlin.String**| A collaboration type (ezapprove ...). | [optional] |
| **read** | **kotlin.String**|  | [optional] [default to Read.ALL] [enum: all, unread, read] |
| **limit** | **kotlin.Int**|  | [optional] [default to 20] |
| **offset** | **kotlin.Int**|  | [optional] [default to 0] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**CollaborationItems**](CollaborationItems.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="collaborationItemsMarkRead"></a>
# **collaborationItemsMarkRead**
> CollaborationItem collaborationItemsMarkRead(id)

Marks an item and its messages read for the requester, as opening it on the collaboration page does.

Optional: part of the feature set collaboration; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = CollaborationApi()
val id : kotlin.Int = 56 // kotlin.Int | 
try {
    val result : CollaborationItem = apiInstance.collaborationItemsMarkRead(id)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling CollaborationApi#collaborationItemsMarkRead")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling CollaborationApi#collaborationItemsMarkRead")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**|  | |

### Return type

[**CollaborationItem**](CollaborationItem.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="collaborationItemsMove"></a>
# **collaborationItemsMove**
> CollaborationItem collaborationItemsMove(id, collaborationItemsMoveRequest)

Files an item the requester takes part in into one of the requester&#39;s groups.

Optional: part of the feature set collaboration; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = CollaborationApi()
val id : kotlin.Int = 56 // kotlin.Int | 
val collaborationItemsMoveRequest : CollaborationItemsMoveRequest =  // CollaborationItemsMoveRequest | 
try {
    val result : CollaborationItem = apiInstance.collaborationItemsMove(id, collaborationItemsMoveRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling CollaborationApi#collaborationItemsMove")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling CollaborationApi#collaborationItemsMove")
    e.printStackTrace()
}
```

### Parameters
| **id** | **kotlin.Int**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **collaborationItemsMoveRequest** | [**CollaborationItemsMoveRequest**](CollaborationItemsMoveRequest.md)|  | |

### Return type

[**CollaborationItem**](CollaborationItem.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="collaborationMessagesAdd"></a>
# **collaborationMessagesAdd**
> CollaborationMessage collaborationMessagesAdd(id, collaborationMessagesAddRequest)

Adds a message to an item, as the comment of the approval page does: only while the item is open or waiting.

Optional: part of the feature set collaboration; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = CollaborationApi()
val id : kotlin.Int = 56 // kotlin.Int | 
val collaborationMessagesAddRequest : CollaborationMessagesAddRequest =  // CollaborationMessagesAddRequest | 
try {
    val result : CollaborationMessage = apiInstance.collaborationMessagesAdd(id, collaborationMessagesAddRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling CollaborationApi#collaborationMessagesAdd")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling CollaborationApi#collaborationMessagesAdd")
    e.printStackTrace()
}
```

### Parameters
| **id** | **kotlin.Int**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **collaborationMessagesAddRequest** | [**CollaborationMessagesAddRequest**](CollaborationMessagesAddRequest.md)|  | |

### Return type

[**CollaborationMessage**](CollaborationMessage.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

