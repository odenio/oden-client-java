

# Product

An entity representing a product

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **UUID** |  |  [optional] |
|**name** | **String** |  |  [optional] |
|**outputMultiplier** | **Long** | How many units of output one production cycle of this product yields (for example, 4 for a four-cavity mold). Used when counting output. Only read by &#x60;product/set&#x60;; ignored by search and delete.  |  [optional] |
|**match** | **Match** |  |  [optional] |



