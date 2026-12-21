# TargetsApi

All URIs are relative to *https://api.oden.app*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**bulkSetTargets**](TargetsApi.md#bulkSetTargets) | **POST** /v2/targets/set | Create or update many metric targets at once |
| [**deleteTarget**](TargetsApi.md#deleteTarget) | **POST** /v2/target/delete | Delete a metric target |
| [**searchTargets**](TargetsApi.md#searchTargets) | **POST** /v2/target/search | Search metric targets |
| [**setPerformanceTarget**](TargetsApi.md#setPerformanceTarget) | **POST** /v2/performance_target/set | Create or update a line&#39;s performance (rate) target for a product |
| [**setTarget**](TargetsApi.md#setTarget) | **POST** /v2/target/set | Create or update a metric target |


<a id="bulkSetTargets"></a>
# **bulkSetTargets**
> List&lt;Target&gt; bulkSetTargets(bulkSetTargetsRequest)

Create or update many metric targets at once

Create or update up to 500 Targets in one request. Each item in &#x60;targets&#x60; takes the same fields as &#x60;target/set&#x60; (&#x60;line&#x60;, &#x60;metric_group&#x60;, &#x60;product&#x60;, &#x60;target_value&#x60;, &#x60;lsl&#x60;, &#x60;usl&#x60;, all required), and an existing target for the same line, metric group, and product is updated in place.  The request is **all-or-nothing**: every item is resolved and checked before anything is written, and the writes run in one transaction. If any item is invalid, refers to something that does not exist, or is on a line the caller cannot write, the request fails with that item&#39;s error, the error message names the item&#39;s index, and no target is changed.  Unlike &#x60;target/set&#x60;, this endpoint never creates products: every &#x60;product&#x60; must already exist. A product that is not yet mapped to the item&#39;s line is mapped to it as a side effect of setting the target.  Requires an organization admin with write access to every line in the request. Each item&#39;s metric group and product must belong to the same organization as its line.  The response lists the resulting targets in request order. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.TargetsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    TargetsApi apiInstance = new TargetsApi(defaultClient);
    BulkSetTargetsRequest bulkSetTargetsRequest = new BulkSetTargetsRequest(); // BulkSetTargetsRequest | 
    try {
      List<Target> result = apiInstance.bulkSetTargets(bulkSetTargetsRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling TargetsApi#bulkSetTargets");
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
| **bulkSetTargetsRequest** | [**BulkSetTargetsRequest**](BulkSetTargetsRequest.md)|  | |

### Return type

[**List&lt;Target&gt;**](Target.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The resulting targets, in request order. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **404** | Entity not found |  -  |
| **409** | A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="deleteTarget"></a>
# **deleteTarget**
> Target deleteTarget(target)

Delete a metric target

Delete the Target for one &#x60;line&#x60;, &#x60;metric_group&#x60;, and &#x60;product&#x60;. All three are required, and each may be identified the same way as in &#x60;target/set&#x60; (any unique identifier from its &#x60;search&#x60; endpoint). &#x60;target_value&#x60;, &#x60;lsl&#x60;, &#x60;usl&#x60;, and &#x60;match&#x60; are ignored.  - The product, its mapping to the line, and the metric group are not changed. - Fails with 404 if any of the three does not exist in the line&#39;s organization, or if no target is set   for that combination. Deleting an already-deleted target therefore returns 404.  Requires an organization admin with write access to the line. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.TargetsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    TargetsApi apiInstance = new TargetsApi(defaultClient);
    Target target = new Target(); // Target | 
    try {
      Target result = apiInstance.deleteTarget(target);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling TargetsApi#deleteTarget");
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
| **target** | [**Target**](Target.md)|  | |

### Return type

[**Target**](Target.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The deleted target. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **404** | Entity not found |  -  |
| **409** | A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="searchTargets"></a>
# **searchTargets**
> List&lt;Target&gt; searchTargets(target)

Search metric targets

Search for a Target by &#x60;line&#x60;, &#x60;metric_group&#x60;, and &#x60;product&#x60;. For each of these inputs, any of their unique indentifiers (as described in their &#x60;search&#x60; endpoint) may be used. See examples. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.TargetsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    TargetsApi apiInstance = new TargetsApi(defaultClient);
    Target target = new Target(); // Target | 
    try {
      List<Target> result = apiInstance.searchTargets(target);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling TargetsApi#searchTargets");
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
| **target** | [**Target**](Target.md)|  | |

### Return type

[**List&lt;Target&gt;**](Target.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | A list of targets. |  -  |
| **409** | A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **404** | Entity not found |  -  |

<a id="setPerformanceTarget"></a>
# **setPerformanceTarget**
> Target setPerformanceTarget(setPerformanceTargetRequest)

Create or update a line&#39;s performance (rate) target for a product

Create or update the Target for a product on the metric group a line uses for performance (its rate metric, the metric group labelled &#x60;performance&#x60; with the highest priority on that line). Use this when you know the target rate but not which metric group the line uses for it; otherwise use &#x60;target/set&#x60;.  - &#x60;line&#x60;, &#x60;product&#x60;, and &#x60;target_value&#x60; are required. - &#x60;lsl&#x60; defaults to 90% of &#x60;target_value&#x60; and &#x60;usl&#x60; to 110% of it. After defaults are applied,   &#x60;lsl &lt;&#x3D; target_value &lt;&#x3D; usl&#x60; must hold (so a negative &#x60;target_value&#x60; needs explicit limits). - The product must already exist. A product that is not yet mapped to the line is mapped to it as a   side effect. - Fails with 404 if the line has no performance metric group. - Setting the same values again changes nothing.  Requires an organization admin with write access to the line. The product must belong to the line&#39;s organization. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.TargetsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    TargetsApi apiInstance = new TargetsApi(defaultClient);
    SetPerformanceTargetRequest setPerformanceTargetRequest = new SetPerformanceTargetRequest(); // SetPerformanceTargetRequest | 
    try {
      Target result = apiInstance.setPerformanceTarget(setPerformanceTargetRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling TargetsApi#setPerformanceTarget");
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
| **setPerformanceTargetRequest** | [**SetPerformanceTargetRequest**](SetPerformanceTargetRequest.md)|  | |

### Return type

[**Target**](Target.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The resulting target, including the performance metric group it was set on. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **404** | Entity not found |  -  |
| **409** | A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="setTarget"></a>
# **setTarget**
> Target setTarget(target)

Create or update a metric target

Create or update a Target.  First the endpoint will search for a Target by &#x60;metric_group&#x60;, &#x60;product&#x60;, and &#x60;line&#x60;: - If the target does not exist a new target is created. - If the product or its mapping to the given line does not exist, they will be created. - If a target exists but with different parameters, it will be updated. - If the target exists with all the same parameters nothing is done.  &#x60;line&#x60;, &#x60;metric_group&#x60;, &#x60;product&#x60;, &#x60;target_value&#x60;, &#x60;lsl&#x60;, and &#x60;usl&#x60; are all required.  Requires an organization admin with write access to the line. The line, metric group, and product must all belong to the line&#39;s organization (the caller&#39;s organization unless the caller is an Oden admin). The product and mapping that may be created are created in that organization, on that line only. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.TargetsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    TargetsApi apiInstance = new TargetsApi(defaultClient);
    Target target = new Target(); // Target | 
    try {
      Target result = apiInstance.setTarget(target);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling TargetsApi#setTarget");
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
| **target** | [**Target**](Target.md)|  | |

### Return type

[**Target**](Target.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Updated target. |  -  |
| **409** | A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **404** | Entity not found |  -  |

