
# CommerceCheckout

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **status** | [**inline**](#Status) | review: the temporary order waits for confirm; placed: the order is complete; payment: a payment gateway takes over; cancelled: the checkout stopped. |  |
| **orderId** | **kotlin.Int** |  |  |
| **account** | [**CommerceAccount**](CommerceAccount.md) |  |  |
| **lines** | [**kotlin.collections.List&lt;CommerceLine&gt;**](CommerceLine.md) |  |  |
| **orderItems** | [**kotlin.collections.List&lt;CommerceOrderItem&gt;**](CommerceOrderItem.md) |  |  |
| **totalIncVat** | [**java.math.BigDecimal**](java.math.BigDecimal.md) |  |  |
| **totalExVat** | [**java.math.BigDecimal**](java.math.BigDecimal.md) |  |  |
| **currency** | **kotlin.String** |  |  |
| **redirectUrl** | **kotlin.String** | Where the buyer pays, when the gateway gives one. |  |
| **message** | **kotlin.String** |  |  |


<a id="Status"></a>
## Enum: status
| Name | Value |
| ---- | ----- |
| status | review, placed, payment, cancelled |



