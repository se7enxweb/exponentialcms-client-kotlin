
# OperationProblem

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **type** | **kotlin.String** |  |  |
| **title** | **kotlin.String** |  |  |
| **status** | **kotlin.Int** |  |  |
| **code** | [**inline**](#Code) |  |  |
| **detail** | **kotlin.String** |  |  [optional] |
| **requestId** | **kotlin.String** |  |  [optional] |
| **errors** | [**kotlin.collections.List&lt;OperationProblemErrorsInner&gt;**](OperationProblemErrorsInner.md) | With code invalid (and some others): what failed, as sentences or as field and message. |  [optional] |
| **currentVersion** | **kotlin.Int** | With code conflict of a publish with expectedVersion: the version published now. |  [optional] |


<a id="Code"></a>
## Enum: code
| Name | Value |
| ---- | ----- |
| code | alert_limit, alias_taken, already_submitted, bad_request, basket_empty, basket_gone, basket_token_invalid, basket_token_required, checkout_running, closed, conflict, contract_violation, disabled, duplicate_title, empty, empty_title, exists, forbidden, form_token, group_not_found, ini_endpoint, insufficient_scope, internal, invalid, invalid_language, invalid_placeholder, last_language, locked, main_group, main_language, no_checkout, no_handler, no_messages, not_a_channel, not_a_draft, not_acceptable, not_api_submittable, not_cancelled, not_found, not_stored, not_written, original_location_gone, parent_not_found, rate_limited, recipient_only, refused, required_channel, secret_not_stored, sign_in_required, too_deep, too_long, too_many_groups, unauthorized, unavailable, unknown_field, unknown_type, use_content_job, wildcard_exists |



