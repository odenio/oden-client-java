

# ScheduledQuery

A scheduled OQL query (Turbine query, detector) and its configuration. As a `set` body: omit `id` to create, include it to update (omitted fields are preserved); send at most one of `query` and `macro_id`. 

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **UUID** |  |  [optional] |
|**label** | **String** |  |  [optional] |
|**enabled** | **Boolean** |  |  [optional] |
|**taskType** | [**TaskTypeEnum**](#TaskTypeEnum) | What a scheduled query does with its result: - &#x60;create_custom_interval&#x60;: starts and ends custom intervals as lines breach - &#x60;create_run_interval&#x60;: starts and ends runs - &#x60;create_custom_interval_bulk&#x60;: writes every returned row as an interval  |  [optional] |
|**schedule** | **String** | Run cadence as a duration, e.g. &#x60;60s&#x60;. |  [optional] |
|**query** | **String** | Inline OQL. Null when the scheduled query runs a macro. |  [optional] |
|**macroId** | **UUID** | The OQL macro run instead of &#x60;query&#x60;. Null when &#x60;query&#x60; is set. |  [optional] |
|**variables** | **Map&lt;String, String&gt;** | Static &#x60;$name&#x60; substitutions applied before execution. |  [optional] |
|**defaultValue** | **String** |  |  [optional] |
|**intervalType** | [**IntervalType**](IntervalType.md) |  |  [optional] |
|**created** | **OffsetDateTime** |  |  [optional] [readonly] |
|**updated** | **OffsetDateTime** |  |  [optional] [readonly] |



## Enum: TaskTypeEnum

| Name | Value |
|---- | -----|
| ScheduledQueryTaskTypeCreateCustomInterval | &quot;create_custom_interval&quot; |
| ScheduledQueryTaskTypeCreateRunInterval | &quot;create_run_interval&quot; |
| ScheduledQueryTaskTypeCreateCustomIntervalBulk | &quot;create_custom_interval_bulk&quot; |



