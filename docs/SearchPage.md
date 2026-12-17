
# SearchPage

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **requested** | **kotlin.Boolean** | A search was asked for (false: the empty page). |  |
| **engine** | **kotlin.String** | kernel (the built-in engine) or ezfind. |  |
| **text** | **kotlin.String** |  |  |
| **textShortened** | **kotlin.Boolean** |  |  |
| **failed** | **kotlin.Boolean** | The engine could not run the search. |  |
| **total** | **kotlin.Int** |  |  |
| **offset** | **kotlin.Int** |  |  |
| **limit** | **kotlin.Int** | Hits per page. |  |
| **sort** | **kotlin.String** | The sort order in effect (name_asc, modified_desc, ...). |  |
| **sorts** | **kotlin.collections.List&lt;kotlin.String&gt;** | The sort orders the engine offers, in the order of the filter bar. |  |
| **hasFilters** | **kotlin.Boolean** |  |  |
| **query** | **kotlin.String** | This search as view parameters without the page: the suffix of the pager&#39;s addresses. |  |
| **chips** | [**kotlin.collections.List&lt;SearchPageLink&gt;**](SearchPageLink.md) | The active filters, each linking to the search without it. |  |
| **spellcheck** | [**SearchPageLink**](SearchPageLink.md) |  |  |
| **subtrees** | **kotlin.collections.List&lt;kotlin.Int&gt;** | The node ids the search is limited to by the request. |  |
| **classGroups** | [**kotlin.collections.List&lt;SearchPageClassGroup&gt;**](SearchPageClassGroup.md) | The content type filter as the site&#39;s search page offers it ([SiteSearchSuggestSettings] ExcludeClasses, IncludeClasses; classes without hits left out where the engine counts them). |  |
| **hits** | [**kotlin.collections.List&lt;SearchPageHit&gt;**](SearchPageHit.md) |  |  |



