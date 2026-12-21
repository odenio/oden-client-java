

# SetMetricsRequestMetricsInner

One metric to create or update. With `id`, updates that metric; without it, `machine` and `name` are required and an existing metric with that name on that machine is updated, otherwise one is created. 

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **UUID** |  |  [optional] |
|**name** | **String** | The tag name (the key the device sends). Required on create; cannot be changed. |  [optional] |
|**displayName** | **String** | Defaults to &#x60;name&#x60; on create. |  [optional] |
|**machine** | [**SetCalculatedMetricRequestMachine**](SetCalculatedMetricRequestMachine.md) |  |  [optional] |
|**unit** | **String** | A unit name such as &#x60;kilogram&#x60; or &#x60;Celsius&#x60;; &#x60;\&quot;\&quot;&#x60; clears the unit. |  [optional] |
|**visible** | **Boolean** | Defaults to true on create. |  [optional] |
|**useDeltasum** | **Boolean** | Defaults to false on create. |  [optional] |
|**displayDecimals** | **Integer** |  |  [optional] |
|**disabled** | **Boolean** | Defaults to false on create. |  [optional] |
|**type** | **MetricType** |  |  [optional] |
|**protocolConfig** | **Map&lt;String, Object&gt;** | The device-specific tag configuration. Replaces the whole current config when given. |  [optional] |



