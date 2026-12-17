
# CommerceBasket

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **token** | **kotlin.String** | Only from commerce.basket.create for an anonymous client: send it back in the header X-Exponential-Basket. |  |
| **currency** | **kotlin.String** |  |  |
| **lines** | [**kotlin.collections.List&lt;CommerceLine&gt;**](CommerceLine.md) |  |  |
| **vat** | [**kotlin.collections.List&lt;CommerceVatGroup&gt;**](CommerceVatGroup.md) |  |  |
| **totals** | [**CommerceTotals**](CommerceTotals.md) |  |  |
| **vatKnown** | **kotlin.Boolean** | The VAT is known (a dynamic VAT needs the buyer&#39;s country). |  |
| **checkoutOrderId** | **kotlin.Int** | The temporary order of a running checkout. |  |



