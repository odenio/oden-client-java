

# SearchLinesByAttributeRequest

Conditions on line attribute values.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**conditions** | [**List&lt;SearchLinesByAttributeRequestConditionsInner&gt;**](SearchLinesByAttributeRequestConditionsInner.md) |  |  |
|**combiner** | [**CombinerEnum**](#CombinerEnum) | &#x60;and&#x60;: every condition must hold. &#x60;or&#x60;: at least one must. |  [optional] |



## Enum: CombinerEnum

| Name | Value |
|---- | -----|
| LineAttributeCombinerAnd | &quot;and&quot; |
| LineAttributeCombinerOr | &quot;or&quot; |



