

# Metric

A metric (tag) on a line.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **UUID** |  |  [optional] [readonly] |
|**name** | **String** | The tag name (the key the device sends). |  [optional] |
|**displayName** | **String** |  |  [optional] |
|**kind** | [**KindEnum**](#KindEnum) | How a metric is produced. Only &#x60;raw&#x60; metrics (tags read from a device) can be written through this API. |  [optional] [readonly] |
|**line** | [**Line**](Line.md) |  |  [optional] |
|**machine** | [**SetCalculatedMetricRequestMachine**](SetCalculatedMetricRequestMachine.md) |  |  [optional] |
|**deviceId** | **UUID** |  |  [optional] [readonly] |
|**unit** | [**Unit**](Unit.md) |  |  [optional] |
|**visible** | **Boolean** |  |  [optional] |
|**useDeltasum** | **Boolean** |  |  [optional] |
|**displayDecimals** | **Integer** |  |  [optional] |
|**disabled** | **Boolean** |  |  [optional] |
|**type** | **MetricType** |  |  [optional] |
|**protocolConfig** | **Map&lt;String, Object&gt;** | The device-specific tag configuration. Not set for non-raw metrics. |  [optional] |



## Enum: KindEnum

| Name | Value |
|---- | -----|
| MetricKindRaw | &quot;raw&quot; |
| MetricKindCalculated | &quot;calculated&quot; |
| MetricKindWindowed | &quot;windowed&quot; |
| MetricKindPredictive | &quot;predictive&quot; |
| MetricKindRecommendation | &quot;recommendation&quot; |
| MetricKindOQLGenerated | &quot;oql_generated&quot; |



