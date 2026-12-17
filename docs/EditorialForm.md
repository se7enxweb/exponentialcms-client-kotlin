
# EditorialForm

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **objectId** | **kotlin.Int** |  |  |
| **version** | **kotlin.Int** |  |  |
| **language** | **kotlin.String** |  |  |
| **languageName** | **kotlin.String** | The language&#39;s international name, as the form&#39;s language line shows it. |  |
| **initialLanguage** | **kotlin.String** |  |  |
| **objectName** | **kotlin.String** |  |  |
| **classIdentifier** | **kotlin.String** |  |  |
| **className** | **kotlin.String** |  |  |
| **classDescription** | **kotlin.String** |  |  |
| **categories** | [**EditorialFormCategories**](EditorialFormCategories.md) |  |  |
| **additionalTemplates** | **kotlin.collections.List&lt;kotlin.String&gt;** | content.ini [EditSettings] AdditionalTemplates: the templates the form includes before its fields. |  |
| **formToken** | **kotlin.String** | The session&#39;s form token (ezxform_token), null without the form token extension. |  |
| **redirectAfter** | **kotlin.String** | The session&#39;s LastAccessesURI: where the kernel goes after publish or discard. |  |
| **fields** | [**kotlin.collections.List&lt;EditorialFormField&gt;**](EditorialFormField.md) |  |  |
| **page** | [**EditorialFormPage**](EditorialFormPage.md) |  |  |



