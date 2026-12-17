
# ObjectsDraftRelations

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **objectId** | **kotlin.Int** |  |  |
| **version** | **kotlin.Int** |  |  |
| **changed** | **kotlin.collections.List&lt;kotlin.Int&gt;** | The ids added or removed. |  |
| **skipped** | **kotlin.collections.List&lt;kotlin.Int&gt;** | Ids left as they were: the object itself, a relation the draft has already (add), or one it does not have (remove). |  |
| **items** | [**kotlin.collections.List&lt;ObjectsRelation&gt;**](ObjectsRelation.md) | The draft&#39;s relations after the change (out), those the requester may read. |  |



