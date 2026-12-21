

# SetDeviceRequest

Create (omit `id`; `factory` and `display_name` required) or update (with `id`; omitted, empty or zero fields are preserved) a device. 

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **UUID** |  |  [optional] |
|**factory** | [**Factory**](Factory.md) |  |  [optional] |
|**displayName** | **String** |  |  [optional] |
|**edgeAddress** | **String** |  |  [optional] |
|**port** | **Long** |  |  [optional] |
|**batchSize** | **Long** |  |  [optional] |
|**customerSlug** | **String** | Create only. Defaults to the organization name. |  [optional] |
|**siteSlug** | **String** | Create only. Defaults to the factory name. |  [optional] |



