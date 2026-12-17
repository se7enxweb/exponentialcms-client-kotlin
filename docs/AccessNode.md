
# AccessNode

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **nodeId** | **kotlin.Int** |  |  |
| **read** | **kotlin.Boolean** |  |  |
| **edit** | **kotlin.Boolean** |  |  |
| **remove** | **kotlin.Boolean** |  |  |
| **hide** | **kotlin.Boolean** |  |  |
| **move** | **kotlin.Boolean** | Move it away (where to is checked per target). |  |
| **addLocation** | **kotlin.Boolean** |  |  |
| **removeLocation** | **kotlin.Boolean** |  |  |
| **create** | **kotlin.Boolean** | Create something below it. |  |
| **createClasses** | **kotlin.collections.List&lt;kotlin.String&gt;** | The classes the requester may create below it (identifiers). |  |
| **editLanguages** | **kotlin.collections.List&lt;kotlin.String&gt;** | The languages of the content the requester may edit (locales). |  |
| **createLanguages** | **kotlin.collections.List&lt;kotlin.String&gt;** | The languages the requester may add a translation in. |  |
| **diff** | **kotlin.Boolean** | Compare its versions. |  |



