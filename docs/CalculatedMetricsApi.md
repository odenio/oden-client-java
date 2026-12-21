# CalculatedMetricsApi

All URIs are relative to *https://api.oden.app*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**deleteCalculatedMetric**](CalculatedMetricsApi.md#deleteCalculatedMetric) | **POST** /v2/calculated_metric/delete | Delete a calculated metric |
| [**searchCalculatedMetrics**](CalculatedMetricsApi.md#searchCalculatedMetrics) | **POST** /v2/calculated_metric/search | Search calculated metrics on a line |
| [**setCalculatedMetric**](CalculatedMetricsApi.md#setCalculatedMetric) | **POST** /v2/calculated_metric/set | Create or update a calculated metric |


<a id="deleteCalculatedMetric"></a>
# **deleteCalculatedMetric**
> CalculatedMetric deleteCalculatedMetric(deleteCalculatedMetricRequest)

Delete a calculated metric

Deletes the calculated metric &#x60;id&#x60; from &#x60;line&#x60; (both required) and returns it as it was. A metric that is not on that line is reported as not found.  Requires an Oden admin token and write access to the line. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.CalculatedMetricsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    CalculatedMetricsApi apiInstance = new CalculatedMetricsApi(defaultClient);
    DeleteCalculatedMetricRequest deleteCalculatedMetricRequest = new DeleteCalculatedMetricRequest(); // DeleteCalculatedMetricRequest | 
    try {
      CalculatedMetric result = apiInstance.deleteCalculatedMetric(deleteCalculatedMetricRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling CalculatedMetricsApi#deleteCalculatedMetric");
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
| **deleteCalculatedMetricRequest** | [**DeleteCalculatedMetricRequest**](DeleteCalculatedMetricRequest.md)|  | |

### Return type

[**CalculatedMetric**](CalculatedMetric.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The deleted calculated metric. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="searchCalculatedMetrics"></a>
# **searchCalculatedMetrics**
> List&lt;CalculatedMetric&gt; searchCalculatedMetrics(searchCalculatedMetricsRequest)

Search calculated metrics on a line

Returns the calculated metrics defined on the machines of one &#x60;line&#x60; (required; by &#x60;id&#x60;, or by &#x60;name&#x60; plus &#x60;factory&#x60;). Pass &#x60;name&#x60; to return only the calculated metric with that exact name.  A calculated metric evaluates &#x60;formula&#x60; over its &#x60;components&#x60;; each component binds a formula variable (&#x60;variable_name&#x60;) to a metric (&#x60;metric_name&#x60;) on a machine of the same line.  Requires read access to the line. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.CalculatedMetricsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    CalculatedMetricsApi apiInstance = new CalculatedMetricsApi(defaultClient);
    SearchCalculatedMetricsRequest searchCalculatedMetricsRequest = new SearchCalculatedMetricsRequest(); // SearchCalculatedMetricsRequest | 
    try {
      List<CalculatedMetric> result = apiInstance.searchCalculatedMetrics(searchCalculatedMetricsRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling CalculatedMetricsApi#searchCalculatedMetrics");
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
| **searchCalculatedMetricsRequest** | [**SearchCalculatedMetricsRequest**](SearchCalculatedMetricsRequest.md)|  | |

### Return type

[**List&lt;CalculatedMetric&gt;**](CalculatedMetric.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The matching calculated metrics. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **409** | A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="setCalculatedMetric"></a>
# **setCalculatedMetric**
> CalculatedMetric setCalculatedMetric(setCalculatedMetricRequest)

Create or update a calculated metric

&#x60;line&#x60; is always required, and every machine and metric the request names must be on that line.  **Create** (no &#x60;id&#x60;): &#x60;machine&#x60;, &#x60;name&#x60;, &#x60;formula&#x60; and &#x60;components&#x60; are required. &#x60;name&#x60; must not already be used by a metric on that machine (409 otherwise; pass the existing metric&#39;s &#x60;id&#x60; to update it instead).  **Update** (with &#x60;id&#x60;): the calculated metric must be on &#x60;line&#x60;. Fields you omit keep their current value; &#x60;components&#x60;, when given, replaces the whole list. &#x60;machine&#x60; may be omitted, and if given must be the metric&#39;s current machine (calculated metrics cannot be moved).  Each component binds &#x60;variable_name&#x60; (as used in &#x60;formula&#x60;) to the metric &#x60;metric_name&#x60; on &#x60;machine&#x60;, which defaults to the calculated metric&#39;s own machine. Variable names must be unique, there may be at most 30 components, and &#x60;formula&#x60; may be at most 512 bytes. Historical values are not backfilled.  Requires an Oden admin token and write access to the line. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.CalculatedMetricsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    CalculatedMetricsApi apiInstance = new CalculatedMetricsApi(defaultClient);
    SetCalculatedMetricRequest setCalculatedMetricRequest = new SetCalculatedMetricRequest(); // SetCalculatedMetricRequest | 
    try {
      CalculatedMetric result = apiInstance.setCalculatedMetric(setCalculatedMetricRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling CalculatedMetricsApi#setCalculatedMetric");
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
| **setCalculatedMetricRequest** | [**SetCalculatedMetricRequest**](SetCalculatedMetricRequest.md)|  | |

### Return type

[**CalculatedMetric**](CalculatedMetric.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The calculated metric after set. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **409** | The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

