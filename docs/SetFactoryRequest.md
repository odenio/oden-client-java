

# SetFactoryRequest

Create (omit `id`; `name` and `timezone` required; Oden admins only) or update (with `id`; omitted fields are preserved) a factory. 

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **UUID** |  |  [optional] |
|**organizationId** | **UUID** | Create only, Oden admins: the organization to create the factory in. Defaults to your own. On update it must match the factory&#39;s organization.  |  [optional] |
|**name** | **String** |  |  [optional] |
|**secondaryName** | **String** |  |  [optional] |
|**timezone** | **String** | IANA time zone, e.g. America/New_York |  [optional] |
|**visible** | **Boolean** |  |  [optional] |



