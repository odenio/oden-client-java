

# AttributeType

A line attribute type of your organization: a name plus the values it allows (for example \"Process Type\" with values \"Extrusion\" and \"Molding\"). Wherever a request references an attribute type, identify it by `id` or exact `name`; `id` wins when both are sent. 

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **UUID** |  |  [optional] |
|**name** | **String** |  |  [optional] |
|**values** | **List&lt;String&gt;** | The values the type allows. On &#x60;set_attribute_type&#x60;, the complete new list. |  [optional] |
|**createdAt** | **OffsetDateTime** |  |  [optional] [readonly] |
|**updatedAt** | **OffsetDateTime** |  |  [optional] [readonly] |



