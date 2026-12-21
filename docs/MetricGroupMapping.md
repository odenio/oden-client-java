

# MetricGroupMapping

A metric's membership in a metric group. In requests, give `metric_id` and `metric_group`; `line_id` and `changed` are returned by the mapping write endpoints. 

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**metricId** | **UUID** |  |  |
|**metricGroup** | [**MetricGroup**](MetricGroup.md) |  |  |
|**lineId** | **UUID** | The line the metric is on. |  [optional] [readonly] |
|**changed** | **Boolean** | False when the mapping was already in the requested state. |  [optional] [readonly] |



