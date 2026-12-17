# SearchApi

All URIs are relative to *http://localhost*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**searchPage**](SearchApi.md#searchPage) | **GET** /search/page | The site&#39;s search page (content/search) as its template sees it: the search of view parameters, the filter bar (content types, sort orders), the active filters, \&quot;Did you mean\&quot;, the page of hits and the pager&#39;s numbers, from the same engine and settings. |
| [**searchQuery**](SearchApi.md#searchQuery) | **GET** /search/query | Search: hits with highlights, filters, sort and facets. |
| [**searchSavedAlertGet**](SearchApi.md#searchSavedAlertGet) | **GET** /search/saved/{id}/alert | Whether a saved search of the requester has an alert, and when it last ran and told. |
| [**searchSavedAlertSet**](SearchApi.md#searchSavedAlertSet) | **PUT** /search/saved/{id}/alert | Switches the alert of a saved search on or off: a user notification when new hits are published (cronjob searchalerts.php, at most AlertNotificationsPerDay a day). |
| [**searchSavedCreate**](SearchApi.md#searchSavedCreate) | **POST** /search/saved | Saves a search (text, section, subtree) under a name; the same search again keeps one entry and takes the new name. |
| [**searchSavedDelete**](SearchApi.md#searchSavedDelete) | **DELETE** /search/saved/{id} | Removes a saved search of the requester. |
| [**searchSavedList**](SearchApi.md#searchSavedList) | **GET** /search/saved | The requester&#39;s saved searches. |
| [**searchSavedRun**](SearchApi.md#searchSavedRun) | **GET** /search/saved/{id}/run | Runs a saved search: the hits as search.query answers them. |
| [**searchSimilar**](SearchApi.md#searchSimilar) | **GET** /search/similar | Similar content: the telling words of a location the requester may read, searched again; hits by read rights, never the location itself. |
| [**searchSpell**](SearchApi.md#searchSpell) | **GET** /search/spell | Spelling: the text as the engine&#39;s spell checker corrects it (ezfind); the kernel&#39;s engine has none and answers supported false. |
| [**searchSuggest**](SearchApi.md#searchSuggest) | **GET** /search/suggest | Type-ahead: titles of content and phrases others searched for that start like the text. |
| [**searchTop**](SearchApi.md#searchTop) | **GET** /search/top | The phrases searched for most, with how many hits they got on average. |


<a id="searchPage"></a>
# **searchPage**
> SearchPage searchPage(path, ifNoneMatch)

The site&#39;s search page (content/search) as its template sees it: the search of view parameters, the filter bar (content types, sort orders), the active filters, \&quot;Did you mean\&quot;, the page of hits and the pager&#39;s numbers, from the same engine and settings.

Optional: part of the feature set search; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = SearchApi()
val path : kotlin.String = path_example // kotlin.String | The view parameters of the address after content/search, e.g. /(text)/easter/(class)/2,16/(offset)/10; empty: the empty search page.
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : SearchPage = apiInstance.searchPage(path, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SearchApi#searchPage")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SearchApi#searchPage")
    e.printStackTrace()
}
```

### Parameters
| **path** | **kotlin.String**| The view parameters of the address after content/search, e.g. /(text)/easter/(class)/2,16/(offset)/10; empty: the empty search page. | [optional] [default to &quot;&quot;] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**SearchPage**](SearchPage.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="searchQuery"></a>
# **searchQuery**
> SearchResults searchQuery(q, classes, subtree, sections, publishedAfter, publishedBefore, language, sort, facets, limit, offset, ifNoneMatch)

Search: hits with highlights, filters, sort and facets.

Optional: part of the feature set search; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = SearchApi()
val q : kotlin.String = q_example // kotlin.String | The text; empty finds everything the filters allow.
val classes : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Class identifiers.
val subtree : kotlin.collections.List<kotlin.Int> =  // kotlin.collections.List<kotlin.Int> | Node ids: only below these.
val sections : kotlin.collections.List<kotlin.Int> =  // kotlin.collections.List<kotlin.Int> | Section ids.
val publishedAfter : kotlin.String = publishedAfter_example // kotlin.String | ISO 8601 date or time.
val publishedBefore : kotlin.String = publishedBefore_example // kotlin.String | ISO 8601 date or time.
val language : kotlin.String = language_example // kotlin.String | 
val sort : kotlin.String = sort_example // kotlin.String | 
val facets : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | 
val limit : kotlin.Int = 56 // kotlin.Int | 
val offset : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : SearchResults = apiInstance.searchQuery(q, classes, subtree, sections, publishedAfter, publishedBefore, language, sort, facets, limit, offset, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SearchApi#searchQuery")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SearchApi#searchQuery")
    e.printStackTrace()
}
```

### Parameters
| **q** | **kotlin.String**| The text; empty finds everything the filters allow. | [optional] |
| **classes** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Class identifiers. | [optional] |
| **subtree** | [**kotlin.collections.List&lt;kotlin.Int&gt;**](kotlin.Int.md)| Node ids: only below these. | [optional] |
| **sections** | [**kotlin.collections.List&lt;kotlin.Int&gt;**](kotlin.Int.md)| Section ids. | [optional] |
| **publishedAfter** | **kotlin.String**| ISO 8601 date or time. | [optional] |
| **publishedBefore** | **kotlin.String**| ISO 8601 date or time. | [optional] |
| **language** | **kotlin.String**|  | [optional] |
| **sort** | **kotlin.String**|  | [optional] [default to Sort.RELEVANCE] [enum: relevance, published, modified, name] |
| **facets** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)|  | [optional] [enum: class, section] |
| **limit** | **kotlin.Int**|  | [optional] [default to 10] |
| **offset** | **kotlin.Int**|  | [optional] [default to 0] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**SearchResults**](SearchResults.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="searchSavedAlertGet"></a>
# **searchSavedAlertGet**
> SearchSavedAlert searchSavedAlertGet(id, ifNoneMatch)

Whether a saved search of the requester has an alert, and when it last ran and told.

Optional: part of the feature set search; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = SearchApi()
val id : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : SearchSavedAlert = apiInstance.searchSavedAlertGet(id, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SearchApi#searchSavedAlertGet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SearchApi#searchSavedAlertGet")
    e.printStackTrace()
}
```

### Parameters
| **id** | **kotlin.Int**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**SearchSavedAlert**](SearchSavedAlert.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="searchSavedAlertSet"></a>
# **searchSavedAlertSet**
> SearchSavedAlert searchSavedAlertSet(id, searchSavedAlertSetRequest)

Switches the alert of a saved search on or off: a user notification when new hits are published (cronjob searchalerts.php, at most AlertNotificationsPerDay a day).

Optional: part of the feature set search; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = SearchApi()
val id : kotlin.Int = 56 // kotlin.Int | 
val searchSavedAlertSetRequest : SearchSavedAlertSetRequest =  // SearchSavedAlertSetRequest | 
try {
    val result : SearchSavedAlert = apiInstance.searchSavedAlertSet(id, searchSavedAlertSetRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SearchApi#searchSavedAlertSet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SearchApi#searchSavedAlertSet")
    e.printStackTrace()
}
```

### Parameters
| **id** | **kotlin.Int**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **searchSavedAlertSetRequest** | [**SearchSavedAlertSetRequest**](SearchSavedAlertSetRequest.md)|  | |

### Return type

[**SearchSavedAlert**](SearchSavedAlert.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="searchSavedCreate"></a>
# **searchSavedCreate**
> SearchSaved searchSavedCreate(searchSavedCreateRequest)

Saves a search (text, section, subtree) under a name; the same search again keeps one entry and takes the new name.

Optional: part of the feature set search; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = SearchApi()
val searchSavedCreateRequest : SearchSavedCreateRequest =  // SearchSavedCreateRequest | 
try {
    val result : SearchSaved = apiInstance.searchSavedCreate(searchSavedCreateRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SearchApi#searchSavedCreate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SearchApi#searchSavedCreate")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **searchSavedCreateRequest** | [**SearchSavedCreateRequest**](SearchSavedCreateRequest.md)|  | |

### Return type

[**SearchSaved**](SearchSaved.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="searchSavedDelete"></a>
# **searchSavedDelete**
> SearchSavedRemoved searchSavedDelete(id)

Removes a saved search of the requester.

Optional: part of the feature set search; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = SearchApi()
val id : kotlin.Int = 56 // kotlin.Int | 
try {
    val result : SearchSavedRemoved = apiInstance.searchSavedDelete(id)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SearchApi#searchSavedDelete")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SearchApi#searchSavedDelete")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int**|  | |

### Return type

[**SearchSavedRemoved**](SearchSavedRemoved.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="searchSavedList"></a>
# **searchSavedList**
> SearchSavedList searchSavedList(ifNoneMatch)

The requester&#39;s saved searches.

Optional: part of the feature set search; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = SearchApi()
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : SearchSavedList = apiInstance.searchSavedList(ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SearchApi#searchSavedList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SearchApi#searchSavedList")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**SearchSavedList**](SearchSavedList.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="searchSavedRun"></a>
# **searchSavedRun**
> SearchResults searchSavedRun(id, limit, offset, ifNoneMatch)

Runs a saved search: the hits as search.query answers them.

Optional: part of the feature set search; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = SearchApi()
val id : kotlin.Int = 56 // kotlin.Int | 
val limit : kotlin.Int = 56 // kotlin.Int | 
val offset : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : SearchResults = apiInstance.searchSavedRun(id, limit, offset, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SearchApi#searchSavedRun")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SearchApi#searchSavedRun")
    e.printStackTrace()
}
```

### Parameters
| **id** | **kotlin.Int**|  | |
| **limit** | **kotlin.Int**|  | [optional] [default to 10] |
| **offset** | **kotlin.Int**|  | [optional] [default to 0] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**SearchResults**](SearchResults.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="searchSimilar"></a>
# **searchSimilar**
> SearchSimilar searchSimilar(nodeId, classes, sameClass, limit, ifNoneMatch)

Similar content: the telling words of a location the requester may read, searched again; hits by read rights, never the location itself.

Optional: part of the feature set search; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = SearchApi()
val nodeId : kotlin.Int = 56 // kotlin.Int | 
val classes : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Class identifiers; default: every class the contract shows the requester.
val sameClass : kotlin.Boolean = true // kotlin.Boolean | true: only content of the location's class.
val limit : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : SearchSimilar = apiInstance.searchSimilar(nodeId, classes, sameClass, limit, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SearchApi#searchSimilar")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SearchApi#searchSimilar")
    e.printStackTrace()
}
```

### Parameters
| **nodeId** | **kotlin.Int**|  | |
| **classes** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Class identifiers; default: every class the contract shows the requester. | [optional] |
| **sameClass** | **kotlin.Boolean**| true: only content of the location&#39;s class. | [optional] |
| **limit** | **kotlin.Int**|  | [optional] [default to 5] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**SearchSimilar**](SearchSimilar.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="searchSpell"></a>
# **searchSpell**
> SearchSpelling searchSpell(q, ifNoneMatch)

Spelling: the text as the engine&#39;s spell checker corrects it (ezfind); the kernel&#39;s engine has none and answers supported false.

Optional: part of the feature set search; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = SearchApi()
val q : kotlin.String = q_example // kotlin.String | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : SearchSpelling = apiInstance.searchSpell(q, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SearchApi#searchSpell")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SearchApi#searchSpell")
    e.printStackTrace()
}
```

### Parameters
| **q** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**SearchSpelling**](SearchSpelling.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="searchSuggest"></a>
# **searchSuggest**
> SearchSuggestions searchSuggest(q, limit, ifNoneMatch)

Type-ahead: titles of content and phrases others searched for that start like the text.

Optional: part of the feature set search; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = SearchApi()
val q : kotlin.String = q_example // kotlin.String | 
val limit : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : SearchSuggestions = apiInstance.searchSuggest(q, limit, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SearchApi#searchSuggest")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SearchApi#searchSuggest")
    e.printStackTrace()
}
```

### Parameters
| **q** | **kotlin.String**|  | |
| **limit** | **kotlin.Int**|  | [optional] [default to 6] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**SearchSuggestions**](SearchSuggestions.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="searchTop"></a>
# **searchTop**
> SearchTopPhrases searchTop(limit, offset, zeroHits, ifNoneMatch)

The phrases searched for most, with how many hits they got on average.

Optional: part of the feature set search; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = SearchApi()
val limit : kotlin.Int = 56 // kotlin.Int | 
val offset : kotlin.Int = 56 // kotlin.Int | 
val zeroHits : kotlin.Boolean = true // kotlin.Boolean | true: only phrases that found nothing (content to write).
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : SearchTopPhrases = apiInstance.searchTop(limit, offset, zeroHits, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SearchApi#searchTop")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SearchApi#searchTop")
    e.printStackTrace()
}
```

### Parameters
| **limit** | **kotlin.Int**|  | [optional] [default to 20] |
| **offset** | **kotlin.Int**|  | [optional] [default to 0] |
| **zeroHits** | **kotlin.Boolean**| true: only phrases that found nothing (content to write). | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**SearchTopPhrases**](SearchTopPhrases.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

