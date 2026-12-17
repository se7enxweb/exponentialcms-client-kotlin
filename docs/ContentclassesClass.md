
# ContentclassesClass

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int** |  |  |
| **identifier** | **kotlin.String** |  |  |
| **remoteId** | **kotlin.String** |  |  |
| **name** | **kotlin.String** |  |  |
| **names** | **kotlin.collections.Map&lt;kotlin.String, kotlin.String&gt;** | Language code &#x3D;&gt; text; only the languages that have one. |  |
| **description** | **kotlin.String** |  |  |
| **descriptions** | **kotlin.collections.Map&lt;kotlin.String, kotlin.String&gt;** | Language code &#x3D;&gt; text; only the languages that have one. |  |
| **groups** | [**kotlin.collections.List&lt;ContentclassesGroupRef&gt;**](ContentclassesGroupRef.md) |  |  |
| **container** | **kotlin.Boolean** |  |  |
| **alwaysAvailable** | **kotlin.Boolean** |  |  |
| **initialLanguage** | **kotlin.String** |  |  |
| **objectNamePattern** | **kotlin.String** | As stored, e.g. &lt;short_title|title&gt;. |  |
| **urlAliasPattern** | **kotlin.String** | As stored; empty: the object name pattern. |  |
| **sortField** | [**inline**](#SortField) | The default sort of the children of a new node; null: a number this installation does not know. |  |
| **sortOrder** | [**inline**](#SortOrder) |  |  |
| **objectCount** | **kotlin.Int** |  |  |
| **inApi** | **kotlin.Boolean** |  |  |
| **creatorId** | **kotlin.Int** |  |  |
| **modifierId** | **kotlin.Int** |  |  |
| **created** | **kotlin.String** |  |  |
| **modified** | **kotlin.String** |  |  |
| **draft** | [**ContentclassesDraft**](ContentclassesDraft.md) |  |  |
| **attributes** | [**kotlin.collections.List&lt;ContentclassesAttribute&gt;**](ContentclassesAttribute.md) |  |  |


<a id="SortField"></a>
## Enum: sortField
| Name | Value |
| ---- | ----- |
| sortField | path, published, modified, section, depth, class_identifier, class_name, priority, name, modified_subnode, node_id, contentobject_id, is_invisible,  |


<a id="SortOrder"></a>
## Enum: sortOrder
| Name | Value |
| ---- | ----- |
| sortOrder | asc, desc |



