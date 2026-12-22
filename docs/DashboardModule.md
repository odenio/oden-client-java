

# DashboardModule

An OQL (v2) dashboard module.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **UUID** |  |  |
|**dashboardId** | **UUID** |  |  |
|**name** | **String** |  |  |
|**description** | **String** |  |  [optional] |
|**statement** | **String** | The module&#39;s OQL. |  |
|**visualization** | **String** | Visualization type, e.g. &#x60;table&#x60;, &#x60;line_chart&#x60;, &#x60;bar&#x60;. |  |
|**row** | **Integer** |  |  |
|**col** | **Integer** | 0-based column. |  |
|**numColumns** | **Integer** | Columns the module spans. |  |
|**options** | **Object** | Visualization options (any JSON value, usually an object). |  [optional] |
|**question** | **String** | Oden-admin only. |  [optional] |
|**interpretation** | **String** | Oden-admin only. |  [optional] |



