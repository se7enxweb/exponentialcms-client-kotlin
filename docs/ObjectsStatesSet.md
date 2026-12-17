
# ObjectsStatesSet

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **objectId** | **kotlin.Int** |  |  |
| **status** | [**inline**](#Status) | done; waiting: a workflow of the operation holds it (approval, a later time); cancelled: a workflow refused it. |  |
| **items** | [**kotlin.collections.List&lt;ObjectsState&gt;**](ObjectsState.md) | The states after the change. |  |


<a id="Status"></a>
## Enum: status
| Name | Value |
| ---- | ----- |
| status | done, waiting, cancelled |



