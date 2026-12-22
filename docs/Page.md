

# Page

A Page Builder page, as one revision. Searches return metadata only (no `variables`, `config` or `components`). 

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **UUID** |  |  [optional] [readonly] |
|**name** | **String** |  |  [optional] |
|**description** | **String** |  |  [optional] |
|**urlSlug** | **String** |  |  [optional] |
|**enabled** | **Boolean** |  |  [optional] |
|**labels** | [**List&lt;SetPageRequestLabelsInner&gt;**](SetPageRequestLabelsInner.md) |  |  [optional] |
|**revision** | **Long** |  |  [optional] [readonly] |
|**status** | **PageRevisionStatus** |  |  [optional] |
|**updatedAt** | **OffsetDateTime** | When this revision was written. |  [optional] [readonly] |
|**updatedBy** | **String** | Username of whoever wrote this revision. |  [optional] [readonly] |
|**variables** | **Object** | Page variables (a JSON object), e.g. the line a page is scoped to. Null when unset. |  [optional] |
|**config** | **Object** | Page-level settings (a JSON object), e.g. &#x60;{\&quot;canvas\&quot;:{\&quot;width\&quot;:1920,\&quot;height\&quot;:1080,\&quot;fontBase\&quot;:16}}&#x60;. Null when unset. |  [optional] |
|**components** | [**List&lt;PageComponent&gt;**](PageComponent.md) |  |  [optional] |



