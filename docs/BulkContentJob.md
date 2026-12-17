
# BulkContentJob

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.String** |  |  |
| **type** | **kotlin.String** |  |  |
| **state** | [**inline**](#State) |  |  |
| **description** | **kotlin.String** |  |  |
| **mine** | **kotlin.Boolean** |  |  |
| **userId** | **kotlin.Int** |  |  |
| **created** | **kotlin.String** | ISO 8601. |  |
| **started** | **kotlin.String** |  |  |
| **finished** | **kotlin.String** |  |  |
| **progress** | [**BulkContentJobProgress**](BulkContentJobProgress.md) |  |  |
| **error** | **kotlin.String** |  |  |
| **params** | [**kotlinx.serialization.json.JsonElement**](.md) | Free form: the parameters or result of the job type. |  |
| **result** | [**kotlinx.serialization.json.JsonElement**](.md) | Free form: the parameters or result of the job type. |  |
| **cancelRequested** | **kotlin.Boolean** |  |  |
| **canCancel** | **kotlin.Boolean** |  |  |
| **canResume** | **kotlin.Boolean** |  |  |


<a id="State"></a>
## Enum: state
| Name | Value |
| ---- | ----- |
| state | queued, running, done, failed, cancelled |



