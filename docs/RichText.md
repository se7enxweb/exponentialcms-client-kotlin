
# RichText

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **html** | **kotlin.String** | Rendered HTML, as the site shows it. |  |
| **text** | **kotlin.String** | Plain text. |  |
| **xml** | **kotlin.String** | The stored XML. |  |
| **links** | [**kotlin.collections.List&lt;RichTextLink&gt;**](RichTextLink.md) | Every link of the stored XML, in the order of the document, with the address the site links to (resolved with the reader&#39;s rights; at most 500 links are resolved, the others have href null). The same as RichText.links in GraphQL. |  |
| **customTags** | [**kotlin.collections.List&lt;RichTextCustomTag&gt;**](RichTextCustomTag.md) | The custom tags of the stored XML as data, in the order of the document. The same as RichText.customTags in GraphQL. |  |



