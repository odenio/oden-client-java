

# MetricGroup

An object representing a metric group; a grouping of like metrics across lines, factories.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**name** | **String** |  |  [optional] |
|**description** | **String** |  |  [optional] |
|**id** | **UUID** |  |  [optional] |
|**unitKindOfQuantity** | **String** |  |  [optional] |
|**labels** | [**List&lt;MetricGroupLabel&gt;**](MetricGroupLabel.md) | The group&#39;s labels. Returned by search and by the metric group write endpoints; ignored on input.  |  [optional] [readonly] |
|**match** | **Match** |  |  [optional] |



