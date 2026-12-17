
# AccountApiKey

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int** |  |  |
| **name** | **kotlin.String** |  |  |
| **prefix** | **kotlin.String** | The visible start of the token (expk_ and the key id), not secret. |  |
| **scopes** | **kotlin.collections.List&lt;kotlin.String&gt;** |  |  |
| **siteAccesses** | **kotlin.collections.List&lt;kotlin.String&gt;** |  |  |
| **status** | [**inline**](#Status) |  |  |
| **created** | **kotlin.String** |  |  |
| **expires** | **kotlin.String** |  |  |
| **lastUsed** | **kotlin.String** |  |  |


<a id="Status"></a>
## Enum: status
| Name | Value |
| ---- | ----- |
| status | active, expired, revoked |



