
# SeoResolution

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **path** | **kotlin.String** | The address asked for, normalized. |  |
| **kind** | [**inline**](#Kind) |  |  |
| **status** | **kotlin.Int** | The HTTP status the site answers: 200, 301, 302, 303, 307, 308, 403 or 404. |  |
| **location** | **kotlin.String** | redirect: the target, an address of the site (leading slash) or a full URL. |  |
| **nodeId** | **kotlin.Int** |  |  |
| **contentId** | **kotlin.Int** |  |  |
| **classIdentifier** | **kotlin.String** |  |  |
| **canonical** | **kotlin.String** | content: the main address of the location (leading slash). |  |
| **kernelError** | **kotlin.Int** | The kernel error the site shows for the address (eZError kernel numbers): 1 access denied (forbidden), 3 not available (no such location), 20 module not found (nothing at the address); null for every other answer. |  [optional] |


<a id="Kind"></a>
## Enum: kind
| Name | Value |
| ---- | ----- |
| kind | content, redirect, module, forbidden, notFound |



