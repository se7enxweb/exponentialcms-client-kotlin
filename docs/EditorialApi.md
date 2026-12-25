# EditorialApi

All URIs are relative to *http://localhost*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**editorialApprovalApprove**](EditorialApi.md#editorialApprovalApprove) | **POST** /editorial/approvals/{itemId}/approve | Approves a waiting approval as one of its approvers; the approval workflow then publishes the version (workflow cronjob). |
| [**editorialApprovalComment**](EditorialApi.md#editorialApprovalComment) | **POST** /editorial/approvals/{itemId}/comments | Adds a comment to a collaboration item the requester takes part in, while it is open or waiting (as the approval page). |
| [**editorialApprovalReject**](EditorialApi.md#editorialApprovalReject) | **POST** /editorial/approvals/{itemId}/reject | Rejects a waiting approval as one of its approvers. |
| [**editorialCapabilities**](EditorialApi.md#editorialCapabilities) | **GET** /editorial/capabilities | What a client needs to know before it edits: settings, upload limit, languages. |
| [**editorialContentCreate**](EditorialApi.md#editorialContentCreate) | **POST** /editorial/content | Creates content below a location (GraphQL createContent), a draft unless publish is true. |
| [**editorialDiff**](EditorialApi.md#editorialDiff) | **GET** /editorial/objects/{objectId}/diff | The field-wise difference of two versions of an object. |
| [**editorialDraftsCreate**](EditorialApi.md#editorialDraftsCreate) | **POST** /editorial/objects/{objectId}/drafts | Creates a draft of an object, from the current or a given version, in a language. |
| [**editorialDraftsDiscard**](EditorialApi.md#editorialDraftsDiscard) | **POST** /editorial/objects/{objectId}/versions/{version}/discard | Discards a draft the requester may remove. |
| [**editorialDraftsForm**](EditorialApi.md#editorialDraftsForm) | **GET** /editorial/objects/{objectId}/versions/{version}/form | What the edit form of a draft of the requester shows (content/edit/edit.tpl): the object, its class, the language, the fields with their datatype and stored value, and the session&#39;s form token. The form posts to content/edit. |
| [**editorialDraftsPublish**](EditorialApi.md#editorialDraftsPublish) | **POST** /editorial/objects/{objectId}/versions/{version}/publish | Publishes a draft of the requester through content/publish (its workflows, an approval or a wait-until-date event, apply). |
| [**editorialDraftsUpdate**](EditorialApi.md#editorialDraftsUpdate) | **PATCH** /editorial/objects/{objectId}/versions/{version} | Writes field values into a draft of the requester, the same version (no new one); the fields not given keep their value (GraphQL updateDraft). |
| [**editorialEditing**](EditorialApi.md#editorialEditing) | **GET** /editorial/objects/{objectId}/editing | Who is editing an object: its drafts changed in the last hour, by version, language and author id. |
| [**editorialInbox**](EditorialApi.md#editorialInbox) | **GET** /editorial/inbox | The collaboration inbox of the requester: approvals and other items, newest first. |
| [**editorialLocationAdd**](EditorialApi.md#editorialLocationAdd) | **POST** /editorial/objects/{objectId}/locations | Places content at one more location (GraphQL addLocation). |
| [**editorialLocationHide**](EditorialApi.md#editorialLocationHide) | **POST** /editorial/locations/{nodeId}/hide | Hides a location and what is below it (GraphQL hideContent). |
| [**editorialLocationMove**](EditorialApi.md#editorialLocationMove) | **POST** /editorial/locations/{nodeId}/move | Moves a location below another (GraphQL moveContent). |
| [**editorialLocationRemove**](EditorialApi.md#editorialLocationRemove) | **DELETE** /editorial/locations/{nodeId} | Removes a location, to the trash by default (GraphQL deleteContent). |
| [**editorialLocationReveal**](EditorialApi.md#editorialLocationReveal) | **POST** /editorial/locations/{nodeId}/reveal | Reveals a hidden location (GraphQL revealContent). |
| [**editorialLockAcquire**](EditorialApi.md#editorialLockAcquire) | **POST** /editorial/objects/{objectId}/lock | Takes the edit lock of an object in a language, or extends one&#39;s own; 409 locked while another user holds it. |
| [**editorialLockForceRelease**](EditorialApi.md#editorialLockForceRelease) | **POST** /editorial/objects/{objectId}/lock/force-release | Breaks the edit lock of another user (content/unlock); the break is audited and its holder told at the next store. |
| [**editorialLockGet**](EditorialApi.md#editorialLockGet) | **GET** /editorial/objects/{objectId}/lock | Who holds an object in a language for editing, since when and until when. |
| [**editorialLockRelease**](EditorialApi.md#editorialLockRelease) | **POST** /editorial/objects/{objectId}/lock/release | Gives back one&#39;s own edit lock of an object in a language. |
| [**editorialMyDrafts**](EditorialApi.md#editorialMyDrafts) | **GET** /editorial/my-drafts | The drafts of the requester, newest first (content/draft). |
| [**editorialPreviewToken**](EditorialApi.md#editorialPreviewToken) | **POST** /editorial/objects/{objectId}/versions/{version}/preview-token | A short-lived token to read a version with preview(token:) (GraphQL createPreviewToken). |
| [**editorialSchedule**](EditorialApi.md#editorialSchedule) | **GET** /editorial/objects/{objectId}/schedule | When an object is to be published and taken down, and whether its class can be scheduled. |
| [**editorialScheduleSet**](EditorialApi.md#editorialScheduleSet) | **POST** /editorial/objects/{objectId}/versions/{version}/schedule | Writes the publish and take-down dates into a draft of the requester, and publishes it to wait for the date when asked. |
| [**editorialTranslationAdd**](EditorialApi.md#editorialTranslationAdd) | **POST** /editorial/objects/{objectId}/translations/{language} | Adds a translation copied from the main language, with these fields (GraphQL translateContent). |
| [**editorialTranslationRemove**](EditorialApi.md#editorialTranslationRemove) | **DELETE** /editorial/objects/{objectId}/translations/{language} | Removes a translation (content/removetranslation); never the main or the last language. |
| [**editorialVersion**](EditorialApi.md#editorialVersion) | **GET** /editorial/objects/{objectId}/versions/{version} | One version of an object. |
| [**editorialVersions**](EditorialApi.md#editorialVersions) | **GET** /editorial/objects/{objectId}/versions | The versions of an object the requester may read, newest first. |


<a id="editorialApprovalApprove"></a>
# **editorialApprovalApprove**
> EditorialInboxItem editorialApprovalApprove(itemId, editorialApprovalApproveRequest)

Approves a waiting approval as one of its approvers; the approval workflow then publishes the version (workflow cronjob).

Optional: part of the feature set editorial; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = EditorialApi()
val itemId : kotlin.Int = 56 // kotlin.Int | 
val editorialApprovalApproveRequest : EditorialApprovalApproveRequest =  // EditorialApprovalApproveRequest | 
try {
    val result : EditorialInboxItem = apiInstance.editorialApprovalApprove(itemId, editorialApprovalApproveRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EditorialApi#editorialApprovalApprove")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EditorialApi#editorialApprovalApprove")
    e.printStackTrace()
}
```

### Parameters
| **itemId** | **kotlin.Int**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **editorialApprovalApproveRequest** | [**EditorialApprovalApproveRequest**](EditorialApprovalApproveRequest.md)|  | [optional] |

### Return type

[**EditorialInboxItem**](EditorialInboxItem.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="editorialApprovalComment"></a>
# **editorialApprovalComment**
> EditorialInboxItem editorialApprovalComment(itemId, editorialApprovalCommentRequest)

Adds a comment to a collaboration item the requester takes part in, while it is open or waiting (as the approval page).

Optional: part of the feature set editorial; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = EditorialApi()
val itemId : kotlin.Int = 56 // kotlin.Int | 
val editorialApprovalCommentRequest : EditorialApprovalCommentRequest =  // EditorialApprovalCommentRequest | 
try {
    val result : EditorialInboxItem = apiInstance.editorialApprovalComment(itemId, editorialApprovalCommentRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EditorialApi#editorialApprovalComment")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EditorialApi#editorialApprovalComment")
    e.printStackTrace()
}
```

### Parameters
| **itemId** | **kotlin.Int**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **editorialApprovalCommentRequest** | [**EditorialApprovalCommentRequest**](EditorialApprovalCommentRequest.md)|  | |

### Return type

[**EditorialInboxItem**](EditorialInboxItem.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="editorialApprovalReject"></a>
# **editorialApprovalReject**
> EditorialInboxItem editorialApprovalReject(itemId, editorialApprovalRejectRequest)

Rejects a waiting approval as one of its approvers.

Optional: part of the feature set editorial; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = EditorialApi()
val itemId : kotlin.Int = 56 // kotlin.Int | 
val editorialApprovalRejectRequest : EditorialApprovalRejectRequest =  // EditorialApprovalRejectRequest | 
try {
    val result : EditorialInboxItem = apiInstance.editorialApprovalReject(itemId, editorialApprovalRejectRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EditorialApi#editorialApprovalReject")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EditorialApi#editorialApprovalReject")
    e.printStackTrace()
}
```

### Parameters
| **itemId** | **kotlin.Int**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **editorialApprovalRejectRequest** | [**EditorialApprovalRejectRequest**](EditorialApprovalRejectRequest.md)|  | [optional] |

### Return type

[**EditorialInboxItem**](EditorialInboxItem.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="editorialCapabilities"></a>
# **editorialCapabilities**
> EditorialCapabilities editorialCapabilities(ifNoneMatch)

What a client needs to know before it edits: settings, upload limit, languages.

Optional: part of the feature set editorial; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = EditorialApi()
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : EditorialCapabilities = apiInstance.editorialCapabilities(ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EditorialApi#editorialCapabilities")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EditorialApi#editorialCapabilities")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**EditorialCapabilities**](EditorialCapabilities.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="editorialContentCreate"></a>
# **editorialContentCreate**
> EditorialContentResult editorialContentCreate(editorialContentCreateRequest)

Creates content below a location (GraphQL createContent), a draft unless publish is true.

Optional: part of the feature set editorial; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = EditorialApi()
val editorialContentCreateRequest : EditorialContentCreateRequest =  // EditorialContentCreateRequest | 
try {
    val result : EditorialContentResult = apiInstance.editorialContentCreate(editorialContentCreateRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EditorialApi#editorialContentCreate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EditorialApi#editorialContentCreate")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **editorialContentCreateRequest** | [**EditorialContentCreateRequest**](EditorialContentCreateRequest.md)|  | |

### Return type

[**EditorialContentResult**](EditorialContentResult.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="editorialDiff"></a>
# **editorialDiff**
> EditorialDiff editorialDiff(objectId, from, to, language, ifNoneMatch)

The field-wise difference of two versions of an object.

Optional: part of the feature set editorial; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = EditorialApi()
val objectId : kotlin.Int = 56 // kotlin.Int | 
val from : kotlin.Int = 56 // kotlin.Int | 
val to : kotlin.Int = 56 // kotlin.Int | Default: the current version.
val language : kotlin.String = language_example // kotlin.String | Default: the object's main language.
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : EditorialDiff = apiInstance.editorialDiff(objectId, from, to, language, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EditorialApi#editorialDiff")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EditorialApi#editorialDiff")
    e.printStackTrace()
}
```

### Parameters
| **objectId** | **kotlin.Int**|  | |
| **from** | **kotlin.Int**|  | |
| **to** | **kotlin.Int**| Default: the current version. | [optional] |
| **language** | **kotlin.String**| Default: the object&#39;s main language. | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**EditorialDiff**](EditorialDiff.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="editorialDraftsCreate"></a>
# **editorialDraftsCreate**
> EditorialVersion editorialDraftsCreate(objectId, ifMatch, editorialDraftsCreateRequest)

Creates a draft of an object, from the current or a given version, in a language.

Optional: part of the feature set editorial; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = EditorialApi()
val objectId : kotlin.Int = 56 // kotlin.Int | 
val ifMatch : kotlin.String = ifMatch_example // kotlin.String | The ETag of what the change is about, as the client read it: 412 conflict when it changed since. Without it the change is not checked.
val editorialDraftsCreateRequest : EditorialDraftsCreateRequest =  // EditorialDraftsCreateRequest | 
try {
    val result : EditorialVersion = apiInstance.editorialDraftsCreate(objectId, ifMatch, editorialDraftsCreateRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EditorialApi#editorialDraftsCreate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EditorialApi#editorialDraftsCreate")
    e.printStackTrace()
}
```

### Parameters
| **objectId** | **kotlin.Int**|  | |
| **ifMatch** | **kotlin.String**| The ETag of what the change is about, as the client read it: 412 conflict when it changed since. Without it the change is not checked. | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **editorialDraftsCreateRequest** | [**EditorialDraftsCreateRequest**](EditorialDraftsCreateRequest.md)|  | [optional] |

### Return type

[**EditorialVersion**](EditorialVersion.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="editorialDraftsDiscard"></a>
# **editorialDraftsDiscard**
> EditorialVersion editorialDraftsDiscard(objectId, version)

Discards a draft the requester may remove.

Optional: part of the feature set editorial; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = EditorialApi()
val objectId : kotlin.Int = 56 // kotlin.Int | 
val version : kotlin.Int = 56 // kotlin.Int | 
try {
    val result : EditorialVersion = apiInstance.editorialDraftsDiscard(objectId, version)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EditorialApi#editorialDraftsDiscard")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EditorialApi#editorialDraftsDiscard")
    e.printStackTrace()
}
```

### Parameters
| **objectId** | **kotlin.Int**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **version** | **kotlin.Int**|  | |

### Return type

[**EditorialVersion**](EditorialVersion.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="editorialDraftsForm"></a>
# **editorialDraftsForm**
> EditorialForm editorialDraftsForm(objectId, version, language, ifNoneMatch)

What the edit form of a draft of the requester shows (content/edit/edit.tpl): the object, its class, the language, the fields with their datatype and stored value, and the session&#39;s form token. The form posts to content/edit.

Optional: part of the feature set editorial; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = EditorialApi()
val objectId : kotlin.Int = 56 // kotlin.Int | 
val version : kotlin.Int = 56 // kotlin.Int | 
val language : kotlin.String = language_example // kotlin.String | Default: the draft's initial language.
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : EditorialForm = apiInstance.editorialDraftsForm(objectId, version, language, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EditorialApi#editorialDraftsForm")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EditorialApi#editorialDraftsForm")
    e.printStackTrace()
}
```

### Parameters
| **objectId** | **kotlin.Int**|  | |
| **version** | **kotlin.Int**|  | |
| **language** | **kotlin.String**| Default: the draft&#39;s initial language. | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**EditorialForm**](EditorialForm.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="editorialDraftsPublish"></a>
# **editorialDraftsPublish**
> EditorialScheduleResult editorialDraftsPublish(objectId, version, ifMatch, editorialDraftsPublishRequest)

Publishes a draft of the requester through content/publish (its workflows, an approval or a wait-until-date event, apply).

Optimistic concurrency: with expectedVersion, 409 conflict when another version than that one is published now; with If-Match (the ETag of the draft), 412 conflict when the draft changed since it was read. Nothing is published then. Optional: part of the feature set editorial; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = EditorialApi()
val objectId : kotlin.Int = 56 // kotlin.Int | 
val version : kotlin.Int = 56 // kotlin.Int | 
val ifMatch : kotlin.String = ifMatch_example // kotlin.String | The ETag of what the change is about, as the client read it: 412 conflict when it changed since. Without it the change is not checked.
val editorialDraftsPublishRequest : EditorialDraftsPublishRequest =  // EditorialDraftsPublishRequest | 
try {
    val result : EditorialScheduleResult = apiInstance.editorialDraftsPublish(objectId, version, ifMatch, editorialDraftsPublishRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EditorialApi#editorialDraftsPublish")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EditorialApi#editorialDraftsPublish")
    e.printStackTrace()
}
```

### Parameters
| **objectId** | **kotlin.Int**|  | |
| **version** | **kotlin.Int**|  | |
| **ifMatch** | **kotlin.String**| The ETag of what the change is about, as the client read it: 412 conflict when it changed since. Without it the change is not checked. | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **editorialDraftsPublishRequest** | [**EditorialDraftsPublishRequest**](EditorialDraftsPublishRequest.md)|  | [optional] |

### Return type

[**EditorialScheduleResult**](EditorialScheduleResult.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="editorialDraftsUpdate"></a>
# **editorialDraftsUpdate**
> EditorialVersion editorialDraftsUpdate(objectId, version, editorialDraftsUpdateRequest, ifMatch)

Writes field values into a draft of the requester, the same version (no new one); the fields not given keep their value (GraphQL updateDraft).

The fields take the encoding of editorial.content.create (EditorialField). The rules are content/edit: the author of the draft who may edit the object in the language. With If-Match (the ETag of editorial.version, editorial.drafts.create or an earlier update): 412 conflict when the draft changed since; nothing is written. The answer carries the new ETag. Optional: part of the feature set editorial; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = EditorialApi()
val objectId : kotlin.Int = 56 // kotlin.Int | 
val version : kotlin.Int = 56 // kotlin.Int | 
val editorialDraftsUpdateRequest : EditorialDraftsUpdateRequest =  // EditorialDraftsUpdateRequest | 
val ifMatch : kotlin.String = ifMatch_example // kotlin.String | The ETag of what the change is about, as the client read it: 412 conflict when it changed since. Without it the change is not checked.
try {
    val result : EditorialVersion = apiInstance.editorialDraftsUpdate(objectId, version, editorialDraftsUpdateRequest, ifMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EditorialApi#editorialDraftsUpdate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EditorialApi#editorialDraftsUpdate")
    e.printStackTrace()
}
```

### Parameters
| **objectId** | **kotlin.Int**|  | |
| **version** | **kotlin.Int**|  | |
| **editorialDraftsUpdateRequest** | [**EditorialDraftsUpdateRequest**](EditorialDraftsUpdateRequest.md)|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifMatch** | **kotlin.String**| The ETag of what the change is about, as the client read it: 412 conflict when it changed since. Without it the change is not checked. | [optional] |

### Return type

[**EditorialVersion**](EditorialVersion.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="editorialEditing"></a>
# **editorialEditing**
> EditorialEditing editorialEditing(objectId, ifNoneMatch)

Who is editing an object: its drafts changed in the last hour, by version, language and author id.

Optional: part of the feature set editorial; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = EditorialApi()
val objectId : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : EditorialEditing = apiInstance.editorialEditing(objectId, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EditorialApi#editorialEditing")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EditorialApi#editorialEditing")
    e.printStackTrace()
}
```

### Parameters
| **objectId** | **kotlin.Int**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**EditorialEditing**](EditorialEditing.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="editorialInbox"></a>
# **editorialInbox**
> EditorialInbox editorialInbox(status, role, type, limit, offset, ifNoneMatch)

The collaboration inbox of the requester: approvals and other items, newest first.

Optional: part of the feature set editorial; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = EditorialApi()
val status : kotlin.String = status_example // kotlin.String | 
val role : kotlin.String = role_example // kotlin.String | 
val type : kotlin.String = type_example // kotlin.String | A collaboration type (ezapprove ...).
val limit : kotlin.Int = 56 // kotlin.Int | 
val offset : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : EditorialInbox = apiInstance.editorialInbox(status, role, type, limit, offset, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EditorialApi#editorialInbox")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EditorialApi#editorialInbox")
    e.printStackTrace()
}
```

### Parameters
| **status** | **kotlin.String**|  | [optional] [default to Status.ALL] [enum: all, waiting, approved, denied, open, closed] |
| **role** | **kotlin.String**|  | [optional] [default to Role.ALL] [enum: all, approver, author] |
| **type** | **kotlin.String**| A collaboration type (ezapprove ...). | [optional] |
| **limit** | **kotlin.Int**|  | [optional] [default to 20] |
| **offset** | **kotlin.Int**|  | [optional] [default to 0] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**EditorialInbox**](EditorialInbox.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="editorialLocationAdd"></a>
# **editorialLocationAdd**
> EditorialContentResult editorialLocationAdd(objectId, editorialLocationAddRequest)

Places content at one more location (GraphQL addLocation).

Optional: part of the feature set editorial; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = EditorialApi()
val objectId : kotlin.Int = 56 // kotlin.Int | 
val editorialLocationAddRequest : EditorialLocationAddRequest =  // EditorialLocationAddRequest | 
try {
    val result : EditorialContentResult = apiInstance.editorialLocationAdd(objectId, editorialLocationAddRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EditorialApi#editorialLocationAdd")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EditorialApi#editorialLocationAdd")
    e.printStackTrace()
}
```

### Parameters
| **objectId** | **kotlin.Int**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **editorialLocationAddRequest** | [**EditorialLocationAddRequest**](EditorialLocationAddRequest.md)|  | |

### Return type

[**EditorialContentResult**](EditorialContentResult.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="editorialLocationHide"></a>
# **editorialLocationHide**
> EditorialContentResult editorialLocationHide(nodeId)

Hides a location and what is below it (GraphQL hideContent).

Optional: part of the feature set editorial; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = EditorialApi()
val nodeId : kotlin.Int = 56 // kotlin.Int | 
try {
    val result : EditorialContentResult = apiInstance.editorialLocationHide(nodeId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EditorialApi#editorialLocationHide")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EditorialApi#editorialLocationHide")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **nodeId** | **kotlin.Int**|  | |

### Return type

[**EditorialContentResult**](EditorialContentResult.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="editorialLocationMove"></a>
# **editorialLocationMove**
> EditorialContentResult editorialLocationMove(nodeId, editorialLocationMoveRequest)

Moves a location below another (GraphQL moveContent).

Optional: part of the feature set editorial; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = EditorialApi()
val nodeId : kotlin.Int = 56 // kotlin.Int | 
val editorialLocationMoveRequest : EditorialLocationMoveRequest =  // EditorialLocationMoveRequest | 
try {
    val result : EditorialContentResult = apiInstance.editorialLocationMove(nodeId, editorialLocationMoveRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EditorialApi#editorialLocationMove")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EditorialApi#editorialLocationMove")
    e.printStackTrace()
}
```

### Parameters
| **nodeId** | **kotlin.Int**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **editorialLocationMoveRequest** | [**EditorialLocationMoveRequest**](EditorialLocationMoveRequest.md)|  | |

### Return type

[**EditorialContentResult**](EditorialContentResult.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="editorialLocationRemove"></a>
# **editorialLocationRemove**
> EditorialContentResult editorialLocationRemove(nodeId, editorialLocationRemoveRequest)

Removes a location, to the trash by default (GraphQL deleteContent).

Optional: part of the feature set editorial; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = EditorialApi()
val nodeId : kotlin.Int = 56 // kotlin.Int | 
val editorialLocationRemoveRequest : EditorialLocationRemoveRequest =  // EditorialLocationRemoveRequest | 
try {
    val result : EditorialContentResult = apiInstance.editorialLocationRemove(nodeId, editorialLocationRemoveRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EditorialApi#editorialLocationRemove")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EditorialApi#editorialLocationRemove")
    e.printStackTrace()
}
```

### Parameters
| **nodeId** | **kotlin.Int**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **editorialLocationRemoveRequest** | [**EditorialLocationRemoveRequest**](EditorialLocationRemoveRequest.md)|  | [optional] |

### Return type

[**EditorialContentResult**](EditorialContentResult.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="editorialLocationReveal"></a>
# **editorialLocationReveal**
> EditorialContentResult editorialLocationReveal(nodeId)

Reveals a hidden location (GraphQL revealContent).

Optional: part of the feature set editorial; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = EditorialApi()
val nodeId : kotlin.Int = 56 // kotlin.Int | 
try {
    val result : EditorialContentResult = apiInstance.editorialLocationReveal(nodeId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EditorialApi#editorialLocationReveal")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EditorialApi#editorialLocationReveal")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **nodeId** | **kotlin.Int**|  | |

### Return type

[**EditorialContentResult**](EditorialContentResult.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="editorialLockAcquire"></a>
# **editorialLockAcquire**
> EditorialLock editorialLockAcquire(objectId, editorialLockAcquireRequest)

Takes the edit lock of an object in a language, or extends one&#39;s own; 409 locked while another user holds it.

Optional: part of the feature set editorial; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = EditorialApi()
val objectId : kotlin.Int = 56 // kotlin.Int | 
val editorialLockAcquireRequest : EditorialLockAcquireRequest =  // EditorialLockAcquireRequest | 
try {
    val result : EditorialLock = apiInstance.editorialLockAcquire(objectId, editorialLockAcquireRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EditorialApi#editorialLockAcquire")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EditorialApi#editorialLockAcquire")
    e.printStackTrace()
}
```

### Parameters
| **objectId** | **kotlin.Int**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **editorialLockAcquireRequest** | [**EditorialLockAcquireRequest**](EditorialLockAcquireRequest.md)|  | [optional] |

### Return type

[**EditorialLock**](EditorialLock.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="editorialLockForceRelease"></a>
# **editorialLockForceRelease**
> EditorialLock editorialLockForceRelease(objectId, editorialLockForceReleaseRequest)

Breaks the edit lock of another user (content/unlock); the break is audited and its holder told at the next store.

Optional: part of the feature set editorial; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = EditorialApi()
val objectId : kotlin.Int = 56 // kotlin.Int | 
val editorialLockForceReleaseRequest : EditorialLockForceReleaseRequest =  // EditorialLockForceReleaseRequest | 
try {
    val result : EditorialLock = apiInstance.editorialLockForceRelease(objectId, editorialLockForceReleaseRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EditorialApi#editorialLockForceRelease")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EditorialApi#editorialLockForceRelease")
    e.printStackTrace()
}
```

### Parameters
| **objectId** | **kotlin.Int**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **editorialLockForceReleaseRequest** | [**EditorialLockForceReleaseRequest**](EditorialLockForceReleaseRequest.md)|  | [optional] |

### Return type

[**EditorialLock**](EditorialLock.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="editorialLockGet"></a>
# **editorialLockGet**
> EditorialLock editorialLockGet(objectId, language, ifNoneMatch)

Who holds an object in a language for editing, since when and until when.

Optional: part of the feature set editorial; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = EditorialApi()
val objectId : kotlin.Int = 56 // kotlin.Int | 
val language : kotlin.String = language_example // kotlin.String | Default: the object's main language.
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : EditorialLock = apiInstance.editorialLockGet(objectId, language, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EditorialApi#editorialLockGet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EditorialApi#editorialLockGet")
    e.printStackTrace()
}
```

### Parameters
| **objectId** | **kotlin.Int**|  | |
| **language** | **kotlin.String**| Default: the object&#39;s main language. | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**EditorialLock**](EditorialLock.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="editorialLockRelease"></a>
# **editorialLockRelease**
> EditorialLock editorialLockRelease(objectId, editorialLockForceReleaseRequest)

Gives back one&#39;s own edit lock of an object in a language.

Optional: part of the feature set editorial; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = EditorialApi()
val objectId : kotlin.Int = 56 // kotlin.Int | 
val editorialLockForceReleaseRequest : EditorialLockForceReleaseRequest =  // EditorialLockForceReleaseRequest | 
try {
    val result : EditorialLock = apiInstance.editorialLockRelease(objectId, editorialLockForceReleaseRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EditorialApi#editorialLockRelease")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EditorialApi#editorialLockRelease")
    e.printStackTrace()
}
```

### Parameters
| **objectId** | **kotlin.Int**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **editorialLockForceReleaseRequest** | [**EditorialLockForceReleaseRequest**](EditorialLockForceReleaseRequest.md)|  | [optional] |

### Return type

[**EditorialLock**](EditorialLock.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="editorialMyDrafts"></a>
# **editorialMyDrafts**
> EditorialMyDraftPage editorialMyDrafts(limit, offset, ifNoneMatch)

The drafts of the requester, newest first (content/draft).

Optional: part of the feature set editorial; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = EditorialApi()
val limit : kotlin.Int = 56 // kotlin.Int | 
val offset : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : EditorialMyDraftPage = apiInstance.editorialMyDrafts(limit, offset, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EditorialApi#editorialMyDrafts")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EditorialApi#editorialMyDrafts")
    e.printStackTrace()
}
```

### Parameters
| **limit** | **kotlin.Int**|  | [optional] [default to 20] |
| **offset** | **kotlin.Int**|  | [optional] [default to 0] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**EditorialMyDraftPage**](EditorialMyDraftPage.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="editorialPreviewToken"></a>
# **editorialPreviewToken**
> EditorialPreviewToken editorialPreviewToken(objectId, version, editorialPreviewTokenRequest)

A short-lived token to read a version with preview(token:) (GraphQL createPreviewToken).

Optional: part of the feature set editorial; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = EditorialApi()
val objectId : kotlin.Int = 56 // kotlin.Int | 
val version : kotlin.Int = 56 // kotlin.Int | 
val editorialPreviewTokenRequest : EditorialPreviewTokenRequest =  // EditorialPreviewTokenRequest | 
try {
    val result : EditorialPreviewToken = apiInstance.editorialPreviewToken(objectId, version, editorialPreviewTokenRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EditorialApi#editorialPreviewToken")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EditorialApi#editorialPreviewToken")
    e.printStackTrace()
}
```

### Parameters
| **objectId** | **kotlin.Int**|  | |
| **version** | **kotlin.Int**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **editorialPreviewTokenRequest** | [**EditorialPreviewTokenRequest**](EditorialPreviewTokenRequest.md)|  | [optional] |

### Return type

[**EditorialPreviewToken**](EditorialPreviewToken.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="editorialSchedule"></a>
# **editorialSchedule**
> EditorialSchedule editorialSchedule(objectId, ifNoneMatch)

When an object is to be published and taken down, and whether its class can be scheduled.

Optional: part of the feature set editorial; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = EditorialApi()
val objectId : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : EditorialSchedule = apiInstance.editorialSchedule(objectId, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EditorialApi#editorialSchedule")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EditorialApi#editorialSchedule")
    e.printStackTrace()
}
```

### Parameters
| **objectId** | **kotlin.Int**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**EditorialSchedule**](EditorialSchedule.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="editorialScheduleSet"></a>
# **editorialScheduleSet**
> EditorialScheduleResult editorialScheduleSet(objectId, version, editorialScheduleSetRequest)

Writes the publish and take-down dates into a draft of the requester, and publishes it to wait for the date when asked.

Optional: part of the feature set editorial; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = EditorialApi()
val objectId : kotlin.Int = 56 // kotlin.Int | 
val version : kotlin.Int = 56 // kotlin.Int | 
val editorialScheduleSetRequest : EditorialScheduleSetRequest =  // EditorialScheduleSetRequest | 
try {
    val result : EditorialScheduleResult = apiInstance.editorialScheduleSet(objectId, version, editorialScheduleSetRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EditorialApi#editorialScheduleSet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EditorialApi#editorialScheduleSet")
    e.printStackTrace()
}
```

### Parameters
| **objectId** | **kotlin.Int**|  | |
| **version** | **kotlin.Int**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **editorialScheduleSetRequest** | [**EditorialScheduleSetRequest**](EditorialScheduleSetRequest.md)|  | [optional] |

### Return type

[**EditorialScheduleResult**](EditorialScheduleResult.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="editorialTranslationAdd"></a>
# **editorialTranslationAdd**
> EditorialContentResult editorialTranslationAdd(objectId, language, editorialTranslationAddRequest)

Adds a translation copied from the main language, with these fields (GraphQL translateContent).

Optional: part of the feature set editorial; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = EditorialApi()
val objectId : kotlin.Int = 56 // kotlin.Int | 
val language : kotlin.String = language_example // kotlin.String | 
val editorialTranslationAddRequest : EditorialTranslationAddRequest =  // EditorialTranslationAddRequest | 
try {
    val result : EditorialContentResult = apiInstance.editorialTranslationAdd(objectId, language, editorialTranslationAddRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EditorialApi#editorialTranslationAdd")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EditorialApi#editorialTranslationAdd")
    e.printStackTrace()
}
```

### Parameters
| **objectId** | **kotlin.Int**|  | |
| **language** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **editorialTranslationAddRequest** | [**EditorialTranslationAddRequest**](EditorialTranslationAddRequest.md)|  | [optional] |

### Return type

[**EditorialContentResult**](EditorialContentResult.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="editorialTranslationRemove"></a>
# **editorialTranslationRemove**
> EditorialContentResult editorialTranslationRemove(objectId, language)

Removes a translation (content/removetranslation); never the main or the last language.

Optional: part of the feature set editorial; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = EditorialApi()
val objectId : kotlin.Int = 56 // kotlin.Int | 
val language : kotlin.String = language_example // kotlin.String | 
try {
    val result : EditorialContentResult = apiInstance.editorialTranslationRemove(objectId, language)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EditorialApi#editorialTranslationRemove")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EditorialApi#editorialTranslationRemove")
    e.printStackTrace()
}
```

### Parameters
| **objectId** | **kotlin.Int**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **language** | **kotlin.String**|  | |

### Return type

[**EditorialContentResult**](EditorialContentResult.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="editorialVersion"></a>
# **editorialVersion**
> EditorialVersion editorialVersion(objectId, version, ifNoneMatch)

One version of an object.

Optional: part of the feature set editorial; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = EditorialApi()
val objectId : kotlin.Int = 56 // kotlin.Int | 
val version : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : EditorialVersion = apiInstance.editorialVersion(objectId, version, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EditorialApi#editorialVersion")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EditorialApi#editorialVersion")
    e.printStackTrace()
}
```

### Parameters
| **objectId** | **kotlin.Int**|  | |
| **version** | **kotlin.Int**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**EditorialVersion**](EditorialVersion.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="editorialVersions"></a>
# **editorialVersions**
> EditorialVersionPage editorialVersions(objectId, status, limit, offset, ifNoneMatch)

The versions of an object the requester may read, newest first.

Optional: part of the feature set editorial; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = EditorialApi()
val objectId : kotlin.Int = 56 // kotlin.Int | 
val status : kotlin.String = status_example // kotlin.String | 
val limit : kotlin.Int = 56 // kotlin.Int | 
val offset : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : EditorialVersionPage = apiInstance.editorialVersions(objectId, status, limit, offset, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EditorialApi#editorialVersions")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EditorialApi#editorialVersions")
    e.printStackTrace()
}
```

### Parameters
| **objectId** | **kotlin.Int**|  | |
| **status** | **kotlin.String**|  | [optional] [default to Status.ALL] [enum: all, draft, published, pending, archived, rejected, internal_draft] |
| **limit** | **kotlin.Int**|  | [optional] [default to 20] |
| **offset** | **kotlin.Int**|  | [optional] [default to 0] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**EditorialVersionPage**](EditorialVersionPage.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

