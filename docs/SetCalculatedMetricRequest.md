

# SetCalculatedMetricRequest

Create (omit `id`; `machine`, `name`, `formula` and `components` required) or update (with `id`; omitted fields are preserved) a calculated metric on `line`. 

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**line** | [**Line**](Line.md) |  |  |
|**id** | **UUID** |  |  [optional] |
|**machine** | [**SetCalculatedMetricRequestMachine**](SetCalculatedMetricRequestMachine.md) |  |  [optional] |
|**name** | **String** |  |  [optional] |
|**displayName** | **String** |  |  [optional] |
|**description** | **String** |  |  [optional] |
|**visible** | **Boolean** | Defaults to false on create. |  [optional] |
|**useDeltasum** | **Boolean** | Defaults to false on create. |  [optional] |
|**unitId** | **Integer** | A unit id, as listed by Oden&#39;s units. |  [optional] |
|**displayDecimals** | **Integer** |  |  [optional] |
|**formula** | **String** |  |  [optional] |
|**components** | [**List&lt;SetCalculatedMetricRequestComponentsInner&gt;**](SetCalculatedMetricRequestComponentsInner.md) |  |  [optional] |



