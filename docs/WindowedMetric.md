

# WindowedMetric

A windowed metric (deprecated: read and delete only). Exactly one of `template_name` and `formula` is set. 

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **UUID** |  |  [optional] |
|**name** | **String** |  |  [optional] |
|**displayName** | **String** |  |  [optional] |
|**description** | **String** |  |  [optional] |
|**visible** | **Boolean** |  |  [optional] |
|**useDeltasum** | **Boolean** |  |  [optional] |
|**unitId** | **Integer** |  |  [optional] |
|**displayDecimals** | **Integer** |  |  [optional] |
|**windowSize** | **Integer** |  |  [optional] |
|**windowSlide** | **Integer** |  |  [optional] |
|**templateName** | **String** |  |  [optional] |
|**formula** | **String** | A JavaScript expression over the source metrics&#39; &#x60;var_name&#x60;s. |  [optional] |
|**revision** | **Integer** |  |  [optional] [readonly] |
|**machine** | [**SetCalculatedMetricRequestMachine**](SetCalculatedMetricRequestMachine.md) |  |  [optional] |
|**line** | [**Line**](Line.md) |  |  [optional] |
|**sourceMetrics** | [**List&lt;WindowedMetricSourceMetricsInner&gt;**](WindowedMetricSourceMetricsInner.md) |  |  [optional] |



