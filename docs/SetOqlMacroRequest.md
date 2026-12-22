

# SetOqlMacroRequest

Create (omit `id`; `name` and `expansion` required) or update (with `id`; omitted fields are preserved) an OQL macro. 

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **UUID** | The macro to update. Omit to create. |  [optional] |
|**name** | **String** | The macro&#39;s call signature, e.g. &#x60;line_oee($line_id, $start, $end)&#x60;. Required on create. |  [optional] |
|**expansion** | **String** | The OQL body, with &#x60;$variable&#x60; placeholders. Required on create. |  [optional] |
|**description** | **String** | Human-readable description. On update, &#x60;\&quot;\&quot;&#x60; clears it. |  [optional] |
|**variables** | **Object** | Variable definitions, a JSON object. On update, &#x60;null&#x60; clears them. |  [optional] |
|**returns** | **Object** | Return column schema; setting it makes the macro usable as a Page Builder dataset, e.g. &#x60;[{\&quot;name\&quot;: \&quot;value\&quot;, \&quot;type\&quot;: \&quot;number\&quot;, \&quot;index\&quot;: 0}]&#x60;. On update, &#x60;null&#x60; clears it.  |  [optional] |
|**updateFrequency** | **Object** | Polling interval configuration, a JSON object. On update, &#x60;null&#x60; clears it. |  [optional] |
|**forgeEnabled** | **Boolean** | Whether Forge may use the macro. Oden admins only. |  [optional] |
|**global** | **Boolean** | Create only: true creates a global macro shared by every organization instead of one in your organization. Oden admins only. Ignored on update; a macro&#39;s owner never changes.  |  [optional] |



