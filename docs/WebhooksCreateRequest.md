
# WebhooksCreateRequest

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **name** | **kotlin.String** |  |  |
| **url** | **kotlin.String** | http:// or https:// with a host, no user or password. |  |
| **events** | **kotlin.collections.Set&lt;kotlin.String&gt;** | The events it wants (webhooks.eventKinds); none: every content event. |  [optional] |
| **siteAccesses** | **kotlin.collections.Set&lt;kotlin.String&gt;** | Only events of these siteaccesses; none: all. |  [optional] |
| **classes** | **kotlin.collections.Set&lt;kotlin.String&gt;** | Only events of these class identifiers; none: all but the excluded ones. |  [optional] |
| **subtrees** | **kotlin.collections.Set&lt;kotlin.Int&gt;** | Only events below these node ids. |  [optional] |
| **delivery** | [**inline**](#Delivery) |  |  [optional] |
| **enabled** | **kotlin.Boolean** |  |  [optional] |


<a id="Delivery"></a>
## Enum: delivery
| Name | Value |
| ---- | ----- |
| delivery | outbox, queue |



