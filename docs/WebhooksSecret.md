
# WebhooksSecret

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **name** | **kotlin.String** |  |  |
| **secret** | **kotlin.String** | The new signing secret, shown this once and never again. |  |
| **graceUntil** | **kotlin.String** | ISO 8601: until then every delivery is signed with the old secret too (two sha256&#x3D; values); null: the old secret is gone now. |  |



