
# EditorialFormPage

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **locked** | **kotlin.Boolean** | Another user holds the edit lock (content.ini [EditLockSettings]): the page shows the lock instead of the form, so a client leaves it to the PHP design. |  |
| **blocks** | [**kotlin.collections.List&lt;EditorialFormPageBlocksInner&gt;**](EditorialFormPageBlocksInner.md) |  |  |
| **stylesheetFiles** | **kotlin.collections.List&lt;kotlin.String&gt;** | The design stylesheets the blocks require, in order. |  |
| **scriptFiles** | **kotlin.collections.List&lt;kotlin.String&gt;** | The design scripts the blocks require, in order. |  |
| **stylesheets** | **kotlin.collections.List&lt;kotlin.String&gt;** | stylesheetFiles packed: the addresses to link. |  |
| **scripts** | **kotlin.collections.List&lt;kotlin.String&gt;** | scriptFiles packed: the addresses to load. |  |



