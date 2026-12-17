
# CollaborationItemDetail

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int** |  |  |
| **type** | **kotlin.String** |  |  |
| **typeName** | **kotlin.String** |  |  |
| **state** | [**inline**](#State) |  |  |
| **title** | **kotlin.String** |  |  |
| **objectId** | **kotlin.Int** |  |  |
| **version** | **kotlin.Int** |  |  |
| **authorId** | **kotlin.Int** |  |  |
| **authorName** | **kotlin.String** | The name of the user who started the item. |  |
| **isCreator** | **kotlin.Boolean** |  |  |
| **isApprover** | **kotlin.Boolean** |  |  |
| **unread** | **kotlin.Boolean** | Not opened since it changed, or messages of others not read. |  |
| **unreadMessages** | **kotlin.Int** |  |  |
| **messageCount** | **kotlin.Int** |  |  |
| **groupId** | **kotlin.Int** | The requester&#39;s group the item is filed in (0: none). |  |
| **groupTitle** | **kotlin.String** |  |  |
| **created** | **kotlin.String** | ISO 8601. |  |
| **modified** | **kotlin.String** | ISO 8601. |  |
| **isParticipant** | **kotlin.Boolean** | false: a filter of collaboration/item/access let the requester in. |  |
| **participants** | [**kotlin.collections.List&lt;CollaborationParticipant&gt;**](CollaborationParticipant.md) |  |  |
| **messages** | [**kotlin.collections.List&lt;CollaborationMessage&gt;**](CollaborationMessage.md) | Oldest first. |  |
| **messageTotal** | **kotlin.Int** |  |  |
| **messageOffset** | **kotlin.Int** |  |  |


<a id="State"></a>
## Enum: state
| Name | Value |
| ---- | ----- |
| state | waiting, approved, denied, open, closed |



