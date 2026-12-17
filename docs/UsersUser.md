
# UsersUser

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int** | The content object id of the account. |  |
| **login** | **kotlin.String** |  |  |
| **email** | **kotlin.String** | Only for a requester who may assign roles (role/assign); null otherwise. |  |
| **name** | **kotlin.String** |  |  |
| **states** | [**inline**](#kotlin.collections.List&lt;States&gt;) | The most pressing first; active when none applies. |  |
| **enabled** | **kotlin.Boolean** |  |  |
| **unactivated** | **kotlin.Boolean** | Disabled and still waiting for its activation. |  |
| **locked** | **kotlin.Boolean** | More failed sign-ins than [UserSettings] MaxNumberOfFailedLogin allows. |  |
| **failedLoginAttempts** | **kotlin.Int** |  |  |
| **loginCount** | **kotlin.Int** |  |  |
| **lastLogin** | **kotlin.String** | The last sign-in or the last request after a longer pause; null: never. |  |
| **idleDays** | **kotlin.Int** | Whole days since lastLogin; null: never. |  |
| **&#x60;object&#x60;** | [**inline**](#&#x60;Object&#x60;) | The state of the account&#39;s content object. |  |
| **mainNodeId** | **kotlin.Int** |  |  |
| **groups** | [**kotlin.collections.List&lt;UsersGroupRef&gt;**](UsersGroupRef.md) | The parents of its locations. |  |
| **roles** | **kotlin.collections.List&lt;kotlin.String&gt;** | The names of the roles assigned to it or to a group above it. |  |
| **sharedLogin** | **kotlin.Int** | How many listed accounts have this login, in any case (1: only this one). |  |
| **sharedEmail** | **kotlin.Int** | How many listed accounts have this address (1: only this one); null without role/assign. |  |
| **maxLogin** | **kotlin.Int** | Simultaneous sign-ins allowed; null: no limit. |  |
| **created** | **kotlin.String** |  |  |
| **modified** | **kotlin.String** |  |  |
| **roleAssignments** | [**kotlin.collections.List&lt;UsersRoleAssignment&gt;**](UsersRoleAssignment.md) |  |  |
| **fields** | [**kotlin.collections.List&lt;UsersField&gt;**](UsersField.md) |  |  |


<a id="kotlin.collections.List<States>"></a>
## Enum: states
| Name | Value |
| ---- | ----- |
| states | active, disabled, unactivated, locked, no_object, draft_only, no_location, never |


<a id="`Object`"></a>
## Enum: object
| Name | Value |
| ---- | ----- |
| &#x60;object&#x60; | published, draft, none |



