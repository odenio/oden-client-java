

# SetMachineRequest

Create (omit `id`; `name` and `device` required) or update (with `id`; omitted fields are preserved) a machine on `line`. 

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **UUID** |  |  [optional] |
|**line** | [**Line**](Line.md) |  |  |
|**name** | **String** |  |  [optional] |
|**device** | [**Device**](Device.md) |  |  [optional] |



