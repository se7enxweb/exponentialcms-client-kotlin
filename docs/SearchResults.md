
# SearchResults

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **query** | **kotlin.String** |  |  |
| **total** | **kotlin.Int** |  |  |
| **offset** | **kotlin.Int** |  |  |
| **limit** | **kotlin.Int** |  |  |
| **engine** | **kotlin.String** | kernel (the built-in engine) or solr (ezfind). |  |
| **hits** | [**kotlin.collections.List&lt;SearchHit&gt;**](SearchHit.md) |  |  |
| **facets** | [**kotlin.collections.List&lt;SearchFacet&gt;**](SearchFacet.md) |  |  |
| **facetsExact** | **kotlin.Boolean** | false when the kernel engine counted only the first FacetScanLimit hits. |  |



