

# ActionSchema

An org-level action schema: the form an operator fills in from a Page Builder `button` (which references it as `actionSchemaId`) and what a submission writes. 

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **UUID** | The schema id; Page Builder buttons reference it as &#x60;actionSchemaId&#x60;. |  [optional] |
|**name** | **String** |  |  [optional] |
|**organizationId** | **UUID** |  |  [optional] [readonly] |
|**inputs** | **Map&lt;String, Object&gt;** | Input declarations, key -&gt; &#x60;{type, required}&#x60;. |  [optional] |
|**formSchema** | **Map&lt;String, Object&gt;** | JSON Schema (draft-07) for the operator form. |  [optional] |
|**uiSchema** | **Map&lt;String, Object&gt;** | react-jsonschema-form UI schema. |  [optional] |
|**writeTemplate** | **Map&lt;String, Object&gt;** | What a submission writes; &#x60;{}&#x60; is spread mode. |  [optional] |
|**revision** | **Long** | The current revision number, from 0; every update increments it. |  [optional] [readonly] |
|**updatedAt** | **OffsetDateTime** | When the current revision was written. |  [optional] [readonly] |
|**updatedBy** | **String** | Username of whoever wrote the current revision, when known. |  [optional] [readonly] |



