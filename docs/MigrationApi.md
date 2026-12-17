# MigrationApi

All URIs are relative to *http://localhost*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**migrationRun**](MigrationApi.md#migrationRun) | **GET** /migration/runs/{id} | One run of migrations and the migrations it wrote (policy migration/read; null without it or when there is no such run). |
| [**migrationRuns**](MigrationApi.md#migrationRuns) | **GET** /migration/runs | The latest runs of migrations, newest first (policy migration/read). |
| [**migrationStatus**](MigrationApi.md#migrationStatus) | **GET** /migration/status | The state of the migrations of the installation (policy migration/read; null without it). |
| [**migrations**](MigrationApi.md#migrations) | **GET** /migration | The migrations found for the environment, the upgrade steps of the kernel first, with their state (policy migration/read). |


<a id="migrationRun"></a>
# **migrationRun**
> MigrationRun migrationRun(id, ifNoneMatch)

One run of migrations and the migrations it wrote (policy migration/read; null without it or when there is no such run).

Optional: part of the feature set migration; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = MigrationApi()
val id : kotlin.String = id_example // kotlin.String | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : MigrationRun = apiInstance.migrationRun(id, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MigrationApi#migrationRun")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MigrationApi#migrationRun")
    e.printStackTrace()
}
```

### Parameters
| **id** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**MigrationRun**](MigrationRun.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="migrationRuns"></a>
# **migrationRuns**
> kotlin.collections.List&lt;MigrationRun&gt; migrationRuns(limit, offset, ifNoneMatch)

The latest runs of migrations, newest first (policy migration/read).

Optional: part of the feature set migration; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = MigrationApi()
val limit : kotlin.Int = 56 // kotlin.Int | At most this many (1 to 100).
val offset : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : kotlin.collections.List<MigrationRun> = apiInstance.migrationRuns(limit, offset, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MigrationApi#migrationRuns")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MigrationApi#migrationRuns")
    e.printStackTrace()
}
```

### Parameters
| **limit** | **kotlin.Int**| At most this many (1 to 100). | [optional] [default to 20] |
| **offset** | **kotlin.Int**|  | [optional] [default to 0] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**kotlin.collections.List&lt;MigrationRun&gt;**](MigrationRun.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="migrationStatus"></a>
# **migrationStatus**
> MigrationStatus migrationStatus(ifNoneMatch)

The state of the migrations of the installation (policy migration/read; null without it).

Optional: part of the feature set migration; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = MigrationApi()
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : MigrationStatus = apiInstance.migrationStatus(ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MigrationApi#migrationStatus")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MigrationApi#migrationStatus")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**MigrationStatus**](MigrationStatus.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="migrations"></a>
# **migrations**
> kotlin.collections.List&lt;Migration&gt; migrations(state, source, ifNoneMatch)

The migrations found for the environment, the upgrade steps of the kernel first, with their state (policy migration/read).

Optional: part of the feature set migration; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = MigrationApi()
val state : kotlin.String = state_example // kotlin.String | Only those in this state: done, pending, not-needed, failed, unknown.
val source : kotlin.String = source_example // kotlin.String | Only those of this source: kernel, site, or an extension.
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : kotlin.collections.List<Migration> = apiInstance.migrations(state, source, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MigrationApi#migrations")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MigrationApi#migrations")
    e.printStackTrace()
}
```

### Parameters
| **state** | **kotlin.String**| Only those in this state: done, pending, not-needed, failed, unknown. | [optional] |
| **source** | **kotlin.String**| Only those of this source: kernel, site, or an extension. | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**kotlin.collections.List&lt;Migration&gt;**](Migration.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

