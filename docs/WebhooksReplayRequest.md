
# WebhooksReplayRequest

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **delivery** | **kotlin.String** | One delivery (X-Exponential-Delivery). |  [optional] |
| **endpoint** | **kotlin.String** | With from and to: the deliveries of this end point. |  [optional] |
| **from** | **kotlin.String** | ISO 8601, inclusive. |  [optional] |
| **to** | **kotlin.String** | ISO 8601, inclusive; at most 7 days after from. |  [optional] |
| **result** | [**inline**](#Result) | Which deliveries of the range, by their last attempt. |  [optional] |


<a id="Result"></a>
## Enum: result
| Name | Value |
| ---- | ----- |
| result | gave-up, sent, any |



