

# CloneDashboardRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**sourceDashboardId** | **UUID** |  |  |
|**name** | **String** |  |  |
|**description** | **String** | Copied from the source when omitted. |  [optional] |
|**_private** | **Boolean** |  |  [optional] |
|**numColumns** | **Integer** | Copied from the source when omitted. |  [optional] |
|**variables** | [**List&lt;DashboardVariable&gt;**](DashboardVariable.md) | Copied from the source when omitted. |  [optional] |
|**usergroupIds** | **List&lt;UUID&gt;** | User groups (teams) of your organization to attach. |  [optional] |
|**moduleNameReplacements** | **Map&lt;String, String&gt;** | New module names keyed by the exact source module name. |  [optional] |



