
# WebhooksEndpoint

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **name** | **kotlin.String** |  |  |
| **url** | **kotlin.String** | Scheme, host and path; the query and user part are not shown. |  |
| **events** | **kotlin.collections.List&lt;kotlin.String&gt;** |  |  |
| **siteAccesses** | **kotlin.collections.List&lt;kotlin.String&gt;** |  |  |
| **classes** | **kotlin.collections.List&lt;kotlin.String&gt;** |  |  |
| **subtrees** | **kotlin.collections.List&lt;kotlin.Int&gt;** |  |  |
| **payload** | [**inline**](#Payload) |  |  |
| **delivery** | [**inline**](#Delivery) |  |  |
| **enabled** | **kotlin.Boolean** |  |  |
| **secretSet** | **kotlin.Boolean** | The signing secret is stored (Setup &gt; Secrets); never the secret. |  |
| **problem** | **kotlin.String** | Why the end point gets nothing; null when it works. |  |
| **warnings** | **kotlin.collections.List&lt;kotlin.String&gt;** |  |  |
| **waiting** | **kotlin.Int** |  |  |
| **failed** | **kotlin.Int** |  |  |
| **lastResult** | **kotlin.String** |  |  |
| **lastTime** | **kotlin.String** |  |  |
| **source** | [**inline**](#Source) | ini: set in graphql.ini; table: kept in the database (exp_webhook_endpoint). |  |
| **readOnly** | **kotlin.Boolean** | An end point of graphql.ini: webhooks.update and webhooks.delete refuse it (ini_endpoint); exp:graphql:webhooks --import moves it into the table. |  |


<a id="Payload"></a>
## Enum: payload
| Name | Value |
| ---- | ----- |
| payload | event, query |


<a id="Delivery"></a>
## Enum: delivery
| Name | Value |
| ---- | ----- |
| delivery | outbox, queue |


<a id="Source"></a>
## Enum: source
| Name | Value |
| ---- | ----- |
| source | ini, table |



