
# CachePurge

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **dryRun** | **kotlin.Boolean** |  |  |
| **all** | **kotlin.Boolean** |  |  |
| **tags** | **kotlin.collections.List&lt;kotlin.String&gt;** |  |  |
| **http** | [**inline**](#Http) | What the HTTP cache purged (off: it is switched off). |  |
| **responses** | [**inline**](#Responses) | The response cache is expired as a whole when a purge names any tag. |  |


<a id="Http"></a>
## Enum: http
| Name | Value |
| ---- | ----- |
| http | tags, all, none, off |


<a id="Responses"></a>
## Enum: responses
| Name | Value |
| ---- | ----- |
| responses | expired, none |



