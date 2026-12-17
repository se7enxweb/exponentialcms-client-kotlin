# AccountApi

All URIs are relative to *http://localhost*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**accountApiKeysCreate**](AccountApi.md#accountApiKeysCreate) | **POST** /account/api-keys | Make an API key for the user; its token is answered once. Not with an API key. |
| [**accountApiKeysList**](AccountApi.md#accountApiKeysList) | **GET** /account/api-keys | The user&#39;s own API keys, what a new one may have. |
| [**accountApiKeysRevoke**](AccountApi.md#accountApiKeysRevoke) | **DELETE** /account/api-keys/{id} | Revoke one of the user&#39;s own API keys (also the one this request uses). |
| [**accountAvatarDelete**](AccountApi.md#accountAvatarDelete) | **DELETE** /account/avatar | Remove the picture; published as a new version. |
| [**accountAvatarSet**](AccountApi.md#accountAvatarSet) | **PUT** /account/avatar | A new picture (JPEG, PNG, GIF or WebP, base64) in the image field AvatarField; published as a new version. |
| [**accountEmailChange**](AccountApi.md#accountEmailChange) | **POST** /account/email | A new e-mail address with the current password; it takes effect once confirmed from the new mailbox. Not with an API key, not for two-step accounts. |
| [**accountGdprDeletionCancel**](AccountApi.md#accountGdprDeletionCancel) | **DELETE** /account/gdpr/deletion | Cancel the deletion request before it is due. |
| [**accountGdprDeletionRequest**](AccountApi.md#accountGdprDeletionRequest) | **POST** /account/gdpr/deletion | Ask to delete the account, with the current password and the login typed again; carried out after the cooling-off period. Not with an API key, not for two-step accounts. |
| [**accountGdprDeletionStatus**](AccountApi.md#accountGdprDeletionStatus) | **GET** /account/gdpr/deletion | Whether the user asked to delete the account, and when it is due. |
| [**accountGdprExport**](AccountApi.md#accountGdprExport) | **GET** /account/gdpr/export | The account as exp:user:export writes it (login, e-mail, names, state, groups, last visit; never a password). |
| [**accountMe**](AccountApi.md#accountMe) | **GET** /account/me | The user the request acts as: login, e-mail, name, groups, how it signed in. |
| [**accountPasswordChange**](AccountApi.md#accountPasswordChange) | **POST** /account/password | Change the password with the current one. Not for an account with two-step sign-in (web form only), not with an API key. |
| [**accountPreferencesGet**](AccountApi.md#accountPreferencesGet) | **GET** /account/preferences | The preferences of the user that the site opens to the API. |
| [**accountPreferencesSet**](AccountApi.md#accountPreferencesSet) | **PATCH** /account/preferences | Set one preference the site opens to the API. |
| [**accountProfileGet**](AccountApi.md#accountProfileGet) | **GET** /account/profile | The fields of the user&#39;s own object that the API may answer, which of them may be changed, the picture. |
| [**accountProfileUpdate**](AccountApi.md#accountProfileUpdate) | **PATCH** /account/profile | Change fields of the user&#39;s own object that the site opens (ProfileFieldList[]); published as a new version. |
| [**accountSessionsList**](AccountApi.md#accountSessionsList) | **GET** /account/sessions | The user&#39;s signed-in sessions now, the current one first. |
| [**accountSessionsRevoke**](AccountApi.md#accountSessionsRevoke) | **DELETE** /account/sessions/{id} | Ends one of the user&#39;s sessions. |
| [**accountSessionsRevokeOthers**](AccountApi.md#accountSessionsRevokeOthers) | **POST** /account/sessions/revoke-others | Ends every session of the user but the one of this request. |


<a id="accountApiKeysCreate"></a>
# **accountApiKeysCreate**
> AccountNewApiKey accountApiKeysCreate(accountApiKeysCreateRequest)

Make an API key for the user; its token is answered once. Not with an API key.

Optional: part of the feature set account; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = AccountApi()
val accountApiKeysCreateRequest : AccountApiKeysCreateRequest =  // AccountApiKeysCreateRequest | 
try {
    val result : AccountNewApiKey = apiInstance.accountApiKeysCreate(accountApiKeysCreateRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AccountApi#accountApiKeysCreate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AccountApi#accountApiKeysCreate")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **accountApiKeysCreateRequest** | [**AccountApiKeysCreateRequest**](AccountApiKeysCreateRequest.md)|  | |

### Return type

[**AccountNewApiKey**](AccountNewApiKey.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="accountApiKeysList"></a>
# **accountApiKeysList**
> AccountApiKeys accountApiKeysList(ifNoneMatch)

The user&#39;s own API keys, what a new one may have.

Optional: part of the feature set account; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = AccountApi()
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : AccountApiKeys = apiInstance.accountApiKeysList(ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AccountApi#accountApiKeysList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AccountApi#accountApiKeysList")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**AccountApiKeys**](AccountApiKeys.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="accountApiKeysRevoke"></a>
# **accountApiKeysRevoke**
> AccountRevokedApiKey accountApiKeysRevoke(id)

Revoke one of the user&#39;s own API keys (also the one this request uses).

Optional: part of the feature set account; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = AccountApi()
val id : kotlin.Int = 56 // kotlin.Int | 
try {
    val result : AccountRevokedApiKey = apiInstance.accountApiKeysRevoke(id)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AccountApi#accountApiKeysRevoke")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AccountApi#accountApiKeysRevoke")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**|  | |

### Return type

[**AccountRevokedApiKey**](AccountRevokedApiKey.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="accountAvatarDelete"></a>
# **accountAvatarDelete**
> AccountProfile accountAvatarDelete()

Remove the picture; published as a new version.

Optional: part of the feature set account; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = AccountApi()
try {
    val result : AccountProfile = apiInstance.accountAvatarDelete()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AccountApi#accountAvatarDelete")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AccountApi#accountAvatarDelete")
    e.printStackTrace()
}
```

### Parameters
This endpoint does not need any parameter.

### Return type

[**AccountProfile**](AccountProfile.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="accountAvatarSet"></a>
# **accountAvatarSet**
> AccountProfile accountAvatarSet(accountAvatarSetRequest)

A new picture (JPEG, PNG, GIF or WebP, base64) in the image field AvatarField; published as a new version.

Optional: part of the feature set account; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = AccountApi()
val accountAvatarSetRequest : AccountAvatarSetRequest =  // AccountAvatarSetRequest | 
try {
    val result : AccountProfile = apiInstance.accountAvatarSet(accountAvatarSetRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AccountApi#accountAvatarSet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AccountApi#accountAvatarSet")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **accountAvatarSetRequest** | [**AccountAvatarSetRequest**](AccountAvatarSetRequest.md)|  | |

### Return type

[**AccountProfile**](AccountProfile.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="accountEmailChange"></a>
# **accountEmailChange**
> AccountEmailChange accountEmailChange(accountEmailChangeRequest)

A new e-mail address with the current password; it takes effect once confirmed from the new mailbox. Not with an API key, not for two-step accounts.

Optional: part of the feature set account; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = AccountApi()
val accountEmailChangeRequest : AccountEmailChangeRequest =  // AccountEmailChangeRequest | 
try {
    val result : AccountEmailChange = apiInstance.accountEmailChange(accountEmailChangeRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AccountApi#accountEmailChange")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AccountApi#accountEmailChange")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **accountEmailChangeRequest** | [**AccountEmailChangeRequest**](AccountEmailChangeRequest.md)|  | |

### Return type

[**AccountEmailChange**](AccountEmailChange.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="accountGdprDeletionCancel"></a>
# **accountGdprDeletionCancel**
> AccountDeletion accountGdprDeletionCancel()

Cancel the deletion request before it is due.

Optional: part of the feature set account; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = AccountApi()
try {
    val result : AccountDeletion = apiInstance.accountGdprDeletionCancel()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AccountApi#accountGdprDeletionCancel")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AccountApi#accountGdprDeletionCancel")
    e.printStackTrace()
}
```

### Parameters
This endpoint does not need any parameter.

### Return type

[**AccountDeletion**](AccountDeletion.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="accountGdprDeletionRequest"></a>
# **accountGdprDeletionRequest**
> AccountDeletion accountGdprDeletionRequest(accountGdprDeletionRequestRequest)

Ask to delete the account, with the current password and the login typed again; carried out after the cooling-off period. Not with an API key, not for two-step accounts.

Optional: part of the feature set account; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = AccountApi()
val accountGdprDeletionRequestRequest : AccountGdprDeletionRequestRequest =  // AccountGdprDeletionRequestRequest | 
try {
    val result : AccountDeletion = apiInstance.accountGdprDeletionRequest(accountGdprDeletionRequestRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AccountApi#accountGdprDeletionRequest")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AccountApi#accountGdprDeletionRequest")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **accountGdprDeletionRequestRequest** | [**AccountGdprDeletionRequestRequest**](AccountGdprDeletionRequestRequest.md)|  | |

### Return type

[**AccountDeletion**](AccountDeletion.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="accountGdprDeletionStatus"></a>
# **accountGdprDeletionStatus**
> AccountDeletion accountGdprDeletionStatus(ifNoneMatch)

Whether the user asked to delete the account, and when it is due.

Optional: part of the feature set account; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = AccountApi()
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : AccountDeletion = apiInstance.accountGdprDeletionStatus(ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AccountApi#accountGdprDeletionStatus")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AccountApi#accountGdprDeletionStatus")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**AccountDeletion**](AccountDeletion.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="accountGdprExport"></a>
# **accountGdprExport**
> AccountExport accountGdprExport(ifNoneMatch)

The account as exp:user:export writes it (login, e-mail, names, state, groups, last visit; never a password).

Optional: part of the feature set account; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = AccountApi()
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : AccountExport = apiInstance.accountGdprExport(ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AccountApi#accountGdprExport")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AccountApi#accountGdprExport")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**AccountExport**](AccountExport.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="accountMe"></a>
# **accountMe**
> AccountMe accountMe(ifNoneMatch)

The user the request acts as: login, e-mail, name, groups, how it signed in.

Optional: part of the feature set account; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = AccountApi()
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : AccountMe = apiInstance.accountMe(ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AccountApi#accountMe")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AccountApi#accountMe")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**AccountMe**](AccountMe.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="accountPasswordChange"></a>
# **accountPasswordChange**
> AccountPasswordChanged accountPasswordChange(accountPasswordChangeRequest)

Change the password with the current one. Not for an account with two-step sign-in (web form only), not with an API key.

Optional: part of the feature set account; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = AccountApi()
val accountPasswordChangeRequest : AccountPasswordChangeRequest =  // AccountPasswordChangeRequest | 
try {
    val result : AccountPasswordChanged = apiInstance.accountPasswordChange(accountPasswordChangeRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AccountApi#accountPasswordChange")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AccountApi#accountPasswordChange")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **accountPasswordChangeRequest** | [**AccountPasswordChangeRequest**](AccountPasswordChangeRequest.md)|  | |

### Return type

[**AccountPasswordChanged**](AccountPasswordChanged.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="accountPreferencesGet"></a>
# **accountPreferencesGet**
> AccountPreferences accountPreferencesGet(ifNoneMatch)

The preferences of the user that the site opens to the API.

Optional: part of the feature set account; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = AccountApi()
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : AccountPreferences = apiInstance.accountPreferencesGet(ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AccountApi#accountPreferencesGet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AccountApi#accountPreferencesGet")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**AccountPreferences**](AccountPreferences.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="accountPreferencesSet"></a>
# **accountPreferencesSet**
> AccountPreference accountPreferencesSet(accountPreferencesSetRequest)

Set one preference the site opens to the API.

Optional: part of the feature set account; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = AccountApi()
val accountPreferencesSetRequest : AccountPreferencesSetRequest =  // AccountPreferencesSetRequest | 
try {
    val result : AccountPreference = apiInstance.accountPreferencesSet(accountPreferencesSetRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AccountApi#accountPreferencesSet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AccountApi#accountPreferencesSet")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **accountPreferencesSetRequest** | [**AccountPreferencesSetRequest**](AccountPreferencesSetRequest.md)|  | |

### Return type

[**AccountPreference**](AccountPreference.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="accountProfileGet"></a>
# **accountProfileGet**
> AccountProfile accountProfileGet(ifNoneMatch)

The fields of the user&#39;s own object that the API may answer, which of them may be changed, the picture.

Optional: part of the feature set account; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = AccountApi()
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : AccountProfile = apiInstance.accountProfileGet(ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AccountApi#accountProfileGet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AccountApi#accountProfileGet")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**AccountProfile**](AccountProfile.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="accountProfileUpdate"></a>
# **accountProfileUpdate**
> AccountProfile accountProfileUpdate(accountProfileUpdateRequest)

Change fields of the user&#39;s own object that the site opens (ProfileFieldList[]); published as a new version.

Optional: part of the feature set account; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = AccountApi()
val accountProfileUpdateRequest : AccountProfileUpdateRequest =  // AccountProfileUpdateRequest | 
try {
    val result : AccountProfile = apiInstance.accountProfileUpdate(accountProfileUpdateRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AccountApi#accountProfileUpdate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AccountApi#accountProfileUpdate")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **accountProfileUpdateRequest** | [**AccountProfileUpdateRequest**](AccountProfileUpdateRequest.md)|  | |

### Return type

[**AccountProfile**](AccountProfile.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="accountSessionsList"></a>
# **accountSessionsList**
> AccountSessions accountSessionsList(ifNoneMatch)

The user&#39;s signed-in sessions now, the current one first.

Optional: part of the feature set account; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = AccountApi()
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : AccountSessions = apiInstance.accountSessionsList(ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AccountApi#accountSessionsList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AccountApi#accountSessionsList")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**AccountSessions**](AccountSessions.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="accountSessionsRevoke"></a>
# **accountSessionsRevoke**
> AccountRevokedSessions accountSessionsRevoke(id)

Ends one of the user&#39;s sessions.

Optional: part of the feature set account; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = AccountApi()
val id : kotlin.Int = 56 // kotlin.Int | 
try {
    val result : AccountRevokedSessions = apiInstance.accountSessionsRevoke(id)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AccountApi#accountSessionsRevoke")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AccountApi#accountSessionsRevoke")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**|  | |

### Return type

[**AccountRevokedSessions**](AccountRevokedSessions.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="accountSessionsRevokeOthers"></a>
# **accountSessionsRevokeOthers**
> AccountRevokedSessions accountSessionsRevokeOthers()

Ends every session of the user but the one of this request.

Optional: part of the feature set account; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = AccountApi()
try {
    val result : AccountRevokedSessions = apiInstance.accountSessionsRevokeOthers()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AccountApi#accountSessionsRevokeOthers")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AccountApi#accountSessionsRevokeOthers")
    e.printStackTrace()
}
```

### Parameters
This endpoint does not need any parameter.

### Return type

[**AccountRevokedSessions**](AccountRevokedSessions.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

