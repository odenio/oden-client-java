

# OQLMacro

An OQL macro: a named, parameterized OQL expansion owned by an organization, or global (no organization) and shared by every organization. 

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **UUID** | The macro id; Page Builder components reference it as &#x60;datasetId&#x60;. |  [optional] |
|**name** | **String** | The macro&#39;s call signature, e.g. &#x60;line_oee($line_id, $start, $end)&#x60;. |  [optional] |
|**expansion** | **String** | The OQL body, with &#x60;$variable&#x60; placeholders. |  [optional] |
|**description** | **String** |  |  [optional] |
|**variables** | **Object** | Variable definitions (a JSON object), when set. |  [optional] |
|**returns** | **Object** | Return column schema (JSON), when set. Its presence makes the macro a Page Builder dataset. |  [optional] |
|**updateFrequency** | **Object** | Polling interval configuration (JSON), when set. |  [optional] |
|**isDataset** | **Boolean** | True when the macro has a &#x60;returns&#x60; schema. |  [optional] [readonly] |
|**global** | **Boolean** | True for Oden&#39;s global macros, which have no organization and are shared by all organizations. |  [optional] |
|**forgeEnabled** | **Boolean** |  |  [optional] |
|**revision** | **Long** | The current revision number; every update increments it. |  [optional] [readonly] |
|**createdAt** | **OffsetDateTime** |  |  [optional] [readonly] |
|**updatedAt** | **OffsetDateTime** |  |  [optional] [readonly] |
|**updatedBy** | **String** | Username of whoever wrote the current revision, when known. |  [optional] [readonly] |



