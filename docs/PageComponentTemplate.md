

# PageComponentTemplate

A reusable component subtree. Create by omitting `id` (`name` and `config` required); update with `id`, where omitted fields are preserved. 

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **UUID** |  |  [optional] |
|**name** | **String** |  |  [optional] |
|**description** | **String** |  |  [optional] |
|**global** | **Boolean** | True for Oden&#39;s templates shared with every organization. Set on create (Oden admins only); cannot be changed on update. |  [optional] |
|**config** | **Object** | The template body, a JSON object, normally &#x60;{\&quot;root_id\&quot;, \&quot;components\&quot;}&#x60;. |  [optional] |
|**revision** | **Long** |  |  [optional] [readonly] |
|**updatedAt** | **OffsetDateTime** |  |  [optional] [readonly] |
|**updatedBy** | **String** |  |  [optional] [readonly] |



