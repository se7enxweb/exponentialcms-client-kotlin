# RolesApi

All URIs are relative to *http://localhost*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**rolesAssignments**](RolesApi.md#rolesAssignments) | **GET** /roles/{id}/assignments | The users and user groups a role is assigned to, with the limitation of each assignment, by name. |
| [**rolesGet**](RolesApi.md#rolesGet) | **GET** /roles/{id} | One role with its policies and their limitations. |
| [**rolesList**](RolesApi.md#rolesList) | **GET** /roles | The roles, by name, with how many policies and assignments each has. |


<a id="rolesAssignments"></a>
# **rolesAssignments**
> RolesAssignments rolesAssignments(id, q, limit, offset, ifNoneMatch)

The users and user groups a role is assigned to, with the limitation of each assignment, by name.

Optional: part of the feature set roles; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = RolesApi()
val id : kotlin.Int = 56 // kotlin.Int | 
val q : kotlin.String = q_example // kotlin.String | Text the name of the user or group contains.
val limit : kotlin.Int = 56 // kotlin.Int | 
val offset : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : RolesAssignments = apiInstance.rolesAssignments(id, q, limit, offset, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling RolesApi#rolesAssignments")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling RolesApi#rolesAssignments")
    e.printStackTrace()
}
```

### Parameters
| **id** | **kotlin.Int**|  | |
| **q** | **kotlin.String**| Text the name of the user or group contains. | [optional] |
| **limit** | **kotlin.Int**|  | [optional] [default to 50] |
| **offset** | **kotlin.Int**|  | [optional] [default to 0] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**RolesAssignments**](RolesAssignments.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="rolesGet"></a>
# **rolesGet**
> RolesDetail rolesGet(id, ifNoneMatch)

One role with its policies and their limitations.

Optional: part of the feature set roles; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = RolesApi()
val id : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : RolesDetail = apiInstance.rolesGet(id, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling RolesApi#rolesGet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling RolesApi#rolesGet")
    e.printStackTrace()
}
```

### Parameters
| **id** | **kotlin.Int**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**RolesDetail**](RolesDetail.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="rolesList"></a>
# **rolesList**
> RolesList rolesList(ifNoneMatch)

The roles, by name, with how many policies and assignments each has.

Optional: part of the feature set roles; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = RolesApi()
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : RolesList = apiInstance.rolesList(ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling RolesApi#rolesList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling RolesApi#rolesList")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**RolesList**](RolesList.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

