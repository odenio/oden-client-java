# WindowedMetricsApi

All URIs are relative to *https://api.oden.app*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**deleteWindowedMetric**](WindowedMetricsApi.md#deleteWindowedMetric) | **POST** /v2/windowed_metric/delete | Delete a windowed metric |
| [**searchWindowedMetricTemplateFunctions**](WindowedMetricsApi.md#searchWindowedMetricTemplateFunctions) | **POST** /v2/windowed_metric_template_function/search | List windowed metric template functions |
| [**searchWindowedMetrics**](WindowedMetricsApi.md#searchWindowedMetrics) | **POST** /v2/windowed_metric/search | Search windowed metrics on a line |


<a id="deleteWindowedMetric"></a>
# **deleteWindowedMetric**
> WindowedMetric deleteWindowedMetric(deleteCalculatedMetricRequest)

Delete a windowed metric

Deletes the windowed metric &#x60;id&#x60; from &#x60;line&#x60; (both required) and returns it as it was. A metric that is not on that line is reported as not found. If it changed between being read and being deleted the request fails with 409; retry it.  Requires an Oden admin token and write access to the line. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.WindowedMetricsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    WindowedMetricsApi apiInstance = new WindowedMetricsApi(defaultClient);
    DeleteCalculatedMetricRequest deleteCalculatedMetricRequest = new DeleteCalculatedMetricRequest(); // DeleteCalculatedMetricRequest | 
    try {
      WindowedMetric result = apiInstance.deleteWindowedMetric(deleteCalculatedMetricRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling WindowedMetricsApi#deleteWindowedMetric");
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

[**WindowedMetric**](WindowedMetric.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The deleted windowed metric. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **409** | The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="searchWindowedMetricTemplateFunctions"></a>
# **searchWindowedMetricTemplateFunctions**
> List&lt;WindowedMetricTemplateFunction&gt; searchWindowedMetricTemplateFunctions(searchWindowedMetricTemplateFunctionsRequest)

List windowed metric template functions

Returns the template functions a windowed metric&#39;s &#x60;template_name&#x60; can refer to, with the variables each one takes. These are global, not per organization. Pass &#x60;name&#x60; to return only that function; omit it to list all. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.WindowedMetricsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    WindowedMetricsApi apiInstance = new WindowedMetricsApi(defaultClient);
    SearchWindowedMetricTemplateFunctionsRequest searchWindowedMetricTemplateFunctionsRequest = new SearchWindowedMetricTemplateFunctionsRequest(); // SearchWindowedMetricTemplateFunctionsRequest | 
    try {
      List<WindowedMetricTemplateFunction> result = apiInstance.searchWindowedMetricTemplateFunctions(searchWindowedMetricTemplateFunctionsRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling WindowedMetricsApi#searchWindowedMetricTemplateFunctions");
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
| **searchWindowedMetricTemplateFunctionsRequest** | [**SearchWindowedMetricTemplateFunctionsRequest**](SearchWindowedMetricTemplateFunctionsRequest.md)|  | |

### Return type

[**List&lt;WindowedMetricTemplateFunction&gt;**](WindowedMetricTemplateFunction.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The matching template functions. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="searchWindowedMetrics"></a>
# **searchWindowedMetrics**
> List&lt;WindowedMetric&gt; searchWindowedMetrics(searchCalculatedMetricsRequest)

Search windowed metrics on a line

Returns the windowed metrics defined on the machines of one &#x60;line&#x60; (required; by &#x60;id&#x60;, or by &#x60;name&#x60; plus &#x60;factory&#x60;). Pass &#x60;name&#x60; to return only the windowed metric with that exact name.  A windowed metric evaluates either a template function (&#x60;template_name&#x60;, see &#x60;search_windowed_metric_template_functions&#x60;) or a JavaScript &#x60;formula&#x60; over a sliding window of its &#x60;source_metrics&#x60;. Windowed metrics are deprecated: existing ones can be read and deleted, but new ones cannot be created or changed. Use OQL instead.  Requires read access to the line. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.WindowedMetricsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    WindowedMetricsApi apiInstance = new WindowedMetricsApi(defaultClient);
    SearchCalculatedMetricsRequest searchCalculatedMetricsRequest = new SearchCalculatedMetricsRequest(); // SearchCalculatedMetricsRequest | 
    try {
      List<WindowedMetric> result = apiInstance.searchWindowedMetrics(searchCalculatedMetricsRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling WindowedMetricsApi#searchWindowedMetrics");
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

[**List&lt;WindowedMetric&gt;**](WindowedMetric.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The matching windowed metrics. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **409** | A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

