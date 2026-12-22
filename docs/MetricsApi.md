# MetricsApi

All URIs are relative to *https://api.oden.app*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**deleteMetrics**](MetricsApi.md#deleteMetrics) | **POST** /v2/metrics/delete | Delete raw metrics from a line |
| [**searchMetrics**](MetricsApi.md#searchMetrics) | **POST** /v2/metrics/search | Search metrics on a line |
| [**searchUnmappedTags**](MetricsApi.md#searchUnmappedTags) | **POST** /v2/unmapped_tag/search | Search the unmapped tags devices are streaming |
| [**setMetrics**](MetricsApi.md#setMetrics) | **POST** /v2/metrics/set | Create or update raw metrics on a line |


<a id="deleteMetrics"></a>
# **deleteMetrics**
> List&lt;Metric&gt; deleteMetrics(deleteMetricsRequest)

Delete raw metrics from a line

Deletes up to 200 raw metrics, given by &#x60;ids&#x60;, that are on &#x60;line&#x60; (required; by &#x60;id&#x60;, or by &#x60;name&#x60; plus &#x60;factory&#x60;), in one transaction. Deleting also removes the metrics&#39; metric group and interval type mappings and their replay-line copies. Deleted metrics stop appearing in &#x60;search_metrics&#x60;; their history is kept. To stop reading a tag but keep it, use &#x60;set_metrics&#x60; with &#x60;disabled: true&#x60; instead.  Every id must be a raw metric currently on &#x60;line&#x60; (disabled metrics included), otherwise nothing is deleted and the response is 404 (unknown id, or a metric on another line) or 400 (a calculated, windowed or other non-raw metric). Requires an organization admin token and write access to &#x60;line&#x60;. Returns the metrics as they were before deletion. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.MetricsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    MetricsApi apiInstance = new MetricsApi(defaultClient);
    DeleteMetricsRequest deleteMetricsRequest = new DeleteMetricsRequest(); // DeleteMetricsRequest | 
    try {
      List<Metric> result = apiInstance.deleteMetrics(deleteMetricsRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling MetricsApi#deleteMetrics");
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
| **deleteMetricsRequest** | [**DeleteMetricsRequest**](DeleteMetricsRequest.md)|  | |

### Return type

[**List&lt;Metric&gt;**](Metric.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The deleted metrics, in request order. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="searchMetrics"></a>
# **searchMetrics**
> List&lt;Metric&gt; searchMetrics(searchMetricsRequest)

Search metrics on a line

Returns the metrics (tags) on one &#x60;line&#x60; (required; by &#x60;id&#x60;, or by &#x60;name&#x60; plus &#x60;factory&#x60;). Every kind of metric on the line is listed (raw tags, calculated, windowed, predictive, recommendation and OQL-generated), each with its &#x60;kind&#x60;; only &#x60;raw&#x60; metrics can be written with &#x60;set_metrics&#x60;. Disabled metrics are included with &#x60;disabled: true&#x60;; deleted metrics are not. Metrics on a machine with no device are not listed.  Optional filters, combined with AND: - &#x60;id&#x60;: one metric - &#x60;name&#x60;: exact tag name (the key the device sends) - &#x60;display_name&#x60;: exact display name - &#x60;machine&#x60;: a machine on the line, by &#x60;id&#x60; or &#x60;name&#x60; - &#x60;metric_group&#x60;: metrics mapped to this metric group (by &#x60;id&#x60; or &#x60;name&#x60;)  Requires read access to the line. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.MetricsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    MetricsApi apiInstance = new MetricsApi(defaultClient);
    SearchMetricsRequest searchMetricsRequest = new SearchMetricsRequest(); // SearchMetricsRequest | 
    try {
      List<Metric> result = apiInstance.searchMetrics(searchMetricsRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling MetricsApi#searchMetrics");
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
| **searchMetricsRequest** | [**SearchMetricsRequest**](SearchMetricsRequest.md)|  | |

### Return type

[**List&lt;Metric&gt;**](Metric.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The matching metrics. An empty list when nothing matches. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **409** | A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="searchUnmappedTags"></a>
# **searchUnmappedTags**
> List&lt;DeviceTags&gt; searchUnmappedTags(searchUnmappedTagsRequest)

Search the unmapped tags devices are streaming

Lists, per device, the tags the device is currently streaming that are not mapped to any metric, so you can see which data is arriving but not yet usable. Read-only.  Scope the search with &#x60;factory&#x60; (by &#x60;id&#x60;, &#x60;name&#x60; or &#x60;secondary_name&#x60;; every device in that factory), &#x60;devices&#x60; (by &#x60;id&#x60;), or both (only the listed devices, each of which must be in &#x60;factory&#x60;). At least one is required; there is no organization-wide search. At most 100 devices can be searched per request, so a factory with more devices must be searched &#x60;devices&#x60; at a time (device ids are in each result and in the platform&#39;s device settings).  Tags are read from one telemetry message each device sent during the current clock hour (UTC); every message carries the device&#39;s full tag set. A device that has sent nothing this hour has &#x60;has_recent_message: false&#x60; and no &#x60;unmapped_tags&#x60;, which does not mean all of its tags are mapped. Tags that stopped streaming are not reported. A tag counts as mapped when an active metric on the device names it in its protocol config.  Any member of the organization with read access to the device&#39;s factory may call this. Every device and the factory must belong to your organization. This endpoint is rate limited separately from the rest of the API; on 429, wait and retry. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.MetricsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    MetricsApi apiInstance = new MetricsApi(defaultClient);
    SearchUnmappedTagsRequest searchUnmappedTagsRequest = new SearchUnmappedTagsRequest(); // SearchUnmappedTagsRequest | 
    try {
      List<DeviceTags> result = apiInstance.searchUnmappedTags(searchUnmappedTagsRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling MetricsApi#searchUnmappedTags");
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
| **searchUnmappedTagsRequest** | [**SearchUnmappedTagsRequest**](SearchUnmappedTagsRequest.md)|  | |

### Return type

[**List&lt;DeviceTags&gt;**](DeviceTags.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | One entry per device searched, ordered by device display name then id. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **409** | A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  |  -  |
| **429** | Too many requests |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="setMetrics"></a>
# **setMetrics**
> List&lt;Metric&gt; setMetrics(setMetricsRequest)

Create or update raw metrics on a line

Creates or updates up to 200 raw metrics (tags) that end up on &#x60;line&#x60; (required; by &#x60;id&#x60;, or by &#x60;name&#x60; plus &#x60;factory&#x60;). Each entry in &#x60;metrics&#x60; is resolved like this:  - With &#x60;id&#x60;: updates that metric. Fields left out keep their current   value. &#x60;name&#x60; (the tag key) cannot be changed; if given it must match.   Without &#x60;machine&#x60; the metric stays on its machine, which must already be   on &#x60;line&#x60;. With &#x60;machine&#x60; the metric moves to that machine, which must be   on &#x60;line&#x60;; a metric can only move between lines of the same organization. - Without &#x60;id&#x60;: &#x60;machine&#x60; and &#x60;name&#x60; are required. If a raw metric with   that &#x60;name&#x60; already exists on that machine it is updated as above;   otherwise a new metric is created. Defaults on create: &#x60;display_name&#x60; &#x3D;   &#x60;name&#x60;, &#x60;visible&#x60; true, &#x60;use_deltasum&#x60; false, &#x60;disabled&#x60; false, no unit.  Field notes: - &#x60;machine&#x60; (by &#x60;id&#x60; or &#x60;name&#x60;) must be a machine on &#x60;line&#x60; that has a device. - &#x60;unit&#x60; is a unit name such as &#x60;kilogram&#x60;, &#x60;meter&#x60;, &#x60;Celsius&#x60; or   &#x60;parts per minute&#x60; (as shown in &#x60;unit.name&#x60; by &#x60;search_metrics&#x60;); &#x60;\&quot;\&quot;&#x60;   clears it. The unit of a metric that is mapped to a metric group cannot be   changed here, because it must match the group&#39;s kind of quantity. - &#x60;protocol_config&#x60; is the device-specific tag configuration (for example   &#x60;{\&quot;tag\&quot;: \&quot;ns&#x3D;2;s&#x3D;Zone4\&quot;}&#x60;); when given it replaces the whole config. - &#x60;type&#x60; says what the tag stream carries: &#x60;metric&#x60; (a numeric   timeseries), &#x60;product&#x60; (the running product&#39;s name), &#x60;batch&#x60; (the   running batch id) or &#x60;interval&#x60; (interval boundaries). It is stored as   &#x60;protocol_config.type&#x60; and overrides a &#x60;type&#x60; given inside   &#x60;protocol_config&#x60;. A line can have only one enabled &#x60;product&#x60; metric and   one enabled &#x60;batch&#x60; metric. - &#x60;disabled: true&#x60; stops the metric from being read without deleting it.  Entries are written one at a time after all of them have been validated, so a failure part way leaves earlier entries written. Sending the same request again is safe: entries without &#x60;id&#x60; find the metric created the first time by machine and name. This endpoint does not push the new configuration to the edge device; that happens on the device&#39;s next configuration refresh.  Requires an organization admin token and write access to &#x60;line&#x60; and to the current line of every updated metric. The response has one entry per request entry, in request order. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.MetricsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    MetricsApi apiInstance = new MetricsApi(defaultClient);
    SetMetricsRequest setMetricsRequest = new SetMetricsRequest(); // SetMetricsRequest | 
    try {
      List<Metric> result = apiInstance.setMetrics(setMetricsRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling MetricsApi#setMetrics");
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
| **setMetricsRequest** | [**SetMetricsRequest**](SetMetricsRequest.md)|  | |

### Return type

[**List&lt;Metric&gt;**](Metric.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The written metrics, one per request entry, in request order. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **409** | The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

