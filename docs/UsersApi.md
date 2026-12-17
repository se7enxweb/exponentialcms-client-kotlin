# UsersApi

All URIs are relative to *http://localhost*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**usersGet**](UsersApi.md#usersGet) | **GET** /users/{id} | One account: its state, sign-ins, groups, every role assignment with its limitation, and the profile fields the field rule lets through. |
| [**usersGroups**](UsersApi.md#usersGroups) | **GET** /users/groups | The user groups below the users root, in tree order, with their members, subgroups and the roles assigned to each. |
| [**usersList**](UsersApi.md#usersList) | **GET** /users | The user accounts as the page Check user accounts lists them: filter, search, order and paging; state, last sign-in, groups and roles. |


<a id="usersGet"></a>
# **usersGet**
> UsersUser usersGet(id, ifNoneMatch)

One account: its state, sign-ins, groups, every role assignment with its limitation, and the profile fields the field rule lets through.

Optional: part of the feature set users; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = UsersApi()
val id : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : UsersUser = apiInstance.usersGet(id, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling UsersApi#usersGet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling UsersApi#usersGet")
    e.printStackTrace()
}
```

### Parameters
| **id** | **kotlin.Int**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**UsersUser**](UsersUser.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="usersGroups"></a>
# **usersGroups**
> UsersGroups usersGroups(ifNoneMatch)

The user groups below the users root, in tree order, with their members, subgroups and the roles assigned to each.

Optional: part of the feature set users; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = UsersApi()
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : UsersGroups = apiInstance.usersGroups(ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling UsersApi#usersGroups")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling UsersApi#usersGroups")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**UsersGroups**](UsersGroups.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="usersList"></a>
# **usersList**
> UsersList usersList(filter, days, groupNodeId, q, sort, order, limit, offset, ifNoneMatch)

The user accounts as the page Check user accounts lists them: filter, search, order and paging; state, last sign-in, groups and roles.

Optional: part of the feature set users; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = UsersApi()
val filter : kotlin.String = filter_example // kotlin.String | duplicate_email only with role/assign; inactive uses days.
val days : kotlin.Int = 56 // kotlin.Int | inactive: not seen for this many days.
val groupNodeId : kotlin.Int = 56 // kotlin.Int | Only accounts placed below this group node.
val q : kotlin.String = q_example // kotlin.String | Text the login or name contains (also the address with role/assign).
val sort : kotlin.String = sort_example // kotlin.String | email only with role/assign.
val order : kotlin.String = order_example // kotlin.String | 
val limit : kotlin.Int = 56 // kotlin.Int | 
val offset : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : UsersList = apiInstance.usersList(filter, days, groupNodeId, q, sort, order, limit, offset, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling UsersApi#usersList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling UsersApi#usersList")
    e.printStackTrace()
}
```

### Parameters
| **filter** | **kotlin.String**| duplicate_email only with role/assign; inactive uses days. | [optional] [default to Filter.ALL] [enum: all, enabled, disabled, unactivated, locked, never, inactive, orphaned, duplicate_login, duplicate_email] |
| **days** | **kotlin.Int**| inactive: not seen for this many days. | [optional] [default to 180] |
| **groupNodeId** | **kotlin.Int**| Only accounts placed below this group node. | [optional] |
| **q** | **kotlin.String**| Text the login or name contains (also the address with role/assign). | [optional] |
| **sort** | **kotlin.String**| email only with role/assign. | [optional] [default to Sort.NAME] [enum: name, login, email, lastLogin, loginCount, id] |
| **order** | **kotlin.String**|  | [optional] [default to Order.ASC] [enum: asc, desc] |
| **limit** | **kotlin.Int**|  | [optional] [default to 25] |
| **offset** | **kotlin.Int**|  | [optional] [default to 0] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**UsersList**](UsersList.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

