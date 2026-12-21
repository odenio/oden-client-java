

# SearchMetricsRequest

Filters for a metric search on one line. `line` is required; the other filters are combined with AND.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**line** | [**Line**](Line.md) |  |  |
|**id** | **UUID** |  |  [optional] |
|**name** | **String** | Exact tag name. |  [optional] |
|**displayName** | **String** | Exact display name. |  [optional] |
|**machine** | [**SetCalculatedMetricRequestMachine**](SetCalculatedMetricRequestMachine.md) |  |  [optional] |
|**metricGroup** | [**MetricGroup**](MetricGroup.md) |  |  [optional] |



