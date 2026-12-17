# CommerceApi

All URIs are relative to *http://localhost*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**commerceBasketAdd**](CommerceApi.md#commerceBasketAdd) | **POST** /commerce/basket/lines | Puts a product into the basket, with its options, as the shop&#39;s add-to-basket does (workflows included). |
| [**commerceBasketCreate**](CommerceApi.md#commerceBasketCreate) | **POST** /commerce/basket | A basket: for an anonymous client a new one with its token (send it back in X-Exponential-Basket); for a signed-in user theirs. |
| [**commerceBasketGet**](CommerceApi.md#commerceBasketGet) | **GET** /commerce/basket | The basket with its lines, VAT per rate, shipping and totals. |
| [**commerceBasketRemove**](CommerceApi.md#commerceBasketRemove) | **DELETE** /commerce/basket/lines/{lineId} | Removes a line. |
| [**commerceBasketUpdate**](CommerceApi.md#commerceBasketUpdate) | **PATCH** /commerce/basket/lines/{lineId} | Sets the quantity of a line (0 removes it), or its options (the line is put in again with them). |
| [**commerceCheckoutCancel**](CommerceApi.md#commerceCheckoutCancel) | **POST** /commerce/checkout/cancel | Drops the temporary order: the basket is the buyer&#39;s again. |
| [**commerceCheckoutConfirm**](CommerceApi.md#commerceCheckoutConfirm) | **POST** /commerce/checkout/confirm | Runs the shop&#39;s checkout of the temporary order: the order completes, or the payment gateway takes over and completes it on its callback. |
| [**commerceCheckoutStart**](CommerceApi.md#commerceCheckoutStart) | **POST** /commerce/checkout | Makes the temporary order of the basket with the buyer&#39;s account and address, and the shop&#39;s confirm step (shipping, discounts): nothing is charged. |
| [**commerceOrder**](CommerceApi.md#commerceOrder) | **GET** /commerce/orders/{orderId} | One of the requester&#39;s orders with its lines, extra items and status history. |
| [**commerceOrders**](CommerceApi.md#commerceOrders) | **GET** /commerce/orders | The requester&#39;s orders, newest first (archived ones too). |
| [**commerceProduct**](CommerceApi.md#commerceProduct) | **GET** /commerce/products/{nodeId} | One product with its price, fields and the options a buyer chooses. |
| [**commerceProducts**](CommerceApi.md#commerceProducts) | **GET** /commerce/products | Products below a node (all products by default), by name or newest first, or by words in name, number and description. |
| [**commerceWishlistAdd**](CommerceApi.md#commerceWishlistAdd) | **POST** /commerce/wishlist/items | Puts a product on the wish list (once). |
| [**commerceWishlistGet**](CommerceApi.md#commerceWishlistGet) | **GET** /commerce/wishlist | The requester&#39;s wish list with the products&#39; prices now. |
| [**commerceWishlistRemove**](CommerceApi.md#commerceWishlistRemove) | **DELETE** /commerce/wishlist/items/{itemId} | Takes an item off the wish list. |


<a id="commerceBasketAdd"></a>
# **commerceBasketAdd**
> CommerceBasket commerceBasketAdd(commerceBasketAddRequest)

Puts a product into the basket, with its options, as the shop&#39;s add-to-basket does (workflows included).

Optional: part of the feature set commerce; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = CommerceApi()
val commerceBasketAddRequest : CommerceBasketAddRequest =  // CommerceBasketAddRequest | 
try {
    val result : CommerceBasket = apiInstance.commerceBasketAdd(commerceBasketAddRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling CommerceApi#commerceBasketAdd")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling CommerceApi#commerceBasketAdd")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **commerceBasketAddRequest** | [**CommerceBasketAddRequest**](CommerceBasketAddRequest.md)|  | |

### Return type

[**CommerceBasket**](CommerceBasket.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="commerceBasketCreate"></a>
# **commerceBasketCreate**
> CommerceBasket commerceBasketCreate()

A basket: for an anonymous client a new one with its token (send it back in X-Exponential-Basket); for a signed-in user theirs.

Optional: part of the feature set commerce; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = CommerceApi()
try {
    val result : CommerceBasket = apiInstance.commerceBasketCreate()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling CommerceApi#commerceBasketCreate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling CommerceApi#commerceBasketCreate")
    e.printStackTrace()
}
```

### Parameters
This endpoint does not need any parameter.

### Return type

[**CommerceBasket**](CommerceBasket.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="commerceBasketGet"></a>
# **commerceBasketGet**
> CommerceBasket commerceBasketGet(ifNoneMatch)

The basket with its lines, VAT per rate, shipping and totals.

Optional: part of the feature set commerce; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = CommerceApi()
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : CommerceBasket = apiInstance.commerceBasketGet(ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling CommerceApi#commerceBasketGet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling CommerceApi#commerceBasketGet")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**CommerceBasket**](CommerceBasket.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="commerceBasketRemove"></a>
# **commerceBasketRemove**
> CommerceBasket commerceBasketRemove(lineId)

Removes a line.

Optional: part of the feature set commerce; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = CommerceApi()
val lineId : kotlin.Int = 56 // kotlin.Int | 
try {
    val result : CommerceBasket = apiInstance.commerceBasketRemove(lineId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling CommerceApi#commerceBasketRemove")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling CommerceApi#commerceBasketRemove")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **lineId** | **kotlin.Int**|  | |

### Return type

[**CommerceBasket**](CommerceBasket.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="commerceBasketUpdate"></a>
# **commerceBasketUpdate**
> CommerceBasket commerceBasketUpdate(lineId, commerceBasketUpdateRequest)

Sets the quantity of a line (0 removes it), or its options (the line is put in again with them).

Optional: part of the feature set commerce; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = CommerceApi()
val lineId : kotlin.Int = 56 // kotlin.Int | 
val commerceBasketUpdateRequest : CommerceBasketUpdateRequest =  // CommerceBasketUpdateRequest | 
try {
    val result : CommerceBasket = apiInstance.commerceBasketUpdate(lineId, commerceBasketUpdateRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling CommerceApi#commerceBasketUpdate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling CommerceApi#commerceBasketUpdate")
    e.printStackTrace()
}
```

### Parameters
| **lineId** | **kotlin.Int**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **commerceBasketUpdateRequest** | [**CommerceBasketUpdateRequest**](CommerceBasketUpdateRequest.md)|  | [optional] |

### Return type

[**CommerceBasket**](CommerceBasket.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="commerceCheckoutCancel"></a>
# **commerceCheckoutCancel**
> CommerceBasket commerceCheckoutCancel()

Drops the temporary order: the basket is the buyer&#39;s again.

Optional: part of the feature set commerce; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = CommerceApi()
try {
    val result : CommerceBasket = apiInstance.commerceCheckoutCancel()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling CommerceApi#commerceCheckoutCancel")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling CommerceApi#commerceCheckoutCancel")
    e.printStackTrace()
}
```

### Parameters
This endpoint does not need any parameter.

### Return type

[**CommerceBasket**](CommerceBasket.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="commerceCheckoutConfirm"></a>
# **commerceCheckoutConfirm**
> CommerceCheckout commerceCheckoutConfirm()

Runs the shop&#39;s checkout of the temporary order: the order completes, or the payment gateway takes over and completes it on its callback.

Optional: part of the feature set commerce; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = CommerceApi()
try {
    val result : CommerceCheckout = apiInstance.commerceCheckoutConfirm()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling CommerceApi#commerceCheckoutConfirm")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling CommerceApi#commerceCheckoutConfirm")
    e.printStackTrace()
}
```

### Parameters
This endpoint does not need any parameter.

### Return type

[**CommerceCheckout**](CommerceCheckout.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="commerceCheckoutStart"></a>
# **commerceCheckoutStart**
> CommerceCheckout commerceCheckoutStart(commerceCheckoutStartRequest)

Makes the temporary order of the basket with the buyer&#39;s account and address, and the shop&#39;s confirm step (shipping, discounts): nothing is charged.

Optional: part of the feature set commerce; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = CommerceApi()
val commerceCheckoutStartRequest : CommerceCheckoutStartRequest =  // CommerceCheckoutStartRequest | 
try {
    val result : CommerceCheckout = apiInstance.commerceCheckoutStart(commerceCheckoutStartRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling CommerceApi#commerceCheckoutStart")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling CommerceApi#commerceCheckoutStart")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **commerceCheckoutStartRequest** | [**CommerceCheckoutStartRequest**](CommerceCheckoutStartRequest.md)|  | |

### Return type

[**CommerceCheckout**](CommerceCheckout.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="commerceOrder"></a>
# **commerceOrder**
> CommerceOrderDetail commerceOrder(orderId, ifNoneMatch)

One of the requester&#39;s orders with its lines, extra items and status history.

Optional: part of the feature set commerce; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = CommerceApi()
val orderId : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : CommerceOrderDetail = apiInstance.commerceOrder(orderId, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling CommerceApi#commerceOrder")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling CommerceApi#commerceOrder")
    e.printStackTrace()
}
```

### Parameters
| **orderId** | **kotlin.Int**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**CommerceOrderDetail**](CommerceOrderDetail.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="commerceOrders"></a>
# **commerceOrders**
> CommerceOrders commerceOrders(limit, offset, ifNoneMatch)

The requester&#39;s orders, newest first (archived ones too).

Optional: part of the feature set commerce; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = CommerceApi()
val limit : kotlin.Int = 56 // kotlin.Int | 
val offset : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : CommerceOrders = apiInstance.commerceOrders(limit, offset, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling CommerceApi#commerceOrders")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling CommerceApi#commerceOrders")
    e.printStackTrace()
}
```

### Parameters
| **limit** | **kotlin.Int**|  | [optional] [default to 25] |
| **offset** | **kotlin.Int**|  | [optional] [default to 0] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**CommerceOrders**](CommerceOrders.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="commerceProduct"></a>
# **commerceProduct**
> CommerceProductDetail commerceProduct(nodeId, currency, ifNoneMatch)

One product with its price, fields and the options a buyer chooses.

Optional: part of the feature set commerce; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = CommerceApi()
val nodeId : kotlin.Int = 56 // kotlin.Int | 
val currency : kotlin.String = currency_example // kotlin.String | Also the price in this currency (ISO 4217), by the currency table.
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : CommerceProductDetail = apiInstance.commerceProduct(nodeId, currency, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling CommerceApi#commerceProduct")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling CommerceApi#commerceProduct")
    e.printStackTrace()
}
```

### Parameters
| **nodeId** | **kotlin.Int**|  | |
| **currency** | **kotlin.String**| Also the price in this currency (ISO 4217), by the currency table. | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**CommerceProductDetail**](CommerceProductDetail.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="commerceProducts"></a>
# **commerceProducts**
> CommerceProducts commerceProducts(parentNodeId, q, sort, currency, limit, offset, ifNoneMatch)

Products below a node (all products by default), by name or newest first, or by words in name, number and description.

Optional: part of the feature set commerce; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = CommerceApi()
val parentNodeId : kotlin.Int = 56 // kotlin.Int | 
val q : kotlin.String = q_example // kotlin.String | 
val sort : kotlin.String = sort_example // kotlin.String | 
val currency : kotlin.String = currency_example // kotlin.String | Also the price in this currency (ISO 4217), by the currency table.
val limit : kotlin.Int = 56 // kotlin.Int | 
val offset : kotlin.Int = 56 // kotlin.Int | 
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : CommerceProducts = apiInstance.commerceProducts(parentNodeId, q, sort, currency, limit, offset, ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling CommerceApi#commerceProducts")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling CommerceApi#commerceProducts")
    e.printStackTrace()
}
```

### Parameters
| **parentNodeId** | **kotlin.Int**|  | [optional] [default to 1] |
| **q** | **kotlin.String**|  | [optional] |
| **sort** | **kotlin.String**|  | [optional] [default to Sort.NAME] [enum: name, published] |
| **currency** | **kotlin.String**| Also the price in this currency (ISO 4217), by the currency table. | [optional] |
| **limit** | **kotlin.Int**|  | [optional] [default to 25] |
| **offset** | **kotlin.Int**|  | [optional] [default to 0] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**CommerceProducts**](CommerceProducts.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="commerceWishlistAdd"></a>
# **commerceWishlistAdd**
> CommerceWishlist commerceWishlistAdd(commerceWishlistAddRequest)

Puts a product on the wish list (once).

Optional: part of the feature set commerce; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = CommerceApi()
val commerceWishlistAddRequest : CommerceWishlistAddRequest =  // CommerceWishlistAddRequest | 
try {
    val result : CommerceWishlist = apiInstance.commerceWishlistAdd(commerceWishlistAddRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling CommerceApi#commerceWishlistAdd")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling CommerceApi#commerceWishlistAdd")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **commerceWishlistAddRequest** | [**CommerceWishlistAddRequest**](CommerceWishlistAddRequest.md)|  | |

### Return type

[**CommerceWishlist**](CommerceWishlist.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, application/problem+json

<a id="commerceWishlistGet"></a>
# **commerceWishlistGet**
> CommerceWishlist commerceWishlistGet(ifNoneMatch)

The requester&#39;s wish list with the products&#39; prices now.

Optional: part of the feature set commerce; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = CommerceApi()
val ifNoneMatch : kotlin.String = ifNoneMatch_example // kotlin.String | The ETag of an answer the client has: 304 when it is still current.
try {
    val result : CommerceWishlist = apiInstance.commerceWishlistGet(ifNoneMatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling CommerceApi#commerceWishlistGet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling CommerceApi#commerceWishlistGet")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ifNoneMatch** | **kotlin.String**| The ETag of an answer the client has: 304 when it is still current. | [optional] |

### Return type

[**CommerceWishlist**](CommerceWishlist.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

<a id="commerceWishlistRemove"></a>
# **commerceWishlistRemove**
> CommerceWishlist commerceWishlistRemove(itemId)

Takes an item off the wish list.

Optional: part of the feature set commerce; a site that has not switched it on (rest.ini [ApiOperationSettings] EnabledSetList[]) answers 404.

### Example
```kotlin
// Import classes:
//import earth.exponential.client.infrastructure.*
//import earth.exponential.client.models.*

val apiInstance = CommerceApi()
val itemId : kotlin.Int = 56 // kotlin.Int | 
try {
    val result : CommerceWishlist = apiInstance.commerceWishlistRemove(itemId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling CommerceApi#commerceWishlistRemove")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling CommerceApi#commerceWishlistRemove")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **itemId** | **kotlin.Int**|  | |

### Return type

[**CommerceWishlist**](CommerceWishlist.md)

### Authorization


Configure bearer:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, application/problem+json

