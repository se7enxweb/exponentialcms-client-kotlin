
# CommerceOrderDetail

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int** |  |  |
| **orderNr** | **kotlin.Int** |  |  |
| **created** | **kotlin.String** |  |  |
| **status** | **kotlin.String** |  |  |
| **statusModified** | **kotlin.String** |  |  |
| **archived** | **kotlin.Boolean** |  |  |
| **currency** | **kotlin.String** |  |  |
| **totalIncVat** | [**java.math.BigDecimal**](java.math.BigDecimal.md) |  |  |
| **totalExVat** | [**java.math.BigDecimal**](java.math.BigDecimal.md) |  |  |
| **lines** | [**kotlin.collections.List&lt;CommerceLine&gt;**](CommerceLine.md) |  |  |
| **orderItems** | [**kotlin.collections.List&lt;CommerceOrderItem&gt;**](CommerceOrderItem.md) |  |  |
| **history** | [**kotlin.collections.List&lt;CommerceStatusChange&gt;**](CommerceStatusChange.md) | The status changes, newest first. |  |



