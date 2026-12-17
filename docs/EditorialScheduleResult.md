
# EditorialScheduleResult

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **objectId** | **kotlin.Int** |  |  |
| **version** | **kotlin.Int** |  |  |
| **publishAt** | **kotlin.String** | The publish date the draft carries now (ISO 8601). |  |
| **takeDownAt** | **kotlin.String** | The take-down date the draft carries now. |  |
| **deferred** | **kotlin.Boolean** | Publishing waits for the publish date. |  |
| **status** | [**inline**](#Status) | draft: not published (publish false); pending: waiting for the date or an approval. |  |


<a id="Status"></a>
## Enum: status
| Name | Value |
| ---- | ----- |
| status | draft, published, pending, cancelled |



