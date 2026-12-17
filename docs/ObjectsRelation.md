
# ObjectsRelation

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **objectId** | **kotlin.Int** |  |  |
| **mainNodeId** | **kotlin.Int** |  |  |
| **name** | **kotlin.String** |  |  |
| **classIdentifier** | **kotlin.String** |  |  |
| **direction** | [**inline**](#Direction) | out: this object relates to it; in: it relates to this object. |  |
| **kinds** | [**inline**](#kotlin.collections.List&lt;Kinds&gt;) |  |  |
| **attribute** | **kotlin.String** | The attribute of an attribute relation (on the relating object). |  |


<a id="Direction"></a>
## Enum: direction
| Name | Value |
| ---- | ----- |
| direction | out, in |


<a id="kotlin.collections.List<Kinds>"></a>
## Enum: kinds
| Name | Value |
| ---- | ----- |
| kinds | common, embed, link, attribute |



