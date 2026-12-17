
# MigrationRun

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.String** |  |  |
| **state** | **kotlin.String** |  |  |
| **startedAt** | **kotlin.String** |  |  |
| **finishedAt** | **kotlin.String** |  |  |
| **runBy** | **kotlin.String** | Who ran it: cli or web, and the system user. |  |
| **environment** | **kotlin.String** |  |  |
| **captionBefore** | **kotlin.String** | The caption taken before the run. |  |
| **captionAfter** | **kotlin.String** |  |  |
| **commitId** | **kotlin.String** |  |  |
| **tagName** | **kotlin.String** |  |  |
| **pushState** | **kotlin.String** |  |  |
| **message** | **kotlin.String** |  |  |
| **migrations** | [**kotlin.collections.List&lt;MigrationRunEntry&gt;**](MigrationRunEntry.md) | The migrations the run wrote (only when one run is asked for: migrationRun). |  |



