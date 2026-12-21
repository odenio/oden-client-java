

# SetPerformanceTargetRequest

A target for a product on a line's performance metric group. The metric group is found from the line, so it is not part of the input. 

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**line** | [**Line**](Line.md) |  |  |
|**product** | [**Product**](Product.md) |  |  |
|**targetValue** | **Double** | The target rate. Required; a request without it is rejected with 400. |  [optional] |
|**lsl** | **Double** | Lower specification limit. Defaults to 90% of &#x60;target_value&#x60;. |  [optional] |
|**usl** | **Double** | Upper specification limit. Defaults to 110% of &#x60;target_value&#x60;. |  [optional] |



