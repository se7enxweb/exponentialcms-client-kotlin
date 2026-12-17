# MailpreferencesApi

All URIs are relative to *http://localhost*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**mailpreferencesGet**](MailpreferencesApi.md#mailpreferencesGet) | **GET** /mailpreferences/preferences | The person&#39;s mail categories with their state and frequency. |
| [**mailpreferencesRequestLink**](MailpreferencesApi.md#mailpreferencesRequestLink) | **POST** /mailpreferences/link | Sends a link to the preferences to an address; the answer is the same for every address. |
| [**mailpreferencesSet**](MailpreferencesApi.md#mailpreferencesSet) | **POST** /mailpreferences/preferences | Switches categories on or off (double opt-in: pending until confirmed), sets frequencies, or switches all optional mail. |
| [**mailpreferencesUnsubscribeAll**](MailpreferencesApi.md#mailpreferencesUnsubscribeAll) | **POST** /mailpreferences/unsubscribe | No optional mail any more: the master switch off and the address on the suppression list. |


<a id="mailpreferencesGet"></a>
# **mailpreferencesGet**
> MailpreferencesPreferences mailpreferencesGet(token, ifNoneMatch)

The person&#39;s mail categories with their state and frequency.

Optional: part of the feature set mailpreferences; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = MailpreferencesApi()
val token : kotlin.String = token_example // kotlin.String | The token of a link from a mail, for a person who is not signed in.
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : MailpreferencesPreferences = apiInstance.mailpreferencesGet(token, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MailpreferencesApi#mailpreferencesGet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MailpreferencesApi#mailpreferencesGet")
    e.printStackTrace()
}
```

### Parameters
| **token** | **kotlin.String**| The token of a link from a mail, for a person who is not signed in. | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**MailpreferencesPreferences**](MailpreferencesPreferences.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="mailpreferencesRequestLink"></a>
# **mailpreferencesRequestLink**
> MailpreferencesLink mailpreferencesRequestLink(mailpreferencesRequestLinkRequest)

Sends a link to the preferences to an address; the answer is the same for every address.

Optional: part of the feature set mailpreferences; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = MailpreferencesApi()
val mailpreferencesRequestLinkRequest : MailpreferencesRequestLinkRequest =  // MailpreferencesRequestLinkRequest | 
try {
    val result : MailpreferencesLink = apiInstance.mailpreferencesRequestLink(mailpreferencesRequestLinkRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MailpreferencesApi#mailpreferencesRequestLink")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MailpreferencesApi#mailpreferencesRequestLink")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **mailpreferencesRequestLinkRequest** | [**MailpreferencesRequestLinkRequest**](MailpreferencesRequestLinkRequest.md)|  | |

### Return type

[**MailpreferencesLink**](MailpreferencesLink.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="mailpreferencesSet"></a>
# **mailpreferencesSet**
> MailpreferencesPreferences mailpreferencesSet(mailpreferencesSetRequest)

Switches categories on or off (double opt-in: pending until confirmed), sets frequencies, or switches all optional mail.

Optional: part of the feature set mailpreferences; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = MailpreferencesApi()
val mailpreferencesSetRequest : MailpreferencesSetRequest =  // MailpreferencesSetRequest | 
try {
    val result : MailpreferencesPreferences = apiInstance.mailpreferencesSet(mailpreferencesSetRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MailpreferencesApi#mailpreferencesSet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MailpreferencesApi#mailpreferencesSet")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **mailpreferencesSetRequest** | [**MailpreferencesSetRequest**](MailpreferencesSetRequest.md)|  | [optional] |

### Return type

[**MailpreferencesPreferences**](MailpreferencesPreferences.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="mailpreferencesUnsubscribeAll"></a>
# **mailpreferencesUnsubscribeAll**
> MailpreferencesPreferences mailpreferencesUnsubscribeAll(mailpreferencesUnsubscribeAllRequest)

No optional mail any more: the master switch off and the address on the suppression list.

Optional: part of the feature set mailpreferences; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = MailpreferencesApi()
val mailpreferencesUnsubscribeAllRequest : MailpreferencesUnsubscribeAllRequest =  // MailpreferencesUnsubscribeAllRequest | 
try {
    val result : MailpreferencesPreferences = apiInstance.mailpreferencesUnsubscribeAll(mailpreferencesUnsubscribeAllRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MailpreferencesApi#mailpreferencesUnsubscribeAll")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MailpreferencesApi#mailpreferencesUnsubscribeAll")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **mailpreferencesUnsubscribeAllRequest** | [**MailpreferencesUnsubscribeAllRequest**](MailpreferencesUnsubscribeAllRequest.md)|  | [optional] |

### Return type

[**MailpreferencesPreferences**](MailpreferencesPreferences.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

