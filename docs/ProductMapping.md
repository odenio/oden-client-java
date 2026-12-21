

# ProductMapping

An entity representing a product/line mapping. Mappings are simple 1:1 relationships, and as such cannot be modified, only created (`product_mapping/set`) or removed (`product_mapping/delete`). 

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**product** | [**Product**](Product.md) |  |  [optional] |
|**line** | [**Line**](Line.md) |  |  [optional] |
|**match** | **Match** |  |  [optional] |



