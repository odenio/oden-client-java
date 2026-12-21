

# MetricGroupLabel

One label on a metric group.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**name** | [**NameEnum**](#NameEnum) | What a metric group means for a line. The common ones: &#x60;PERFORMANCE&#x60; (line speed), &#x60;PRODUCTION&#x60; (output count), &#x60;QUALITY&#x60;, &#x60;CYCLE_TIME&#x60;, &#x60;UPTIME&#x60;, &#x60;PROCESS&#x60; (a process variable), &#x60;SET_POINT&#x60;, &#x60;CONTROLLABLE&#x60;, &#x60;MATERIAL&#x60;, &#x60;COST&#x60;.  |  |
|**priority** | **Integer** | Lower wins when several of a line&#39;s groups carry the label. Required for COST, COST_TARGET, CYCLE_TIME, MATERIAL, PERFORMANCE, PRODUCTION and QUALITY.  |  [optional] |



## Enum: NameEnum

| Name | Value |
|---- | -----|
| LabelControllable | &quot;CONTROLLABLE&quot; |
| LabelCost | &quot;COST&quot; |
| LabelCostTarget | &quot;COST_TARGET&quot; |
| LabelCycleTime | &quot;CYCLE_TIME&quot; |
| LabelFaultCode | &quot;FAULT_CODE&quot; |
| LabelMaterial | &quot;MATERIAL&quot; |
| LabelPerformance | &quot;PERFORMANCE&quot; |
| LabelPPOProcessMetric | &quot;PPO_PROCESS_METRIC&quot; |
| LabelPrediction | &quot;PREDICTION&quot; |
| LabelPredictiveQualityInput | &quot;PREDICTIVE_QUALITY_INPUT&quot; |
| LabelProcess | &quot;PROCESS&quot; |
| LabelProduction | &quot;PRODUCTION&quot; |
| LabelQuality | &quot;QUALITY&quot; |
| LabelRCAExclude | &quot;RCA_EXCLUDE&quot; |
| LabelRecSysInput | &quot;REC_SYS_INPUT&quot; |
| LabelSetPoint | &quot;SET_POINT&quot; |
| LabelStability | &quot;STABILITY&quot; |
| LabelUptime | &quot;UPTIME&quot; |



