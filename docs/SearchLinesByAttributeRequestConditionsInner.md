

# SearchLinesByAttributeRequestConditionsInner

One attribute condition a line must satisfy.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**attributeType** | [**AttributeType**](AttributeType.md) |  |  |
|**value** | **String** |  |  |
|**operator** | [**OperatorEnum**](#OperatorEnum) | &#x60;equal&#x60;: the line carries the value. &#x60;not_equal&#x60;: it does not. |  [optional] |



## Enum: OperatorEnum

| Name | Value |
|---- | -----|
| LineAttributeOperatorEqual | &quot;equal&quot; |
| LineAttributeOperatorNotEqual | &quot;not_equal&quot; |



