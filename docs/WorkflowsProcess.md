
# WorkflowsProcess

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int** |  |  |
| **status** | [**WorkflowsStatus**](WorkflowsStatus.md) |  |  |
| **contentId** | **kotlin.Int** |  |  |
| **version** | **kotlin.Int** |  |  |
| **contentName** | **kotlin.String** | null: the content is gone or the requester may not read it. |  |
| **contentExists** | **kotlin.Boolean** |  |  |
| **userId** | **kotlin.Int** |  |  |
| **userName** | **kotlin.String** |  |  |
| **workflowId** | **kotlin.Int** |  |  |
| **workflowName** | **kotlin.String** |  |  |
| **step** | [**WorkflowsStep**](WorkflowsStep.md) |  |  |
| **created** | **kotlin.String** |  |  |
| **modified** | **kotlin.String** |  |  |
| **stuck** | **kotlin.Boolean** | Not ended and idle for more than a day. |  |
| **approvalItemId** | **kotlin.Int** | The collaboration item of an approval it waits in. |  |
| **waitingFor** | **kotlin.String** |  |  |



