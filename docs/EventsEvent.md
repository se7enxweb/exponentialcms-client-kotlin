
# EventsEvent

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **position** | **kotlin.String** | The cursor after this event. |  |
| **id** | **kotlin.String** |  |  |
| **event** | **kotlin.String** |  |  |
| **time** | **kotlin.String** |  |  |
| **objectId** | **kotlin.Int** |  |  |
| **remoteId** | **kotlin.String** |  |  |
| **version** | **kotlin.Int** |  |  |
| **classIdentifier** | **kotlin.String** |  |  |
| **name** | **kotlin.String** |  |  |
| **language** | **kotlin.String** |  |  |
| **languages** | **kotlin.collections.List&lt;kotlin.String&gt;** |  |  |
| **nodeIds** | **kotlin.collections.List&lt;kotlin.Int&gt;** |  |  |
| **mainNodeId** | **kotlin.Int** |  |  |
| **parentNodeIds** | **kotlin.collections.List&lt;kotlin.Int&gt;** |  |  |
| **oldParentNodeId** | **kotlin.Int** |  |  |
| **newParentNodeId** | **kotlin.Int** |  |  |
| **mutation** | **kotlin.String** |  |  |
| **migration** | **kotlin.String** | The migration that made the change. |  |
| **objectIds** | **kotlin.collections.List&lt;kotlin.Int&gt;** | The objects of a migration&#39;s summary event. |  |
| **purgeTags** | **kotlin.collections.List&lt;kotlin.String&gt;** | The cache tags the event may have made stale. |  |
| **&#x60;data&#x60;** | [**kotlinx.serialization.json.JsonElement**](.md) | The declared fields of an event of a package kind, or of a cache clear. |  [optional] |



