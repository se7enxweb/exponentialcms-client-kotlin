
# WebhooksDelivery

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **time** | **kotlin.String** | ISO 8601. |  |
| **delivery** | **kotlin.String** | The delivery id (X-Exponential-Delivery), the same on every attempt. |  |
| **endpoint** | **kotlin.String** |  |  |
| **event** | **kotlin.String** |  |  |
| **eventId** | **kotlin.String** |  |  |
| **objectId** | **kotlin.Int** |  |  |
| **attempt** | **kotlin.Int** |  |  |
| **status** | **kotlin.Int** | The HTTP status of the receiver; 0 when none answered. |  |
| **ms** | **kotlin.Int** |  |  |
| **result** | [**inline**](#Result) |  |  |
| **error** | **kotlin.String** |  |  |


<a id="Result"></a>
## Enum: result
| Name | Value |
| ---- | ----- |
| result | sent, retry, gave-up |



