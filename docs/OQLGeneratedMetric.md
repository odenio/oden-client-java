

# OQLGeneratedMetric

An OQL-generated metric and its configuration. As a `set` body: omit `id` to create, include it to update (omitted fields are preserved). 

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **UUID** |  |  [optional] |
|**name** | **String** | The published metric name, &#x60;display_name&#x60; in snake_case. |  [optional] [readonly] |
|**displayName** | **String** |  |  [optional] |
|**description** | **String** |  |  [optional] |
|**label** | **String** |  |  [optional] |
|**enabled** | **Boolean** |  |  [optional] |
|**line** | [**Line**](Line.md) | The line of &#x60;machine_id&#x60;, where the metric is published. |  [optional] [readonly] |
|**machineId** | **UUID** |  |  [optional] |
|**macroId** | **UUID** |  |  [optional] |
|**variables** | **Map&lt;String, String&gt;** |  |  [optional] |
|**columnConfig** | **Map&lt;String, String&gt;** |  |  [optional] |
|**schedule** | **String** |  |  [optional] |
|**useDeltasum** | **Boolean** |  |  [optional] |
|**displayDecimals** | **Integer** |  |  [optional] |
|**unitId** | **Integer** |  |  [optional] |



