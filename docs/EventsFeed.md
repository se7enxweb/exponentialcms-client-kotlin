
# EventsFeed

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **events** | [**kotlin.collections.List&lt;EventsEvent&gt;**](EventsEvent.md) |  |  |
| **position** | **kotlin.String** | Where the next request starts (after&#x3D;). |  |
| **lost** | **kotlin.Boolean** | The cursor was older than the journal files kept: events between were lost. |  |
| **more** | **kotlin.Boolean** | More events wait after position: ask again at once. |  |



