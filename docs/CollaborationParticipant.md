
# CollaborationParticipant

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int** | The user id, or the user group&#39;s object id. |  |
| **type** | [**inline**](#Type) |  |  |
| **role** | [**inline**](#Role) |  |  |
| **name** | **kotlin.String** | The user&#39;s or group&#39;s name; null when it is gone. |  |
| **isMe** | **kotlin.Boolean** |  |  |


<a id="Type"></a>
## Enum: type
| Name | Value |
| ---- | ----- |
| type | user, group, custom |


<a id="Role"></a>
## Enum: role
| Name | Value |
| ---- | ----- |
| role | standard, observer, owner, approver, author, custom |



