
# FormsDefinition

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **nodeId** | **kotlin.Int** |  |  |
| **objectId** | **kotlin.Int** |  |  |
| **name** | **kotlin.String** |  |  |
| **classIdentifier** | **kotlin.String** |  |  |
| **collectorType** | **kotlin.String** | collect.ini: feedback, poll, form ... |  |
| **anonymous** | **kotlin.Boolean** | Anonymous users may submit it. |  |
| **handling** | [**inline**](#Handling) | unique: one submission per user; overwrite: a new one replaces it. |  |
| **apiSubmittable** | **kotlin.Boolean** | false: a required field of the form is hidden by graphql.ini (HiddenFieldList[], HiddenDatatypeList[]), so the API cannot submit it; formsSubmit answers 409 not_api_submittable. |  |
| **fields** | [**kotlin.collections.List&lt;FormsField&gt;**](FormsField.md) |  |  |
| **schema** | [**kotlinx.serialization.json.JsonElement**](.md) | The JSON Schema (draft 2020-12) of the values of a submission. |  |


<a id="Handling"></a>
## Enum: handling
| Name | Value |
| ---- | ----- |
| handling | multiple, unique, overwrite |



