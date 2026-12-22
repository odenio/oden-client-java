

# ActionSchemaRevision

One historical revision of an action schema.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **UUID** |  |  [optional] [readonly] |
|**revision** | **Long** |  |  [optional] [readonly] |
|**name** | **String** |  |  [optional] [readonly] |
|**inputs** | **Map&lt;String, Object&gt;** |  |  [optional] |
|**formSchema** | **Map&lt;String, Object&gt;** |  |  [optional] |
|**uiSchema** | **Map&lt;String, Object&gt;** |  |  [optional] |
|**writeTemplate** | **Map&lt;String, Object&gt;** |  |  [optional] |
|**validFrom** | **OffsetDateTime** | When this revision took effect. |  [optional] [readonly] |
|**validTo** | **OffsetDateTime** | When this revision was superseded or the schema deleted; absent on the current revision. |  [optional] [readonly] |
|**updatedBy** | **String** | Username of whoever wrote this revision, when known. |  [optional] [readonly] |



