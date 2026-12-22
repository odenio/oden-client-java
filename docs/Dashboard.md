

# Dashboard

A dashboard and, from `get_dashboard`, its OQL modules.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **UUID** |  |  |
|**versionId** | **UUID** |  |  [optional] [readonly] |
|**name** | **String** |  |  |
|**description** | **String** |  |  [optional] |
|**numColumns** | **Integer** | Number of layout columns modules are placed in. |  |
|**_private** | **Boolean** | A private dashboard is only listed for its creator. |  |
|**creator** | **String** | Username of the creator. |  [optional] [readonly] |
|**organizationId** | **UUID** |  |  [readonly] |
|**variables** | [**List&lt;DashboardVariable&gt;**](DashboardVariable.md) |  |  [optional] |
|**usergroups** | [**List&lt;DashboardUsergroupsInner&gt;**](DashboardUsergroupsInner.md) | Teams the dashboard is shared with. Returned by &#x60;search_dashboards&#x60;, &#x60;create_dashboard&#x60; and &#x60;update_dashboard&#x60;.  |  [optional] |
|**modules** | [**List&lt;DashboardModule&gt;**](DashboardModule.md) |  |  [optional] |



