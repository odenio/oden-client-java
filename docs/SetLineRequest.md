

# SetLineRequest

Create (omit `id`; `name` and `factory` required) or update (with `id`; omitted fields are preserved) a line. 

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **UUID** |  |  [optional] |
|**name** | **String** |  |  [optional] |
|**secondaryName** | **String** |  |  [optional] |
|**factory** | [**Factory**](Factory.md) |  |  [optional] |
|**visible** | **Boolean** |  |  [optional] |
|**workflowRuns** | **WorkflowMode** |  |  [optional] |
|**workflowBatches** | **WorkflowMode** |  |  [optional] |
|**workflowStates** | **WorkflowMode** |  |  [optional] |



