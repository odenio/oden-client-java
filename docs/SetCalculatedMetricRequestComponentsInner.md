

# SetCalculatedMetricRequestComponentsInner

Binds one formula variable to a metric on a machine of the same line.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**variableName** | **String** | The variable as it appears in &#x60;formula&#x60;. |  |
|**metricName** | **String** | The name of the source metric on &#x60;machine&#x60;. |  |
|**machine** | [**SetCalculatedMetricRequestMachine**](SetCalculatedMetricRequestMachine.md) |  |  [optional] |
|**metricId** | **UUID** | The resolved source metric. Ignored on input. |  [optional] [readonly] |



