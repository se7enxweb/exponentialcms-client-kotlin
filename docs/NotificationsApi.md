# NotificationsApi

All URIs are relative to *http://localhost*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**notificationsDismiss**](NotificationsApi.md#notificationsDismiss) | **DELETE** /notifications/notifications/{id} | Removes a notification of the requester. |
| [**notificationsGet**](NotificationsApi.md#notificationsGet) | **GET** /notifications/notifications/{id} | One notification of the requester. |
| [**notificationsList**](NotificationsApi.md#notificationsList) | **GET** /notifications/notifications | The requester&#39;s notifications, newest first. |
| [**notificationsMarkAllRead**](NotificationsApi.md#notificationsMarkAllRead) | **POST** /notifications/read-all | Marks every unread notification of the requester read, optionally of one type or source. |
| [**notificationsMarkRead**](NotificationsApi.md#notificationsMarkRead) | **POST** /notifications/notifications/{id}/read | Marks a notification read (or, with read false, unread again). |
| [**notificationsPreferences**](NotificationsApi.md#notificationsPreferences) | **GET** /notifications/preferences | The requester&#39;s own channels per notification type: which channels the site sends each type to and which are on. |
| [**notificationsPreferencesSet**](NotificationsApi.md#notificationsPreferencesSet) | **PUT** /notifications/preferences | Switches a channel of a notification type on or off for the requester&#39;s own account; never the system channel, never a channel the site does not send the type to. |
| [**notificationsTypes**](NotificationsApi.md#notificationsTypes) | **GET** /notifications/types | The notification types of the installation and the channels each goes to here. |
| [**notificationsUnreadCount**](NotificationsApi.md#notificationsUnreadCount) | **GET** /notifications/unread-count | How many notifications of the requester are unread. |


<a id="notificationsDismiss"></a>
# **notificationsDismiss**
> NotificationsChanged notificationsDismiss(id)

Removes a notification of the requester.

Optional: part of the feature set notifications; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = NotificationsApi()
val id : kotlin.Int = 56 // kotlin.Int | 
try {
    val result : NotificationsChanged = apiInstance.notificationsDismiss(id)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling NotificationsApi#notificationsDismiss")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling NotificationsApi#notificationsDismiss")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**|  | |

### Return type

[**NotificationsChanged**](NotificationsChanged.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="notificationsGet"></a>
# **notificationsGet**
> NotificationsNotification notificationsGet(id, ifNoneMatch)

One notification of the requester.

Optional: part of the feature set notifications; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = NotificationsApi()
val id : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : NotificationsNotification = apiInstance.notificationsGet(id, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling NotificationsApi#notificationsGet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling NotificationsApi#notificationsGet")
    e.printStackTrace()
}
```

### Parameters
| **id** | **kotlin.Int**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**NotificationsNotification**](NotificationsNotification.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="notificationsList"></a>
# **notificationsList**
> NotificationsPage notificationsList(type, source, state, from, to, limit, offset, ifNoneMatch)

The requester&#39;s notifications, newest first.

Optional: part of the feature set notifications; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = NotificationsApi()
val type : kotlin.String = type_example // kotlin.String | A notification type, <source>.<event> (search.saved_matched ...).
val source : kotlin.String = source_example // kotlin.String | 
val state : kotlin.String = state_example // kotlin.String | 
val from : kotlin.String = from_example // kotlin.String | A day (YYYY-MM-DD), inclusive.
val to : kotlin.String = to_example // kotlin.String | A day (YYYY-MM-DD), inclusive.
val limit : kotlin.Int = 56 // kotlin.Int | 
val offset : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : NotificationsPage = apiInstance.notificationsList(type, source, state, from, to, limit, offset, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling NotificationsApi#notificationsList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling NotificationsApi#notificationsList")
    e.printStackTrace()
}
```

### Parameters
| **type** | **kotlin.String**| A notification type, &lt;source&gt;.&lt;event&gt; (search.saved_matched ...). | [optional] |
| **source** | **kotlin.String**|  | [optional] |
| **state** | **kotlin.String**|  | [optional] [default to State.ALL] [enum: all, unread, read] |
| **from** | **kotlin.String**| A day (YYYY-MM-DD), inclusive. | [optional] |
| **to** | **kotlin.String**| A day (YYYY-MM-DD), inclusive. | [optional] |
| **limit** | **kotlin.Int**|  | [optional] [default to 20] |
| **offset** | **kotlin.Int**|  | [optional] [default to 0] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**NotificationsPage**](NotificationsPage.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="notificationsMarkAllRead"></a>
# **notificationsMarkAllRead**
> NotificationsChanged notificationsMarkAllRead(notificationsMarkAllReadRequest)

Marks every unread notification of the requester read, optionally of one type or source.

Optional: part of the feature set notifications; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = NotificationsApi()
val notificationsMarkAllReadRequest : NotificationsMarkAllReadRequest =  // NotificationsMarkAllReadRequest | 
try {
    val result : NotificationsChanged = apiInstance.notificationsMarkAllRead(notificationsMarkAllReadRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling NotificationsApi#notificationsMarkAllRead")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling NotificationsApi#notificationsMarkAllRead")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **notificationsMarkAllReadRequest** | [**NotificationsMarkAllReadRequest**](NotificationsMarkAllReadRequest.md)|  | [optional] |

### Return type

[**NotificationsChanged**](NotificationsChanged.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="notificationsMarkRead"></a>
# **notificationsMarkRead**
> NotificationsNotification notificationsMarkRead(id, notificationsMarkReadRequest)

Marks a notification read (or, with read false, unread again).

Optional: part of the feature set notifications; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = NotificationsApi()
val id : kotlin.Int = 56 // kotlin.Int | 
val notificationsMarkReadRequest : NotificationsMarkReadRequest =  // NotificationsMarkReadRequest | 
try {
    val result : NotificationsNotification = apiInstance.notificationsMarkRead(id, notificationsMarkReadRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling NotificationsApi#notificationsMarkRead")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling NotificationsApi#notificationsMarkRead")
    e.printStackTrace()
}
```

### Parameters
| **id** | **kotlin.Int**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **notificationsMarkReadRequest** | [**NotificationsMarkReadRequest**](NotificationsMarkReadRequest.md)|  | [optional] |

### Return type

[**NotificationsNotification**](NotificationsNotification.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="notificationsPreferences"></a>
# **notificationsPreferences**
> NotificationsPreferences notificationsPreferences(ifNoneMatch)

The requester&#39;s own channels per notification type: which channels the site sends each type to and which are on.

Optional: part of the feature set notifications; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = NotificationsApi()
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : NotificationsPreferences = apiInstance.notificationsPreferences(ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling NotificationsApi#notificationsPreferences")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling NotificationsApi#notificationsPreferences")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**NotificationsPreferences**](NotificationsPreferences.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="notificationsPreferencesSet"></a>
# **notificationsPreferencesSet**
> NotificationsTypePreference notificationsPreferencesSet(notificationsPreferencesSetRequest)

Switches a channel of a notification type on or off for the requester&#39;s own account; never the system channel, never a channel the site does not send the type to.

Optional: part of the feature set notifications; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = NotificationsApi()
val notificationsPreferencesSetRequest : NotificationsPreferencesSetRequest =  // NotificationsPreferencesSetRequest | 
try {
    val result : NotificationsTypePreference = apiInstance.notificationsPreferencesSet(notificationsPreferencesSetRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling NotificationsApi#notificationsPreferencesSet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling NotificationsApi#notificationsPreferencesSet")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **notificationsPreferencesSetRequest** | [**NotificationsPreferencesSetRequest**](NotificationsPreferencesSetRequest.md)|  | |

### Return type

[**NotificationsTypePreference**](NotificationsTypePreference.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="notificationsTypes"></a>
# **notificationsTypes**
> NotificationsTypes notificationsTypes(ifNoneMatch)

The notification types of the installation and the channels each goes to here.

Optional: part of the feature set notifications; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = NotificationsApi()
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : NotificationsTypes = apiInstance.notificationsTypes(ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling NotificationsApi#notificationsTypes")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling NotificationsApi#notificationsTypes")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**NotificationsTypes**](NotificationsTypes.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="notificationsUnreadCount"></a>
# **notificationsUnreadCount**
> NotificationsCount notificationsUnreadCount(ifNoneMatch)

How many notifications of the requester are unread.

Optional: part of the feature set notifications; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = NotificationsApi()
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : NotificationsCount = apiInstance.notificationsUnreadCount(ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling NotificationsApi#notificationsUnreadCount")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling NotificationsApi#notificationsUnreadCount")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**NotificationsCount**](NotificationsCount.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

