
# MigrationStatus

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **pending** | **kotlin.Int** | Migrations that wait to be applied. |  |
| **failed** | **kotlin.Int** |  |  |
| **orphans** | **kotlin.Int** | Records whose migration file is gone. |  |
| **total** | **kotlin.Int** |  |  |
| **ready** | **kotlin.Boolean** | The tables of the migrations exist. |  |
| **environment** | **kotlin.String** |  |  |
| **engine** | **kotlin.String** | The database engine: mysql, postgresql, sqlite, oracle, mongodb. |  |
| **lock** | **kotlin.String** | Who holds the lock of the installation (empty: nobody). |  |
| **warnings** | **kotlin.collections.List&lt;kotlin.String&gt;** |  |  |
| **errors** | **kotlin.collections.List&lt;kotlin.String&gt;** |  |  |



