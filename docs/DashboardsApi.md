# DashboardsApi

All URIs are relative to *https://api.oden.app*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**archiveDashboard**](DashboardsApi.md#archiveDashboard) | **POST** /v2/dashboard/archive | Archive a dashboard |
| [**cloneDashboard**](DashboardsApi.md#cloneDashboard) | **POST** /v2/dashboard/clone | Clone a dashboard into your organization |
| [**createDashboard**](DashboardsApi.md#createDashboard) | **POST** /v2/dashboard/create | Create an empty dashboard |
| [**createDashboardModule**](DashboardsApi.md#createDashboardModule) | **POST** /v2/dashboard_module/create | Add an OQL module to a dashboard |
| [**deleteDashboardModule**](DashboardsApi.md#deleteDashboardModule) | **POST** /v2/dashboard_module/delete | Delete an OQL dashboard module |
| [**executeDashboard**](DashboardsApi.md#executeDashboard) | **POST** /v2/dashboard/execute | Execute a dashboard |
| [**getDashboard**](DashboardsApi.md#getDashboard) | **POST** /v2/dashboard/get | Get a dashboard and its modules |
| [**searchDashboards**](DashboardsApi.md#searchDashboards) | **POST** /v2/dashboard/search | List the dashboards you can see |
| [**updateDashboard**](DashboardsApi.md#updateDashboard) | **POST** /v2/dashboard/update | Update a dashboard&#39;s settings |
| [**updateDashboardModule**](DashboardsApi.md#updateDashboardModule) | **POST** /v2/dashboard_module/update | Update an OQL dashboard module |


<a id="archiveDashboard"></a>
# **archiveDashboard**
> Dashboard archiveDashboard(searchUnmappedTagsRequestDevicesInner)

Archive a dashboard

Archives (deletes) a dashboard by &#x60;id&#x60; together with all its modules, and returns the dashboard as it was. Its history is kept. Archiving a dashboard that is already archived is reported as not found.  Requires an organization admin token. You can only archive a private dashboard if you created it. A dashboard of another organization is reported as not found. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.DashboardsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    DashboardsApi apiInstance = new DashboardsApi(defaultClient);
    SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner = new SearchUnmappedTagsRequestDevicesInner(); // SearchUnmappedTagsRequestDevicesInner | 
    try {
      Dashboard result = apiInstance.archiveDashboard(searchUnmappedTagsRequestDevicesInner);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling DashboardsApi#archiveDashboard");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
```

### Parameters

| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **searchUnmappedTagsRequestDevicesInner** | [**SearchUnmappedTagsRequestDevicesInner**](SearchUnmappedTagsRequestDevicesInner.md)|  | |

### Return type

[**Dashboard**](Dashboard.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The archived dashboard, without modules. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="cloneDashboard"></a>
# **cloneDashboard**
> Dashboard cloneDashboard(cloneDashboardRequest)

Clone a dashboard into your organization

Creates a new dashboard in your organization that copies every module (OQL and legacy) of &#x60;source_dashboard_id&#x60;. The source must be a dashboard you can read with &#x60;get_dashboard&#x60;. The copy always belongs to your organization and you are its creator. Each call creates a new dashboard; it is not idempotent.  Required: &#x60;source_dashboard_id&#x60;, &#x60;name&#x60;. Optional: - &#x60;num_columns&#x60; (1-3), &#x60;description&#x60;, &#x60;variables&#x60;: copied from the   source when omitted. - &#x60;private&#x60; (default false). - &#x60;usergroup_ids&#x60;: teams that can see the copy; each must be a user   group of your organization. - &#x60;module_name_replacements&#x60;: renames copied modules, keyed by the   exact source module name. Module OQL is copied unchanged.  Requires an organization admin token. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.DashboardsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    DashboardsApi apiInstance = new DashboardsApi(defaultClient);
    CloneDashboardRequest cloneDashboardRequest = new CloneDashboardRequest(); // CloneDashboardRequest | 
    try {
      Dashboard result = apiInstance.cloneDashboard(cloneDashboardRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling DashboardsApi#cloneDashboard");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
```

### Parameters

| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **cloneDashboardRequest** | [**CloneDashboardRequest**](CloneDashboardRequest.md)|  | |

### Return type

[**Dashboard**](Dashboard.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The new dashboard. Use &#x60;get_dashboard&#x60; to read its modules. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="createDashboard"></a>
# **createDashboard**
> Dashboard createDashboard(createDashboardRequest)

Create an empty dashboard

Creates a new dashboard with no modules in your organization, with you as its creator. Add modules with &#x60;create_dashboard_module&#x60;; to copy an existing dashboard use &#x60;clone_dashboard&#x60;. Each call creates a new dashboard; it is not idempotent.  Required: &#x60;name&#x60;. Optional: &#x60;description&#x60;, &#x60;private&#x60; (default false), &#x60;num_columns&#x60; (1-3, default 2), &#x60;variables&#x60;, and &#x60;usergroup_ids&#x60; (teams that can see it; each must be a user group of your organization).  Requires an organization admin token. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.DashboardsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    DashboardsApi apiInstance = new DashboardsApi(defaultClient);
    CreateDashboardRequest createDashboardRequest = new CreateDashboardRequest(); // CreateDashboardRequest | 
    try {
      Dashboard result = apiInstance.createDashboard(createDashboardRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling DashboardsApi#createDashboard");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
```

### Parameters

| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **createDashboardRequest** | [**CreateDashboardRequest**](CreateDashboardRequest.md)|  | |

### Return type

[**Dashboard**](Dashboard.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The created dashboard. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="createDashboardModule"></a>
# **createDashboardModule**
> DashboardModule createDashboardModule(createDashboardModuleRequest)

Add an OQL module to a dashboard

Adds a new OQL (v2) module to an existing dashboard. Each call creates a new module; it is not idempotent. Validate the OQL with &#x60;run_oql_query&#x60; first.  Required: &#x60;dashboard_id&#x60;, &#x60;name&#x60;, &#x60;statement&#x60;, &#x60;visualization&#x60;. Layout: &#x60;row&#x60; (default 0), &#x60;col&#x60; (0-based, default 0) and &#x60;num_columns&#x60; (default 1) must fit the dashboard&#39;s column count: &#x60;col &lt; dashboard.num_columns&#x60; and &#x60;col + num_columns &lt;&#x3D; dashboard.num_columns&#x60;. &#x60;options&#x60; is the visualization&#39;s options, as a JSON object or a JSON-encoded string.  Requires an organization admin token. You can only change a private dashboard if you created it. &#x60;question&#x60; and &#x60;interpretation&#x60; can only be set by Oden admins. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.DashboardsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    DashboardsApi apiInstance = new DashboardsApi(defaultClient);
    CreateDashboardModuleRequest createDashboardModuleRequest = new CreateDashboardModuleRequest(); // CreateDashboardModuleRequest | 
    try {
      DashboardModule result = apiInstance.createDashboardModule(createDashboardModuleRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling DashboardsApi#createDashboardModule");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
```

### Parameters

| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **createDashboardModuleRequest** | [**CreateDashboardModuleRequest**](CreateDashboardModuleRequest.md)|  | |

### Return type

[**DashboardModule**](DashboardModule.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The created module. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="deleteDashboardModule"></a>
# **deleteDashboardModule**
> DashboardModule deleteDashboardModule(searchUnmappedTagsRequestDevicesInner)

Delete an OQL dashboard module

Removes an OQL (v2) module from its dashboard by &#x60;id&#x60; and returns the module as it was. The module&#39;s history is kept. Deleting a module that is already deleted, or a legacy (v1) module, is reported as not found.  Requires an organization admin token. You can only change a private dashboard if you created it. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.DashboardsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    DashboardsApi apiInstance = new DashboardsApi(defaultClient);
    SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner = new SearchUnmappedTagsRequestDevicesInner(); // SearchUnmappedTagsRequestDevicesInner | 
    try {
      DashboardModule result = apiInstance.deleteDashboardModule(searchUnmappedTagsRequestDevicesInner);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling DashboardsApi#deleteDashboardModule");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
```

### Parameters

| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **searchUnmappedTagsRequestDevicesInner** | [**SearchUnmappedTagsRequestDevicesInner**](SearchUnmappedTagsRequestDevicesInner.md)|  | |

### Return type

[**DashboardModule**](DashboardModule.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The deleted module. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="executeDashboard"></a>
# **executeDashboard**
> List&lt;DashboardExecuteResult&gt; executeDashboard(dashboardExecuteRequest)

Execute a dashboard

Execute every module in a dashboard with shared time-range and filter overrides, returning the columns and rows produced by each module.  Modules execute in parallel and are reported in the dashboard&#39;s stored module order. Per-module failures (parse, dispatch) land in the &#x60;error&#x60; field of that module&#39;s result; siblings continue to run.  Known v1 limitations: - Template variables (&#x60;{var_name}&#x60; in stored OQL) are not substituted   server-side. Modules containing unsubstituted placeholders will   fail at parse time. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.DashboardsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    DashboardsApi apiInstance = new DashboardsApi(defaultClient);
    DashboardExecuteRequest dashboardExecuteRequest = new DashboardExecuteRequest(); // DashboardExecuteRequest | 
    try {
      List<DashboardExecuteResult> result = apiInstance.executeDashboard(dashboardExecuteRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling DashboardsApi#executeDashboard");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
```

### Parameters

| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **dashboardExecuteRequest** | [**DashboardExecuteRequest**](DashboardExecuteRequest.md)|  | |

### Return type

[**List&lt;DashboardExecuteResult&gt;**](DashboardExecuteResult.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Dashboard loaded and each module executed. Individual modules may still report &#x60;error&#x60; in their result; this is not a 200/non-200 distinction.  |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **429** | Too many requests |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="getDashboard"></a>
# **getDashboard**
> Dashboard getDashboard(getDashboardRequest)

Get a dashboard and its modules

Returns one dashboard&#39;s metadata (name, description, column count, privacy, variables, creator) and its OQL (v2) modules with their full statement, visualization, options and grid layout. Modules are ordered top-to-bottom, left-to-right. Legacy (v1, non-OQL) modules are not included.  &#x60;dashboard.id&#x60; is required. Find it with &#x60;search_dashboards&#x60;, or in the dashboard&#39;s URL in the Oden app.  Requires an organization admin token. A dashboard of another organization is reported as not found. &#x60;question&#x60; and &#x60;interpretation&#x60; on modules are only returned to Oden admins. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.DashboardsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    DashboardsApi apiInstance = new DashboardsApi(defaultClient);
    GetDashboardRequest getDashboardRequest = new GetDashboardRequest(); // GetDashboardRequest | 
    try {
      Dashboard result = apiInstance.getDashboard(getDashboardRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling DashboardsApi#getDashboard");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
```

### Parameters

| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **getDashboardRequest** | [**GetDashboardRequest**](GetDashboardRequest.md)|  | |

### Return type

[**Dashboard**](Dashboard.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The dashboard with its modules. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="searchDashboards"></a>
# **searchDashboards**
> List&lt;Dashboard&gt; searchDashboards(searchDashboardsRequest)

List the dashboards you can see

Lists the active dashboards of your organization that you can see, without their modules (use &#x60;get_dashboard&#x60; for those). Filter with &#x60;name_contains&#x60; (case-insensitive); omit it to list all. Results are ordered by creation time.  Visibility follows the Oden app&#39;s dashboard list: - Private dashboards are only listed for their creator. - Organization admins and Oden admins see every other dashboard. - Other users see a non-private dashboard only when it has no teams   (&#x60;usergroups&#x60;) or they belong to one of its teams.  Any user of the organization can search; reading a dashboard&#39;s modules with &#x60;get_dashboard&#x60; still requires an organization admin. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.DashboardsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    DashboardsApi apiInstance = new DashboardsApi(defaultClient);
    SearchDashboardsRequest searchDashboardsRequest = new SearchDashboardsRequest(); // SearchDashboardsRequest | 
    try {
      List<Dashboard> result = apiInstance.searchDashboards(searchDashboardsRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling DashboardsApi#searchDashboards");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
```

### Parameters

| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **searchDashboardsRequest** | [**SearchDashboardsRequest**](SearchDashboardsRequest.md)|  | |

### Return type

[**List&lt;Dashboard&gt;**](Dashboard.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The matching dashboards, without modules. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="updateDashboard"></a>
# **updateDashboard**
> Dashboard updateDashboard(updateDashboardRequest)

Update a dashboard&#39;s settings

Updates a dashboard&#39;s &#x60;name&#x60;, &#x60;description&#x60;, &#x60;private&#x60;, &#x60;num_columns&#x60;, &#x60;variables&#x60; and teams (&#x60;usergroup_ids&#x60;) by &#x60;id&#x60;. Fields you omit keep their current value; &#x60;description: \&quot;\&quot;&#x60; clears the description, &#x60;usergroup_ids: []&#x60; detaches every team. Modules are not changed; use the &#x60;*_dashboard_module&#x60; endpoints for those.  &#x60;num_columns&#x60; (1-3) cannot be smaller than the columns the dashboard&#39;s modules already use (400). &#x60;usergroup_ids&#x60; must be user groups of the dashboard&#39;s organization.  Requires an organization admin token. You can only change a private dashboard if you created it. A dashboard of another organization is reported as not found. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.DashboardsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    DashboardsApi apiInstance = new DashboardsApi(defaultClient);
    UpdateDashboardRequest updateDashboardRequest = new UpdateDashboardRequest(); // UpdateDashboardRequest | 
    try {
      Dashboard result = apiInstance.updateDashboard(updateDashboardRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling DashboardsApi#updateDashboard");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
```

### Parameters

| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **updateDashboardRequest** | [**UpdateDashboardRequest**](UpdateDashboardRequest.md)|  | |

### Return type

[**Dashboard**](Dashboard.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The dashboard after the update, without modules. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="updateDashboardModule"></a>
# **updateDashboardModule**
> DashboardModule updateDashboardModule(updateDashboardModuleRequest)

Update an OQL dashboard module

Updates an OQL (v2) module by &#x60;id&#x60;. Fields you omit keep their current value; send &#x60;description: \&quot;\&quot;&#x60; to clear the description. Legacy (v1) modules cannot be updated here and are reported as not found.  The resulting &#x60;col&#x60; / &#x60;num_columns&#x60; must fit the dashboard&#39;s column count (see &#x60;create_dashboard_module&#x60;).  Requires an organization admin token. You can only change a private dashboard if you created it. &#x60;question&#x60; and &#x60;interpretation&#x60; can only be set by Oden admins. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.DashboardsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    DashboardsApi apiInstance = new DashboardsApi(defaultClient);
    UpdateDashboardModuleRequest updateDashboardModuleRequest = new UpdateDashboardModuleRequest(); // UpdateDashboardModuleRequest | 
    try {
      DashboardModule result = apiInstance.updateDashboardModule(updateDashboardModuleRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling DashboardsApi#updateDashboardModule");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
```

### Parameters

| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **updateDashboardModuleRequest** | [**UpdateDashboardModuleRequest**](UpdateDashboardModuleRequest.md)|  | |

### Return type

[**DashboardModule**](DashboardModule.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The module after the update. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

