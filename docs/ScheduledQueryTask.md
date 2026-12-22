

# ScheduledQueryTask

One scheduled execution of a scheduled query.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **UUID** |  |  [optional] [readonly] |
|**scheduledQueryId** | **UUID** |  |  [optional] [readonly] |
|**status** | **ScheduledQueryTaskStatus** |  |  [optional] |
|**timestamp** | **OffsetDateTime** | The scheduled time the execution covers. |  [optional] [readonly] |
|**metadata** | **String** | Execution details as recorded by Turbine; for a failed task, the error. |  [optional] [readonly] |
|**retries** | **Integer** |  |  [optional] [readonly] |



