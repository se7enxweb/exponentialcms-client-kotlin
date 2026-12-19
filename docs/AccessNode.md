
# AccessNode

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **nodeId** | **kotlin.Int** | The node asked for. |  |
| **read** | **kotlin.Boolean** | Read it (content/read with its limitations). |  |
| **edit** | **kotlin.Boolean** | Edit its content (content/edit). |  |
| **remove** | **kotlin.Boolean** | Remove it (content/remove). |  |
| **hide** | **kotlin.Boolean** | Hide and reveal it (content/hide). |  |
| **move** | **kotlin.Boolean** | Move it away (content/move; where to is checked per target). |  |
| **addLocation** | **kotlin.Boolean** | Place its content at one more location. |  |
| **removeLocation** | **kotlin.Boolean** | Remove this location of its content. |  |
| **create** | **kotlin.Boolean** | Create something below it: true exactly when createClasses is not empty. |  |
| **createClasses** | **kotlin.collections.List&lt;kotlin.String&gt;** | The identifiers of the classes the requester may create below it (content/create with its class and parent class limitations); empty when none. |  |
| **editLanguages** | **kotlin.collections.List&lt;kotlin.String&gt;** | The locales of the translations of its content the requester may edit (eng-GB ...). |  |
| **createLanguages** | **kotlin.collections.List&lt;kotlin.String&gt;** | The locales the requester may add a translation of its content in. |  |
| **diff** | **kotlin.Boolean** | Compare the versions of its content (content/diff). |  |



