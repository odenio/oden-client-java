

# UpdateStateReasonsRequest

Change the existing reason `name` under `category` on every line in `lines`. At least one of `new_name` and `active` is required. 

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**lines** | [**List&lt;Line&gt;**](Line.md) |  |  |
|**category** | [**StateCategory**](StateCategory.md) |  |  |
|**name** | **String** | The reason&#39;s current name. |  |
|**newName** | **String** | Rename the reason to this. |  [optional] |
|**active** | **Boolean** | Activate (true) or deactivate (false) the reason. Omit to keep each line&#39;s current value. |  [optional] |



