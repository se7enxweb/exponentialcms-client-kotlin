
# BulkContentJobPlan

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **type** | **kotlin.String** |  |  |
| **description** | **kotlin.String** |  |  |
| **nodes** | **kotlin.Int** | The nodes the operation touches. |  |
| **defaultMode** | [**inline**](#DefaultMode) | What the admin would do ([ContentJobSettings] SynchronousLimit); the API always runs a job. |  |
| **nowAllowed** | **kotlin.Boolean** |  |  |
| **locks** | [**kotlin.collections.List&lt;BulkContentJobLock&gt;**](BulkContentJobLock.md) |  |  |
| **lockedBy** | **kotlin.String** | The job that holds one of the locks now: the job would be refused. |  |
| **params** | [**kotlinx.serialization.json.JsonElement**](.md) | Free form: the parameters or result of the job type. |  |


<a id="DefaultMode"></a>
## Enum: defaultMode
| Name | Value |
| ---- | ----- |
| defaultMode | now, job |



