

# Device

A device: the data source in a factory that machines read tags from. When referenced from another entity, identify it by `id` or by `display_name`. 

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **UUID** |  |  [optional] |
|**displayName** | **String** |  |  [optional] |
|**factory** | [**Factory**](Factory.md) |  |  [optional] |
|**edgeAddress** | **String** |  |  [optional] |
|**port** | **Long** |  |  [optional] |
|**batchSize** | **Long** |  |  [optional] |
|**customerSlug** | **String** |  |  [optional] [readonly] |
|**siteSlug** | **String** |  |  [optional] [readonly] |



