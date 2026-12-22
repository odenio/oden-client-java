

# UpdateDashboardRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **UUID** |  |  |
|**name** | **String** |  |  [optional] |
|**description** | **String** | Send an empty string to clear. |  [optional] |
|**_private** | **Boolean** |  |  [optional] |
|**numColumns** | **Integer** |  |  [optional] |
|**variables** | [**List&lt;DashboardVariable&gt;**](DashboardVariable.md) |  |  [optional] |
|**usergroupIds** | **List&lt;UUID&gt;** | The complete new set of teams; omit to keep the current teams, send an empty list to detach them all.  |  [optional] |



