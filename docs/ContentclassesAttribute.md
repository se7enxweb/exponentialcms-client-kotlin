
# ContentclassesAttribute

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int** |  |  |
| **identifier** | **kotlin.String** |  |  |
| **datatype** | **kotlin.String** |  |  |
| **name** | **kotlin.String** |  |  |
| **names** | **kotlin.collections.Map&lt;kotlin.String, kotlin.String&gt;** | Language code &#x3D;&gt; text; only the languages that have one. |  |
| **description** | **kotlin.String** |  |  |
| **descriptions** | **kotlin.collections.Map&lt;kotlin.String, kotlin.String&gt;** | Language code &#x3D;&gt; text; only the languages that have one. |  |
| **placement** | **kotlin.Int** | The order in the edit form. |  |
| **category** | **kotlin.String** | The edit form tab (content.ini [ClassAttributeSettings]); null: the default. |  |
| **required** | **kotlin.Boolean** |  |  |
| **searchable** | **kotlin.Boolean** |  |  |
| **translatable** | **kotlin.Boolean** |  |  |
| **informationCollector** | **kotlin.Boolean** |  |  |
| **inApi** | **kotlin.Boolean** | The content API serves the field (not in HiddenFieldList[] or HiddenDatatypeList[], the class in the API). |  |



