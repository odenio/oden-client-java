

# SetAlertRequest

Create (omit `id`) or update (with `id`; omitted fields are kept) a threshold alert. `lines` and `subscriptions` only add. 

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **UUID** |  |  [optional] |
|**kind** | **AlertKind** |  |  [optional] |
|**name** | **String** |  |  [optional] |
|**description** | **String** |  |  [optional] |
|**active** | **Boolean** |  |  [optional] |
|**category** | [**StateCategory**](StateCategory.md) |  |  [optional] |
|**reasonName** | **String** | State-duration alerts only. Narrows the alert to one state reason; \&quot;\&quot; clears it. |  [optional] |
|**metricGroup** | [**MetricGroup**](MetricGroup.md) |  |  [optional] |
|**bound** | **AlertBound** |  |  [optional] |
|**scale** | **Double** |  |  [optional] |
|**offset** | **Double** |  |  [optional] |
|**durationSeconds** | **Integer** |  |  [optional] |
|**lines** | [**List&lt;Line&gt;**](Line.md) |  |  [optional] |
|**subscriptions** | [**SetAlertRequestSubscriptions**](SetAlertRequestSubscriptions.md) |  |  [optional] |



