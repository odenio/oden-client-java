# TurbineApi

All URIs are relative to *https://api.oden.app*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**deleteOqlGeneratedMetric**](TurbineApi.md#deleteOqlGeneratedMetric) | **POST** /v2/oql_generated_metric/delete | Delete an OQL-generated metric |
| [**deleteScheduledQuery**](TurbineApi.md#deleteScheduledQuery) | **POST** /v2/scheduled_query/delete | Delete a scheduled OQL query |
| [**searchOqlGeneratedMetrics**](TurbineApi.md#searchOqlGeneratedMetrics) | **POST** /v2/oql_generated_metric/search | Search OQL-generated metrics |
| [**searchScheduledQueries**](TurbineApi.md#searchScheduledQueries) | **POST** /v2/scheduled_query/search | Search scheduled OQL queries |
| [**searchScheduledQueryTasks**](TurbineApi.md#searchScheduledQueryTasks) | **POST** /v2/scheduled_query_task/search | Search scheduled query executions |
| [**setOqlGeneratedMetric**](TurbineApi.md#setOqlGeneratedMetric) | **POST** /v2/oql_generated_metric/set | Create or update an OQL-generated metric |
| [**setScheduledQuery**](TurbineApi.md#setScheduledQuery) | **POST** /v2/scheduled_query/set | Create or update a scheduled OQL query |


<a id="deleteOqlGeneratedMetric"></a>
# **deleteOqlGeneratedMetric**
> OQLGeneratedMetric deleteOqlGeneratedMetric(searchUnmappedTagsRequestDevicesInner)

Delete an OQL-generated metric

Deletes an OQL-generated metric by &#x60;id&#x60; (required) and returns it as it was. It stops publishing within about a minute; values already published are kept. Deleting an id that does not exist, or was already deleted, is a 404. Requires an organization admin token and write access to the metric&#39;s line. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.TurbineApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    TurbineApi apiInstance = new TurbineApi(defaultClient);
    SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner = new SearchUnmappedTagsRequestDevicesInner(); // SearchUnmappedTagsRequestDevicesInner | 
    try {
      OQLGeneratedMetric result = apiInstance.deleteOqlGeneratedMetric(searchUnmappedTagsRequestDevicesInner);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling TurbineApi#deleteOqlGeneratedMetric");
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

[**OQLGeneratedMetric**](OQLGeneratedMetric.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The deleted OQL-generated metric. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **404** | Entity not found |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="deleteScheduledQuery"></a>
# **deleteScheduledQuery**
> ScheduledQuery deleteScheduledQuery(searchUnmappedTagsRequestDevicesInner)

Delete a scheduled OQL query

Deletes a scheduled query by &#x60;id&#x60; (required) and returns it as it was. It stops running within about a minute. Intervals it already wrote are kept. Deleting an id that does not exist, or was already deleted, is a 404. Requires an organization admin token. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.TurbineApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    TurbineApi apiInstance = new TurbineApi(defaultClient);
    SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner = new SearchUnmappedTagsRequestDevicesInner(); // SearchUnmappedTagsRequestDevicesInner | 
    try {
      ScheduledQuery result = apiInstance.deleteScheduledQuery(searchUnmappedTagsRequestDevicesInner);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling TurbineApi#deleteScheduledQuery");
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

[**ScheduledQuery**](ScheduledQuery.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The deleted scheduled query. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **404** | Entity not found |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="searchOqlGeneratedMetrics"></a>
# **searchOqlGeneratedMetrics**
> List&lt;OQLGeneratedMetric&gt; searchOqlGeneratedMetrics(searchOqlGeneratedMetricsRequest)

Search OQL-generated metrics

Lists your organization&#39;s OQL-generated metrics: metrics whose values are computed by an OQL macro on a &#x60;schedule&#x60; and published as if a machine had reported them.  Every filter is optional and they combine with AND; send &#x60;{}&#x60; to list all. &#x60;line&#x60; may be given by &#x60;id&#x60;, or by &#x60;name&#x60; and &#x60;factory&#x60;. Metrics on lines you cannot read are left out. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.TurbineApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    TurbineApi apiInstance = new TurbineApi(defaultClient);
    SearchOqlGeneratedMetricsRequest searchOqlGeneratedMetricsRequest = new SearchOqlGeneratedMetricsRequest(); // SearchOqlGeneratedMetricsRequest | 
    try {
      List<OQLGeneratedMetric> result = apiInstance.searchOqlGeneratedMetrics(searchOqlGeneratedMetricsRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling TurbineApi#searchOqlGeneratedMetrics");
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
| **searchOqlGeneratedMetricsRequest** | [**SearchOqlGeneratedMetricsRequest**](SearchOqlGeneratedMetricsRequest.md)|  | |

### Return type

[**List&lt;OQLGeneratedMetric&gt;**](OQLGeneratedMetric.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The matching OQL-generated metrics. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **404** | Entity not found |  -  |
| **409** | A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="searchScheduledQueries"></a>
# **searchScheduledQueries**
> List&lt;ScheduledQuery&gt; searchScheduledQueries(searchScheduledQueriesRequest)

Search scheduled OQL queries

Lists your organization&#39;s scheduled OQL queries (also called Turbine queries or detectors). Each one runs an OQL query, or an OQL macro, on a fixed &#x60;schedule&#x60; and writes intervals of &#x60;interval_type&#x60; from the result.  Every filter is optional and they combine with AND; send &#x60;{}&#x60; to list all. &#x60;interval_type&#x60; may be given by &#x60;id&#x60; or &#x60;name&#x60;.  The response includes the full OQL text. Use &#x60;search_scheduled_query_tasks&#x60; to see whether recent executions failed and why. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.TurbineApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    TurbineApi apiInstance = new TurbineApi(defaultClient);
    SearchScheduledQueriesRequest searchScheduledQueriesRequest = new SearchScheduledQueriesRequest(); // SearchScheduledQueriesRequest | 
    try {
      List<ScheduledQuery> result = apiInstance.searchScheduledQueries(searchScheduledQueriesRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling TurbineApi#searchScheduledQueries");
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
| **searchScheduledQueriesRequest** | [**SearchScheduledQueriesRequest**](SearchScheduledQueriesRequest.md)|  | |

### Return type

[**List&lt;ScheduledQuery&gt;**](ScheduledQuery.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The matching scheduled queries. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **404** | Entity not found |  -  |
| **409** | A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="searchScheduledQueryTasks"></a>
# **searchScheduledQueryTasks**
> List&lt;ScheduledQueryTask&gt; searchScheduledQueryTasks(searchScheduledQueryTasksRequest)

Search scheduled query executions

Lists executions (tasks) of your organization&#39;s scheduled queries whose scheduled time falls in [&#x60;start&#x60;, &#x60;end&#x60;). Use it to find out whether a detector is failing and why: failed tasks carry the error in &#x60;metadata&#x60;.  &#x60;start&#x60; and &#x60;end&#x60; are required and at most 24 hours apart. &#x60;status&#x60; defaults to &#x60;[failed]&#x60;. Asking for &#x60;success&#x60; requires &#x60;scheduled_query&#x60;, since a busy organization records a successful task every few seconds. Results are newest first and capped at 1000; narrow the window if you hit the cap. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.TurbineApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    TurbineApi apiInstance = new TurbineApi(defaultClient);
    SearchScheduledQueryTasksRequest searchScheduledQueryTasksRequest = new SearchScheduledQueryTasksRequest(); // SearchScheduledQueryTasksRequest | 
    try {
      List<ScheduledQueryTask> result = apiInstance.searchScheduledQueryTasks(searchScheduledQueryTasksRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling TurbineApi#searchScheduledQueryTasks");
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
| **searchScheduledQueryTasksRequest** | [**SearchScheduledQueryTasksRequest**](SearchScheduledQueryTasksRequest.md)|  | |

### Return type

[**List&lt;ScheduledQueryTask&gt;**](ScheduledQueryTask.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The matching tasks, newest first. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **404** | Entity not found |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="setOqlGeneratedMetric"></a>
# **setOqlGeneratedMetric**
> OQLGeneratedMetric setOqlGeneratedMetric(oqLGeneratedMetric)

Create or update an OQL-generated metric

**Create** (no &#x60;id&#x60;): &#x60;machine_id&#x60;, &#x60;display_name&#x60;, &#x60;macro_id&#x60; and &#x60;column_config&#x60; are required. The metric is published on the line of &#x60;machine_id&#x60;, under &#x60;name&#x60;, which is &#x60;display_name&#x60; in snake_case. Defaults: &#x60;schedule&#x60; &#x60;60s&#x60;, &#x60;enabled&#x60; &#x60;true&#x60;, &#x60;display_decimals&#x60; 2, &#x60;use_deltasum&#x60; &#x60;false&#x60;. Create is not idempotent: search by &#x60;display_name&#x60; before retrying.  **Update** (with &#x60;id&#x60;): fields you omit keep their current value. &#x60;variables&#x60; and &#x60;column_config&#x60;, when sent, replace the whole map. Changing &#x60;display_name&#x60; changes &#x60;name&#x60;.  &#x60;column_config&#x60; maps metric fields to columns the macro returns: &#x60;value&#x60; is required; &#x60;event_timestamp&#x60; is required when the macro returns more than one row per execution (otherwise the end of the query window is used). &#x60;variables&#x60; are static &#x60;$name&#x60; substitutions applied to the macro. &#x60;schedule&#x60; is a duration from &#x60;60s&#x60; to &#x60;10m&#x60;.  The machine must be on a line in your organization that you can write to, and the macro must be your organization&#39;s own or a global one. Requires an organization admin token. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.TurbineApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    TurbineApi apiInstance = new TurbineApi(defaultClient);
    OQLGeneratedMetric oqLGeneratedMetric = new OQLGeneratedMetric(); // OQLGeneratedMetric | 
    try {
      OQLGeneratedMetric result = apiInstance.setOqlGeneratedMetric(oqLGeneratedMetric);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling TurbineApi#setOqlGeneratedMetric");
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
| **oqLGeneratedMetric** | [**OQLGeneratedMetric**](OQLGeneratedMetric.md)|  | |

### Return type

[**OQLGeneratedMetric**](OQLGeneratedMetric.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The OQL-generated metric after set. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **404** | Entity not found |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="setScheduledQuery"></a>
# **setScheduledQuery**
> ScheduledQuery setScheduledQuery(scheduledQuery)

Create or update a scheduled OQL query

**Create** (no &#x60;id&#x60;): &#x60;label&#x60;, &#x60;task_type&#x60;, and exactly one of &#x60;query&#x60; or &#x60;macro_id&#x60; are required. &#x60;interval_type&#x60; is required unless &#x60;task_type&#x60; is &#x60;create_run_interval&#x60;, where it defaults to the built-in &#x60;RUN&#x60; type. &#x60;schedule&#x60; defaults to &#x60;60s&#x60;, &#x60;enabled&#x60; to &#x60;true&#x60;. Create is not idempotent: sending the same body twice creates two scheduled queries, so search by &#x60;label&#x60; first when retrying.  **Update** (with &#x60;id&#x60;): fields you omit keep their current value. Sending &#x60;query&#x60; switches the scheduled query to that inline OQL and clears its macro; sending &#x60;macro_id&#x60; does the reverse. &#x60;variables&#x60;, when sent, replaces the whole map (&#x60;{}&#x60; clears it).  **Task types and the columns the OQL must return:** - &#x60;create_custom_interval&#x60;: line id, bucket timestamp, then a boolean \&quot;is   breaching\&quot; (or a &#x60;metadata&#x60; JSON string) column; an optional   &#x60;interval_name&#x60; column overrides &#x60;default_value&#x60; per interval.   &#x60;default_value&#x60; names the interval otherwise. - &#x60;create_run_interval&#x60;: line id, bucket timestamp, boolean column; starts and   ends runs. - &#x60;create_custom_interval_bulk&#x60;: named columns &#x60;line_id&#x60;, &#x60;start&#x60;, &#x60;end&#x60;,   &#x60;interval_name&#x60;, and optionally &#x60;metadata&#x60;; writes many intervals per   execution.  &#x60;schedule&#x60; is a Go duration such as &#x60;10s&#x60;, &#x60;1m&#x60; or &#x60;1h&#x60;. &#x60;variables&#x60; are static &#x60;$name&#x60; substitutions applied before execution. The OQL is not validated here; lines it reads are authorized when it runs.  The interval type must belong to your organization (the built-in &#x60;RUN&#x60; type is allowed, and only with &#x60;create_run_interval&#x60;). A macro must be your organization&#39;s own or a global one. Requires an organization admin token. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.TurbineApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    TurbineApi apiInstance = new TurbineApi(defaultClient);
    ScheduledQuery scheduledQuery = new ScheduledQuery(); // ScheduledQuery | 
    try {
      ScheduledQuery result = apiInstance.setScheduledQuery(scheduledQuery);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling TurbineApi#setScheduledQuery");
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
| **scheduledQuery** | [**ScheduledQuery**](ScheduledQuery.md)|  | |

### Return type

[**ScheduledQuery**](ScheduledQuery.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The scheduled query after set. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **404** | Entity not found |  -  |
| **409** | A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

