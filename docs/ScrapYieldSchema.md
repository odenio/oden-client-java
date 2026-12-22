

# ScrapYieldSchema

Scrap yield schema represents a factory's scrap/yield data ingestion configuration. The json paths are top-level keys of a scrap/yield record's `raw_data`. 

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **UUID** |  |  [optional] |
|**factory** | [**Factory**](Factory.md) |  |  [optional] |
|**scrapJsonPath** | **String** | Top-level raw_data key holding the scrap amount. |  [optional] |
|**scrapConversionFactor** | **Double** |  |  [optional] |
|**scrapUnit** | [**Unit**](Unit.md) |  |  [optional] |
|**yieldJsonPath** | **String** | Top-level raw_data key holding the yield amount. |  [optional] |
|**yieldConversionFactor** | **Double** |  |  [optional] |
|**yieldUnit** | [**Unit**](Unit.md) |  |  [optional] |
|**scrapCodeJsonPath** | **String** | Top-level raw_data key holding the scrap code; empty when unused. |  [optional] |



