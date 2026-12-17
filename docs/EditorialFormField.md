
# EditorialFormField

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.Int** |  |  |
| **classAttributeId** | **kotlin.Int** |  |  |
| **identifier** | **kotlin.String** |  |  |
| **name** | **kotlin.String** | The class attribute&#39;s name in the site&#39;s locale. |  |
| **description** | **kotlin.String** |  |  |
| **datatype** | **kotlin.String** |  |  |
| **category** | **kotlin.String** | The class attribute&#39;s category (empty: the default one). |  |
| **required** | **kotlin.Boolean** |  |  |
| **informationCollector** | **kotlin.Boolean** |  |  |
| **canTranslate** | **kotlin.Boolean** |  |  |
| **groupedInput** | **kotlin.Boolean** | The datatype&#39;s edit template has several inputs (a fieldset with a legend). |  |
| **hidden** | **kotlin.Boolean** | graphql.ini hides the field: no value is answered, and a client leaves the form to the PHP design. |  |
| **dataText** | **kotlin.String** |  |  |
| **dataInt** | **kotlin.Int** |  |  |
| **dataFloat** | [**java.math.BigDecimal**](java.math.BigDecimal.md) |  |  |
| **account** | [**EditorialFormFieldAccount**](EditorialFormFieldAccount.md) |  |  |
| **settings** | [**EditorialFormFieldSettings**](EditorialFormFieldSettings.md) |  |  |
| **state** | [**kotlinx.serialization.json.JsonElement**](.md) | What the datatype&#39;s edit template reads beyond the stored columns (expApiFormFieldState); null: the datatype answers none. |  |



