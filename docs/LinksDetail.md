
# LinksDetail

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int** |  |  |
| **url** | **kotlin.String** |  |  |
| **valid** | **kotlin.Boolean** | false: the link check (or an editor) found it broken. |  |
| **lastChecked** | **kotlin.String** | ISO 8601; null: never checked. |  |
| **modified** | **kotlin.String** | ISO 8601: the last change of the address or its state. |  |
| **usages** | [**kotlin.collections.List&lt;LinksUsage&gt;**](LinksUsage.md) | Published versions that link to it, of content the requester may read. |  |
| **hiddenUsages** | **kotlin.Int** | Uses in content the requester may not read. |  |



