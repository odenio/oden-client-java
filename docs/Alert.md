

# Alert

A threshold alert and its subscribers.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **UUID** |  |  [optional] |
|**kind** | **AlertKind** |  |  [optional] |
|**name** | **String** |  |  [optional] |
|**description** | **String** |  |  [optional] |
|**active** | **Boolean** | False when the alert is disabled and does not fire. |  [optional] |
|**category** | [**StateCategory**](StateCategory.md) |  |  [optional] |
|**reasonName** | **String** | State-duration alerts only. The state reason the alert is narrowed to, if any. |  [optional] |
|**metricGroup** | [**MetricGroup**](MetricGroup.md) |  |  [optional] |
|**bound** | **AlertBound** |  |  [optional] |
|**scale** | **Double** | Target alerts only. Multiplies the target limit. |  [optional] |
|**offset** | **Double** | Target alerts only. Added to the scaled target limit. |  [optional] |
|**durationSeconds** | **Integer** | How long the condition must hold before the alert fires. |  [optional] |
|**lines** | [**List&lt;Line&gt;**](Line.md) | The lines the alert watches. Omitted for state-duration alerts, except in the response that creates one, because the platform cannot list their lines yet.  |  [optional] |
|**subscriptions** | [**List&lt;AlertSubscription&gt;**](AlertSubscription.md) |  |  [optional] |



