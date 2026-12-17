
# ViewOverride

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **block** | **kotlin.String** | The block of override.ini (full_frontpage). |  |
| **source** | **kotlin.String** | The template it overrides (node/view/full.tpl). |  |
| **matchFile** | **kotlin.String** | MatchFile of the block, below override/templates (full/frontpage.tpl). |  |
| **file** | **kotlin.String** | The file found, from the installation root; null when no design has it. |  |
| **design** | **kotlin.String** | The design the file was found in (media, standard). |  |
| **conditions** | **kotlin.collections.Map&lt;kotlin.String, kotlin.String&gt;** | The Match[] conditions of the block ({\&quot;class_identifier\&quot;:\&quot;frontpage\&quot;}). |  |



