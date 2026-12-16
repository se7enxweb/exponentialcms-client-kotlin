
# RichTextLink

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **urlId** | **kotlin.Int** | The url_id of the link: an entry of the table of external addresses. |  |
| **url** | **kotlin.String** | The external address as stored, as data: http, https, mailto, tel or relative; null for any other scheme and for //host. Link with href. |  |
| **nodeId** | **kotlin.Int** | The node the link names (node_id), or the node of the content the reader may read. |  |
| **objectId** | **kotlin.Int** | The content object the link names (object_id), or the one of the node the reader may read. |  |
| **nodeRemoteId** | **kotlin.String** | The remote id of the node (as stored, or of the node the reader may read). |  |
| **objectRemoteId** | **kotlin.String** | The remote id of the content object (as stored, or of the content the reader may read). |  |
| **href** | **kotlin.String** | The address the site links to; null when the reader may not read the content, it does not exist, or the address is unsafe. |  |
| **anchor** | **kotlin.String** | The anchor of the link (anchor_name), already added to href after a #. |  |



