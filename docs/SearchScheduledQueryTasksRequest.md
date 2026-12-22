

# SearchScheduledQueryTasksRequest

Filters for a scheduled query task search.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**scheduledQuery** | [**SearchUnmappedTagsRequestDevicesInner**](SearchUnmappedTagsRequestDevicesInner.md) |  |  [optional] |
|**start** | **OffsetDateTime** |  |  |
|**end** | **OffsetDateTime** | Exclusive; at most 24 hours after &#x60;start&#x60;. |  |
|**status** | **List&lt;ScheduledQueryTaskStatus&gt;** | Defaults to &#x60;[failed]&#x60;. |  [optional] |



