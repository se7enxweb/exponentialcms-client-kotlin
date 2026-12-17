
# ExportPdfJob

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.String** |  |  |
| **state** | [**inline**](#State) |  |  |
| **nodeId** | **kotlin.Int** |  |  |
| **tree** | **kotlin.Boolean** |  |  |
| **mine** | **kotlin.Boolean** |  |  |
| **created** | **kotlin.String** | ISO 8601. |  |
| **finished** | **kotlin.String** |  |  |
| **done** | **kotlin.Int** |  |  |
| **total** | **kotlin.Int** |  |  |
| **percent** | **kotlin.Int** |  |  |
| **error** | **kotlin.String** |  |  |
| **bytes** | **kotlin.Int** | The size of the PDF once it is done. |  |


<a id="State"></a>
## Enum: state
| Name | Value |
| ---- | ----- |
| state | queued, running, done, failed, cancelled |



