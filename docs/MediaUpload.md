
# MediaUpload

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **uploadId** | **kotlin.String** |  |  |
| **state** | [**inline**](#State) |  |  |
| **contentId** | **kotlin.Int** |  |  |
| **version** | **kotlin.Int** |  |  |
| **attribute** | **kotlin.String** |  |  |
| **language** | **kotlin.String** |  |  |
| **name** | **kotlin.String** | The file name, without a path. |  |
| **type** | **kotlin.String** | The MIME type the client named. |  |
| **propertySize** | **kotlin.Int** | The most bytes the upload was signed for. |  |
| **bytes** | **kotlin.Int** | The bytes received; null before. |  |
| **sha256** | **kotlin.String** |  |  |
| **reason** | **kotlin.String** | Why the file was refused (UploadCheckList[], MaxUploadSize). |  |
| **expires** | **kotlin.String** |  |  |


<a id="State"></a>
## Enum: state
| Name | Value |
| ---- | ----- |
| state | signed, received, refused, committed |



