

# SetPageRequest

Create (omit `id`; `name` and `url_slug` required) or save a new revision (with `id`) of a page. On update, omitted fields are preserved, but `components`, when sent, replaces the whole component tree. 

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **UUID** |  |  [optional] |
|**name** | **String** |  |  [optional] |
|**description** | **String** | Send an empty string to clear. |  [optional] |
|**urlSlug** | **String** | The page&#39;s URL path segment, unique within your organization. |  [optional] |
|**enabled** | **Boolean** |  |  [optional] |
|**labels** | [**List&lt;SetPageRequestLabelsInner&gt;**](SetPageRequestLabelsInner.md) | Replaces the page&#39;s labels. Send an empty list to clear. |  [optional] |
|**variables** | **Object** | Page variables (a JSON object). Replaces the current value. |  [optional] |
|**config** | **Object** | Page-level settings (a JSON object). Replaces the current value. |  [optional] |
|**components** | [**List&lt;SetPageRequestComponentsInner&gt;**](SetPageRequestComponentsInner.md) | The whole component tree. Omit to keep the current tree. |  [optional] |
|**asDraft** | **Boolean** | Save as an unpublished draft (update only). |  [optional] |
|**expectedRevision** | **Long** | Refuse the write with 409 unless the page&#39;s latest revision is this number (update only). |  [optional] |



