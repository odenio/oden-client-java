# IntervalsApi

All URIs are relative to *https://api.oden.app*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**bulkDeleteIntervals**](IntervalsApi.md#bulkDeleteIntervals) | **POST** /v2/intervals/delete | Delete intervals in a time range |
| [**bulkSetIntervals**](IntervalsApi.md#bulkSetIntervals) | **POST** /v2/intervals/set | Create a set of intervals |
| [**bulkUpdateIntervals**](IntervalsApi.md#bulkUpdateIntervals) | **POST** /v2/intervals/update | Update a set of intervals |
| [**deleteInterval**](IntervalsApi.md#deleteInterval) | **POST** /v2/interval/delete | Delete an interval |
| [**deleteIntervalType**](IntervalsApi.md#deleteIntervalType) | **POST** /v2/interval_type/delete | Delete a custom interval type |
| [**deleteMetricIntervalTypeMapping**](IntervalsApi.md#deleteMetricIntervalTypeMapping) | **POST** /v2/metric_interval_type_mapping/delete | Unmap a metric from its custom interval type |
| [**searchIntervalTypeLineWorkflows**](IntervalsApi.md#searchIntervalTypeLineWorkflows) | **POST** /v2/interval_type_line_workflows/search | Search per-line workflows of custom interval types |
| [**searchIntervalTypes**](IntervalsApi.md#searchIntervalTypes) | **POST** /v2/interval_type/search | Search interval types |
| [**searchIntervals**](IntervalsApi.md#searchIntervals) | **POST** /v2/interval/search | Search intervals on a line |
| [**searchMetricIntervalTypeMappings**](IntervalsApi.md#searchMetricIntervalTypeMappings) | **POST** /v2/metric_interval_type_mapping/search | Search metric to custom interval type mappings |
| [**setInterval**](IntervalsApi.md#setInterval) | **POST** /v2/interval/set | Create or update an interval |
| [**setIntervalType**](IntervalsApi.md#setIntervalType) | **POST** /v2/interval_type/set | Create or update a custom interval type |
| [**setIntervalTypeLineWorkflows**](IntervalsApi.md#setIntervalTypeLineWorkflows) | **POST** /v2/interval_type_line_workflows/set | Set per-line workflows of a custom interval type |
| [**setMetricIntervalTypeMapping**](IntervalsApi.md#setMetricIntervalTypeMapping) | **POST** /v2/metric_interval_type_mapping/set | Map a metric to a custom interval type |
| [**updateInterval**](IntervalsApi.md#updateInterval) | **POST** /v2/interval/update | Update an interval |


<a id="bulkDeleteIntervals"></a>
# **bulkDeleteIntervals**
> BulkDeleteIntervals200Response bulkDeleteIntervals(intervalBulkDelete)

Delete intervals in a time range

Delete a group of intervals by a single &#x60;type&#x60; and a single &#x60;line&#x60;, between &#x60;start_time&#x60; and &#x60;end_time&#x60;. Returns a list of intervals that were not deleted, and the number of intervals deleted.  Limitations: - Cannot exceed 15,000 intervals per request, or 30 days worth of data. - Currently does not support \&quot;batch\&quot; or \&quot;run\&quot; interval types. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.IntervalsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    IntervalsApi apiInstance = new IntervalsApi(defaultClient);
    IntervalBulkDelete intervalBulkDelete = new IntervalBulkDelete(); // IntervalBulkDelete | 
    try {
      BulkDeleteIntervals200Response result = apiInstance.bulkDeleteIntervals(intervalBulkDelete);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling IntervalsApi#bulkDeleteIntervals");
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
| **intervalBulkDelete** | [**IntervalBulkDelete**](IntervalBulkDelete.md)|  | |

### Return type

[**BulkDeleteIntervals200Response**](BulkDeleteIntervals200Response.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | A list containing any intervals found but not deleted. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **409** | A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="bulkSetIntervals"></a>
# **bulkSetIntervals**
> List&lt;String&gt; bulkSetIntervals(intervalBulkCreate)

Create a set of intervals

Create (does not update) a group of intervals of one &#x60;type&#x60; on one &#x60;line&#x60;, for example to backfill history. Line and type are given once at the top level, not in each interval. Requires an organization admin and write access to the line. Returns the ids of the created intervals.  Works for custom interval types and for the built-in &#x60;RUN&#x60;, &#x60;STATE&#x60; and &#x60;BATCH&#x60; types. Built-in intervals get the same metadata handling as &#x60;set_interval&#x60;: - &#x60;RUN&#x60;: &#x60;metadata.product&#x60; (id or name) is required. The product is mapped to the line if it is not   already (a product given by name that does not exist yet is created). An optional   &#x60;metadata.target&#x60; (&#x60;metric_group&#x60;, &#x60;lsl&#x60;, &#x60;target_value&#x60;, &#x60;usl&#x60;) is upserted as the product&#39;s   target on the line, applied in start time order. &#x60;name&#x60; is the run (work order) name. - &#x60;STATE&#x60;: &#x60;metadata.category&#x60; (id or name) is required; &#x60;metadata.reason&#x60; (id or name, on this line   and in that category) and &#x60;metadata.comment&#x60; are optional. - &#x60;BATCH&#x60;: &#x60;name&#x60; is the batch value. Product, mapping and target changes are only kept if the intervals are created.  Rules: - At most 2500 intervals per request. - Custom intervals never write over existing intervals. - Built-in intervals may land inside one existing interval of the same type, which is cut short   (and resumed after the batch) to make room. A batch that overlaps more than one existing interval,   or one that starts inside the batch, is rejected as a whole. - Custom intervals need both &#x60;start_time&#x60; and &#x60;end_time&#x60;. - Built-in intervals are contiguous: each needs &#x60;start_time&#x60;, and &#x60;end_time&#x60; may be omitted (it is   the next interval&#39;s &#x60;start_time&#x60;). An &#x60;end_time&#x60; that is given must equal the next interval&#39;s   &#x60;start_time&#x60;, with no gaps or overlaps. Omitting &#x60;end_time&#x60; on the last interval leaves it open-ended.   The last &#x60;STATE&#x60; must be open-ended unless an existing state continues after it. - Not idempotent: before re-sending a batch that may already have been written, search for it with   &#x60;search_intervals&#x60;. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.IntervalsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    IntervalsApi apiInstance = new IntervalsApi(defaultClient);
    IntervalBulkCreate intervalBulkCreate = new IntervalBulkCreate(); // IntervalBulkCreate | 
    try {
      List<String> result = apiInstance.bulkSetIntervals(intervalBulkCreate);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling IntervalsApi#bulkSetIntervals");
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
| **intervalBulkCreate** | [**IntervalBulkCreate**](IntervalBulkCreate.md)|  | |

### Return type

**List&lt;String&gt;**

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | A list of created interval IDs. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **409** | A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="bulkUpdateIntervals"></a>
# **bulkUpdateIntervals**
> BulkUpdateIntervals200Response bulkUpdateIntervals(intervalBulkUpdate)

Update a set of intervals

Update multiple existing intervals. This endpoint only updates intervals and will not create new ones.  Each interval in the &#x60;intervals&#x60; array must include an &#x60;id&#x60; that references an existing interval.  Updatable fields for each interval: - &#x60;name&#x60;: Update the interval name - &#x60;start_time&#x60;: Modify the start time - &#x60;end_time&#x60;: Modify the end time - &#x60;metadata&#x60;: Update metadata (product, target, category, reason, etc.)  The endpoint will attempt to update all intervals and return information about successes and failures: - Successfully updated intervals are returned in the response - Failed intervals are listed with their IDs and error reasons  Limitations: - Cannot exceed 2500 intervals per request - All intervals must be of the same &#x60;type&#x60; and on the same &#x60;line&#x60;  **Note:** Interval IDs must be obtained from either: - The response when creating intervals via &#x60;/v2/interval/set&#x60; or &#x60;/v2/intervals/set&#x60; - Searching for intervals via &#x60;/v2/interval/search&#x60; 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.IntervalsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    IntervalsApi apiInstance = new IntervalsApi(defaultClient);
    IntervalBulkUpdate intervalBulkUpdate = new IntervalBulkUpdate(); // IntervalBulkUpdate | 
    try {
      BulkUpdateIntervals200Response result = apiInstance.bulkUpdateIntervals(intervalBulkUpdate);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling IntervalsApi#bulkUpdateIntervals");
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
| **intervalBulkUpdate** | [**IntervalBulkUpdate**](IntervalBulkUpdate.md)|  | |

### Return type

[**BulkUpdateIntervals200Response**](BulkUpdateIntervals200Response.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Response containing successfully updated intervals and any failures that occurred. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **409** | A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="deleteInterval"></a>
# **deleteInterval**
> List&lt;Interval&gt; deleteInterval(interval)

Delete an interval

Delete an interval by &#x60;type&#x60;, &#x60;line&#x60;, and &#x60;id&#x60;  **Note:** The &#x60;id&#x60; must be obtained from either: - The response when creating an interval via &#x60;/v2/interval/set&#x60; - Searching for intervals via &#x60;/v2/interval/search&#x60;  The examples below use placeholder IDs - replace with actual IDs from your system. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.IntervalsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    IntervalsApi apiInstance = new IntervalsApi(defaultClient);
    Interval interval = new Interval(); // Interval | 
    try {
      List<Interval> result = apiInstance.deleteInterval(interval);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling IntervalsApi#deleteInterval");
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
| **interval** | [**Interval**](Interval.md)|  | |

### Return type

[**List&lt;Interval&gt;**](Interval.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | A list containing the deleted interval. |  -  |
| **409** | A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **404** | Entity not found |  -  |

<a id="deleteIntervalType"></a>
# **deleteIntervalType**
> IntervalType deleteIntervalType(intervalType)

Delete a custom interval type

Delete an existing custom Interval Type. &#x60;id&#x60; is required. Built-in types (RUN, BATCH, STATE) cannot be deleted. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.IntervalsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    IntervalsApi apiInstance = new IntervalsApi(defaultClient);
    IntervalType intervalType = new IntervalType(); // IntervalType | 
    try {
      IntervalType result = apiInstance.deleteIntervalType(intervalType);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling IntervalsApi#deleteIntervalType");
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
| **intervalType** | [**IntervalType**](IntervalType.md)|  | |

### Return type

[**IntervalType**](IntervalType.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The deleted interval type. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="deleteMetricIntervalTypeMapping"></a>
# **deleteMetricIntervalTypeMapping**
> MetricIntervalTypeMapping deleteMetricIntervalTypeMapping(deleteMetricIntervalTypeMappingRequest)

Unmap a metric from its custom interval type

Stop a metric from feeding its custom interval type. &#x60;metric_id&#x60; is required; returns 404 if the metric has no mapping.  If no other metric on the same line still feeds that type, the type&#39;s workflow on the line is removed too (it would no longer produce intervals); otherwise it is kept. The response&#39;s &#x60;workflow_type&#x60; is the workflow left on the line (&#x60;NONE&#x60; when removed). Requires an organization admin and write permission on the metric&#39;s line. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.IntervalsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    IntervalsApi apiInstance = new IntervalsApi(defaultClient);
    DeleteMetricIntervalTypeMappingRequest deleteMetricIntervalTypeMappingRequest = new DeleteMetricIntervalTypeMappingRequest(); // DeleteMetricIntervalTypeMappingRequest | 
    try {
      MetricIntervalTypeMapping result = apiInstance.deleteMetricIntervalTypeMapping(deleteMetricIntervalTypeMappingRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling IntervalsApi#deleteMetricIntervalTypeMapping");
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
| **deleteMetricIntervalTypeMappingRequest** | [**DeleteMetricIntervalTypeMappingRequest**](DeleteMetricIntervalTypeMappingRequest.md)|  | |

### Return type

[**MetricIntervalTypeMapping**](MetricIntervalTypeMapping.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The removed mapping. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **404** | Entity not found |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="searchIntervalTypeLineWorkflows"></a>
# **searchIntervalTypeLineWorkflows**
> List&lt;IntervalTypeLineWorkflow&gt; searchIntervalTypeLineWorkflows(searchIntervalTypeLineWorkflowsRequest)

Search per-line workflows of custom interval types

List the per-line workflow (&#x60;AUTO&#x60;, &#x60;MANUAL&#x60;, or &#x60;OFF&#x60;) configured for custom interval types.  Scope the search with either &#x60;lines&#x60; (one or more lines, by id or by name plus factory) or &#x60;factory&#x60; (every line in that factory). One of the two is required. Add &#x60;interval_type&#x60; (id or name, as returned by &#x60;search_interval_types&#x60;) to only return workflows of that type.  Only lines that have a workflow configured are returned; a line with no entry has no workflow for that type. Built-in interval types (RUN, BATCH, STATE) do not use these workflows and are rejected as a filter.  Requires read permission on every requested line (or on the factory). 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.IntervalsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    IntervalsApi apiInstance = new IntervalsApi(defaultClient);
    SearchIntervalTypeLineWorkflowsRequest searchIntervalTypeLineWorkflowsRequest = new SearchIntervalTypeLineWorkflowsRequest(); // SearchIntervalTypeLineWorkflowsRequest | 
    try {
      List<IntervalTypeLineWorkflow> result = apiInstance.searchIntervalTypeLineWorkflows(searchIntervalTypeLineWorkflowsRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling IntervalsApi#searchIntervalTypeLineWorkflows");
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
| **searchIntervalTypeLineWorkflowsRequest** | [**SearchIntervalTypeLineWorkflowsRequest**](SearchIntervalTypeLineWorkflowsRequest.md)|  | |

### Return type

[**List&lt;IntervalTypeLineWorkflow&gt;**](IntervalTypeLineWorkflow.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The configured workflows. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **404** | Entity not found |  -  |
| **409** | A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="searchIntervalTypes"></a>
# **searchIntervalTypes**
> List&lt;IntervalType&gt; searchIntervalTypes(intervalType)

Search interval types

Search for Interval Types by &#x60;name&#x60;, &#x60;id&#x60;, or just &#x60;match: all&#x60; to return all Interval Types associated with the your organization. Basic Interval Types -- &#x60;RUN&#x60;, &#x60;BATCH&#x60;, and &#x60;STATE&#x60; -- are dedicated interval types that come out-of-the-box with Oden. Custom Interval Types may be created by users. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.IntervalsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    IntervalsApi apiInstance = new IntervalsApi(defaultClient);
    IntervalType intervalType = new IntervalType(); // IntervalType | 
    try {
      List<IntervalType> result = apiInstance.searchIntervalTypes(intervalType);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling IntervalsApi#searchIntervalTypes");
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
| **intervalType** | [**IntervalType**](IntervalType.md)|  | |

### Return type

[**List&lt;IntervalType&gt;**](IntervalType.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successful response |  -  |
| **409** | A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **404** | Entity not found |  -  |

<a id="searchIntervals"></a>
# **searchIntervals**
> List&lt;Interval&gt; searchIntervals(interval)

Search intervals on a line

Searches for intervals by &#x60;type&#x60;, &#x60;line&#x60; and other optional parameters:  - &#x60;id&#x60; (for a specific Interval) - &#x60;match: unique&#x60; or omit  OR  - &#x60;match : last&#x60; for the most recent Interval of the given type on the given line  OR  - &#x60;start_time&#x60; and &#x60;end_time&#x60; (for a range of Intervals over a period of time) - &#x60;match: all&#x60; for more than one result  OR  - match all intervals for all lines in a given factory  AND/OR  - &#x60;name&#x60; (only for Intervals with a matching name) 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.IntervalsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    IntervalsApi apiInstance = new IntervalsApi(defaultClient);
    Interval interval = new Interval(); // Interval | 
    try {
      List<Interval> result = apiInstance.searchIntervals(interval);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling IntervalsApi#searchIntervals");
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
| **interval** | [**Interval**](Interval.md)|  | |

### Return type

[**List&lt;Interval&gt;**](Interval.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | A list of intervals. |  -  |
| **409** | A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **404** | Entity not found |  -  |

<a id="searchMetricIntervalTypeMappings"></a>
# **searchMetricIntervalTypeMappings**
> List&lt;MetricIntervalTypeMapping&gt; searchMetricIntervalTypeMappings(searchMetricIntervalTypeMappingsRequest)

Search metric to custom interval type mappings

List the metrics that feed custom interval types. A mapped metric&#39;s values become intervals of the mapped type on the metric&#39;s line (when the type&#39;s workflow on that line is &#x60;AUTO&#x60;).  Scope the search with &#x60;metric_id&#x60;, &#x60;lines&#x60;, or &#x60;factory&#x60;; at least one is required. Add &#x60;interval_type&#x60; (id or name) to only return mappings to that type. Each result includes the type&#39;s current workflow on the metric&#39;s line (&#x60;NONE&#x60; if there is none, in which case the mapping produces no intervals).  Requires read permission on the lines (or factory) searched. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.IntervalsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    IntervalsApi apiInstance = new IntervalsApi(defaultClient);
    SearchMetricIntervalTypeMappingsRequest searchMetricIntervalTypeMappingsRequest = new SearchMetricIntervalTypeMappingsRequest(); // SearchMetricIntervalTypeMappingsRequest | 
    try {
      List<MetricIntervalTypeMapping> result = apiInstance.searchMetricIntervalTypeMappings(searchMetricIntervalTypeMappingsRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling IntervalsApi#searchMetricIntervalTypeMappings");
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
| **searchMetricIntervalTypeMappingsRequest** | [**SearchMetricIntervalTypeMappingsRequest**](SearchMetricIntervalTypeMappingsRequest.md)|  | |

### Return type

[**List&lt;MetricIntervalTypeMapping&gt;**](MetricIntervalTypeMapping.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The matching mappings. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **404** | Entity not found |  -  |
| **409** | A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="setInterval"></a>
# **setInterval**
> List&lt;Interval&gt; setInterval(interval)

Create or update an interval

Create or update an Interval.  Must include &#x60;line&#x60; and &#x60;type&#x60;. &#x60;match&#x60; must be omitted, &#x60;unique&#x60; or &#x60;last&#x60;   - If &#x60;id&#x60; is not supplied, a new Interval will be created.   - If &#x60;id&#x60; is supplied, existing Interval will be updated. This interval&#39;s start time can be modified using &#x60;start_time&#x60; field.  To update a specific interval supply the &#x60;id&#x60; of that interval.  If the interval exists with all the same parameters nothing is done.  To update the most recent Interval of a given &#x60;type&#x60; on a &#x60;line&#x60; one may use &#x60;match: last&#x60; and omit &#x60;id&#x60;  For &#x60;RUN&#x60; type: if &#x60;product&#x60; and/or &#x60;product_mapping&#x60; does not exist a new one will be created. Further a &#x60;target&#x60; may be set by adding a &#x60;target&#x60; to the metadata field. The &#x60;line&#x60; and &#x60;product&#x60; for this target will be the same as the interval.  Please see examples for more specific information. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.IntervalsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    IntervalsApi apiInstance = new IntervalsApi(defaultClient);
    Interval interval = new Interval(); // Interval | 
    try {
      List<Interval> result = apiInstance.setInterval(interval);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling IntervalsApi#setInterval");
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
| **interval** | [**Interval**](Interval.md)|  | |

### Return type

[**List&lt;Interval&gt;**](Interval.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Updated interval. |  -  |
| **409** | A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |

<a id="setIntervalType"></a>
# **setIntervalType**
> IntervalType setIntervalType(intervalTypeSet)

Create or update a custom interval type

**Create** (no &#x60;id&#x60; in the body): send &#x60;name&#x60; (required) and optional &#x60;metadata_schema&#x60; / &#x60;tags&#x60;.  **Update** (with &#x60;id&#x60;): send the interval type’s &#x60;id&#x60; and optional &#x60;metadata_schema&#x60; / &#x60;tags&#x60; only. Do not send &#x60;name&#x60; for updates; including &#x60;name&#x60; returns 400. Renames are not supported.  **Patch (update only)**: &#x60;metadata_schema&#x60; — if the key is missing, the existing value is kept; if present, it replaces. &#x60;tags&#x60; — if the key is missing, tags are unchanged; &#x60;null&#x60; leaves tags unchanged; &#x60;[]&#x60; clears tags; a non-empty array replaces.  **Built-in types (RUN, BATCH, STATE) cannot be created, set, or deleted.** 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.IntervalsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    IntervalsApi apiInstance = new IntervalsApi(defaultClient);
    IntervalTypeSet intervalTypeSet = new IntervalTypeSet(); // IntervalTypeSet | 
    try {
      IntervalType result = apiInstance.setIntervalType(intervalTypeSet);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling IntervalsApi#setIntervalType");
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
| **intervalTypeSet** | [**IntervalTypeSet**](IntervalTypeSet.md)|  | |

### Return type

[**IntervalType**](IntervalType.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The interval type after set. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="setIntervalTypeLineWorkflows"></a>
# **setIntervalTypeLineWorkflows**
> List&lt;IntervalTypeLineWorkflow&gt; setIntervalTypeLineWorkflows(setIntervalTypeLineWorkflowsRequest)

Set per-line workflows of a custom interval type

Set the workflow of one custom interval type on one or more lines. &#x60;interval_type&#x60; (id or name) and &#x60;workflows&#x60; (at least one &#x60;{line, workflow_type}&#x60; entry) are required.  &#x60;workflow_type&#x60; is the desired state on that line: - &#x60;AUTO&#x60;: intervals of this type are generated automatically (from a mapped metric; see   &#x60;set_metric_interval_type_mapping&#x60;). - &#x60;MANUAL&#x60;: intervals are entered by operators. - &#x60;OFF&#x60;: the type is disabled on the line but its workflow row is kept. - &#x60;NONE&#x60;: remove the workflow from the line entirely.  Idempotent: a line already in the requested state is left untouched. Lines not listed are not changed. A line may appear only once. If the interval type has never been used on a line&#39;s factory, it is registered on that factory first (that requires the type to already be registered on another factory of the organization; types that exist only through &#x60;set_interval_type&#x60; cannot be configured per line yet and return 400). All changes are applied in one transaction.  Built-in interval types (RUN, BATCH, STATE) are rejected. Requires an organization admin and write permission on every listed line. Returns one entry per requested line, in request order, with the resulting workflow (&#x60;NONE&#x60; for removed). 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.IntervalsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    IntervalsApi apiInstance = new IntervalsApi(defaultClient);
    SetIntervalTypeLineWorkflowsRequest setIntervalTypeLineWorkflowsRequest = new SetIntervalTypeLineWorkflowsRequest(); // SetIntervalTypeLineWorkflowsRequest | 
    try {
      List<IntervalTypeLineWorkflow> result = apiInstance.setIntervalTypeLineWorkflows(setIntervalTypeLineWorkflowsRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling IntervalsApi#setIntervalTypeLineWorkflows");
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
| **setIntervalTypeLineWorkflowsRequest** | [**SetIntervalTypeLineWorkflowsRequest**](SetIntervalTypeLineWorkflowsRequest.md)|  | |

### Return type

[**List&lt;IntervalTypeLineWorkflow&gt;**](IntervalTypeLineWorkflow.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The resulting workflow on every requested line. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **404** | Entity not found |  -  |
| **409** | A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="setMetricIntervalTypeMapping"></a>
# **setMetricIntervalTypeMapping**
> MetricIntervalTypeMapping setMetricIntervalTypeMapping(setMetricIntervalTypeMappingRequest)

Map a metric to a custom interval type

Make a metric feed a custom interval type on the metric&#39;s line. &#x60;metric_id&#x60; and &#x60;interval_type&#x60; (id or name) are required. A metric feeds at most one type: mapping it again to a different type replaces the previous mapping, and mapping it to the type it already feeds changes nothing.  Because a mapping only produces intervals when the type&#39;s workflow on the line is &#x60;AUTO&#x60;, this also sets that workflow to &#x60;AUTO&#x60; on the metric&#39;s line (creating it, or switching it from &#x60;MANUAL&#x60;/&#x60;OFF&#x60;). The workflow of a previously mapped type is left as it was. If the type has never been used on the line&#39;s factory it is registered there first (same rule as &#x60;set_interval_type_line_workflows&#x60;). All changes are applied in one transaction.  Built-in interval types (RUN, BATCH, STATE) are rejected. The metric and the interval type must belong to the caller&#39;s organization. Requires an organization admin and write permission on the metric&#39;s line. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.IntervalsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    IntervalsApi apiInstance = new IntervalsApi(defaultClient);
    SetMetricIntervalTypeMappingRequest setMetricIntervalTypeMappingRequest = new SetMetricIntervalTypeMappingRequest(); // SetMetricIntervalTypeMappingRequest | 
    try {
      MetricIntervalTypeMapping result = apiInstance.setMetricIntervalTypeMapping(setMetricIntervalTypeMappingRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling IntervalsApi#setMetricIntervalTypeMapping");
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
| **setMetricIntervalTypeMappingRequest** | [**SetMetricIntervalTypeMappingRequest**](SetMetricIntervalTypeMappingRequest.md)|  | |

### Return type

[**MetricIntervalTypeMapping**](MetricIntervalTypeMapping.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The mapping after set. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **404** | Entity not found |  -  |
| **409** | A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="updateInterval"></a>
# **updateInterval**
> List&lt;Interval&gt; updateInterval(interval)

Update an interval

Update an existing Interval. This endpoint only updates intervals and will not create new ones.  Must include &#x60;line&#x60;, &#x60;type&#x60;, and &#x60;id&#x60;. The &#x60;id&#x60; must reference an existing interval.  This interval&#39;s properties can be modified using the following fields: - &#x60;name&#x60;: Update the interval name - &#x60;start_time&#x60;: Modify the start time - &#x60;end_time&#x60;: Modify the end time - &#x60;metadata&#x60;: Update metadata (product, target, category, reason, etc.)  If the interval does not exist, a 404 error will be returned.  **Note:** The &#x60;id&#x60; must be obtained from either: - The response when creating an interval via &#x60;/v2/interval/set&#x60; - Searching for intervals via &#x60;/v2/interval/search&#x60; 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.IntervalsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    IntervalsApi apiInstance = new IntervalsApi(defaultClient);
    Interval interval = new Interval(); // Interval | 
    try {
      List<Interval> result = apiInstance.updateInterval(interval);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling IntervalsApi#updateInterval");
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
| **interval** | [**Interval**](Interval.md)|  | |

### Return type

[**List&lt;Interval&gt;**](Interval.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Updated interval. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **409** | A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

