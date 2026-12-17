
# OperationsOperation

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.String** |  |  |
| **set** | **kotlin.String** |  |  |
| **kind** | [**inline**](#Kind) |  |  |
| **method** | [**inline**](#Method) |  |  |
| **path** | **kotlin.String** | Below /api/content/v1. |  |
| **graphqlField** | **kotlin.String** | The root field of the GraphQL API: Query.&lt;name&gt; or Mutation.&lt;name&gt;. |  |
| **summary** | **kotlin.String** |  |  |
| **scope** | **kotlin.String** | The API key scope it needs. |  |
| **deprecated** | **kotlin.String** | Why it is deprecated; null when it is not. |  |
| **events** | **kotlin.collections.List&lt;kotlin.String&gt;** |  |  |


<a id="Kind"></a>
## Enum: kind
| Name | Value |
| ---- | ----- |
| kind | query, mutation |


<a id="Method"></a>
## Enum: method
| Name | Value |
| ---- | ----- |
| method | GET, POST, PUT, PATCH, DELETE |



