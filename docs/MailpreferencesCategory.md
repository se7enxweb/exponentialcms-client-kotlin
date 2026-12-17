
# MailpreferencesCategory

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **identifier** | **kotlin.String** |  |  |
| **name** | **kotlin.String** |  |  |
| **description** | **kotlin.String** |  |  |
| **essential** | **kotlin.Boolean** | Always on (security, orders ...). |  |
| **state** | [**inline**](#State) | pending: a double opt-in waits for its confirmation mail. |  |
| **frequency** | **kotlin.String** |  |  |
| **frequencies** | [**inline**](#kotlin.collections.List&lt;Frequencies&gt;) |  |  |
| **doubleOptIn** | **kotlin.Boolean** |  |  |


<a id="State"></a>
## Enum: state
| Name | Value |
| ---- | ----- |
| state | on, off, pending |


<a id="kotlin.collections.List<Frequencies>"></a>
## Enum: frequencies
| Name | Value |
| ---- | ----- |
| frequencies | immediate, daily, weekly |



