

# CalculatedMetric

A calculated metric: `formula` evaluated over `components`, each bound to a metric on a machine of the same line. 

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **UUID** |  |  [optional] |
|**numericId** | **Integer** |  |  [optional] [readonly] |
|**name** | **String** |  |  [optional] |
|**displayName** | **String** |  |  [optional] |
|**description** | **String** |  |  [optional] |
|**visible** | **Boolean** |  |  [optional] |
|**useDeltasum** | **Boolean** |  |  [optional] |
|**unitId** | **Integer** |  |  [optional] |
|**displayDecimals** | **Integer** |  |  [optional] |
|**formula** | **String** |  |  [optional] |
|**machine** | [**SetCalculatedMetricRequestMachine**](SetCalculatedMetricRequestMachine.md) |  |  [optional] |
|**line** | [**Line**](Line.md) |  |  [optional] |
|**components** | [**List&lt;SetCalculatedMetricRequestComponentsInner&gt;**](SetCalculatedMetricRequestComponentsInner.md) |  |  [optional] |



