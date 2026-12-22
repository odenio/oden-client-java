

# SetActionSchemaRequest

Create (omit `id`; `name` required) or update (with `id`; omitted or null fields are preserved) an action schema. 

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **UUID** | The schema to update. Omit to create. |  [optional] |
|**name** | **String** | Schema name, unique within your organization. Required on create. |  [optional] |
|**inputs** | **Map&lt;String, Object&gt;** | Input declarations: key -&gt; &#x60;{\&quot;type\&quot;: \&quot;string\&quot; | \&quot;number\&quot; | \&quot;options\&quot;, \&quot;required\&quot;: &lt;bool&gt;}&#x60;.  |  [optional] |
|**formSchema** | **Map&lt;String, Object&gt;** | JSON Schema (draft-07) for the operator form. |  [optional] |
|**uiSchema** | **Map&lt;String, Object&gt;** | react-jsonschema-form UI schema. |  [optional] |
|**writeTemplate** | **Map&lt;String, Object&gt;** | What a submission writes, e.g. &#x60;{\&quot;Reason\&quot;: \&quot;{{formData.reason}}\&quot;, \&quot;At\&quot;: \&quot;{{now}}\&quot;}&#x60;. &#x60;{}&#x60; is spread mode.  |  [optional] |
|**expectedRevision** | **Long** | Update only: the revision you last read. The update is a 409 if the schema has changed since.  |  [optional] |



