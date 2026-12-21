# MetricGroupsApi

All URIs are relative to *https://api.oden.app*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**deleteMetricGroup**](MetricGroupsApi.md#deleteMetricGroup) | **POST** /v2/metric_group/delete | Delete a metric group |
| [**deleteMetricGroupMappings**](MetricGroupsApi.md#deleteMetricGroupMappings) | **POST** /v2/metric_group_mappings/delete | Unmap metrics from metric groups |
| [**searchMetricGroups**](MetricGroupsApi.md#searchMetricGroups) | **POST** /v2/metric_group/search | Search metric groups |
| [**setMetricGroup**](MetricGroupsApi.md#setMetricGroup) | **POST** /v2/metric_group/set | Create or update a metric group |
| [**setMetricGroupLabels**](MetricGroupsApi.md#setMetricGroupLabels) | **POST** /v2/metric_group_labels/set | Replace a metric group&#39;s labels |
| [**setMetricGroupMappings**](MetricGroupsApi.md#setMetricGroupMappings) | **POST** /v2/metric_group_mappings/set | Map metrics into metric groups |


<a id="deleteMetricGroup"></a>
# **deleteMetricGroup**
> MetricGroup deleteMetricGroup(deleteMetricGroupRequest)

Delete a metric group

Deletes one of your organization&#39;s metric groups, identified by &#x60;id&#x60; or by &#x60;name&#x60;. Deleting also removes every metric&#39;s mapping into the group, the group&#39;s labels, and the targets defined on it. History is kept, but there is no undelete endpoint.  Returns the group as it was before deletion. A group that does not exist (or was already deleted) is a 404.  Requires an organization admin token. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.MetricGroupsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    MetricGroupsApi apiInstance = new MetricGroupsApi(defaultClient);
    DeleteMetricGroupRequest deleteMetricGroupRequest = new DeleteMetricGroupRequest(); // DeleteMetricGroupRequest | 
    try {
      MetricGroup result = apiInstance.deleteMetricGroup(deleteMetricGroupRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling MetricGroupsApi#deleteMetricGroup");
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
| **deleteMetricGroupRequest** | [**DeleteMetricGroupRequest**](DeleteMetricGroupRequest.md)|  | |

### Return type

[**MetricGroup**](MetricGroup.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The deleted metric group. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **409** | A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="deleteMetricGroupMappings"></a>
# **deleteMetricGroupMappings**
> List&lt;MetricGroupMapping&gt; deleteMetricGroupMappings(setMetricGroupMappingsRequest)

Unmap metrics from metric groups

Removes each &#x60;metric_id&#x60; from its &#x60;metric_group&#x60; (by &#x60;id&#x60; or &#x60;name&#x60;). The metric and the group themselves are not deleted. A metric that is not in the group is reported with &#x60;changed: false&#x60;, so calling this again is a no-op.  The same checks as &#x60;set_metric_group_mappings&#x60; apply (metric on a writable line of the group&#39;s organization), and the request is applied in one transaction. At most 500 mappings per request.  Requires an organization admin token. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.MetricGroupsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    MetricGroupsApi apiInstance = new MetricGroupsApi(defaultClient);
    SetMetricGroupMappingsRequest setMetricGroupMappingsRequest = new SetMetricGroupMappingsRequest(); // SetMetricGroupMappingsRequest | 
    try {
      List<MetricGroupMapping> result = apiInstance.deleteMetricGroupMappings(setMetricGroupMappingsRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling MetricGroupsApi#deleteMetricGroupMappings");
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
| **setMetricGroupMappingsRequest** | [**SetMetricGroupMappingsRequest**](SetMetricGroupMappingsRequest.md)|  | |

### Return type

[**List&lt;MetricGroupMapping&gt;**](MetricGroupMapping.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | One result per requested mapping, in request order. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **409** | A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="searchMetricGroups"></a>
# **searchMetricGroups**
> List&lt;MetricGroup&gt; searchMetricGroups(metricGroup)

Search metric groups

Search for a specific Metric Group:  - &#x60;name&#x60; - &#x60;match: unique&#x60; or omit  OR  - &#x60;id&#x60; - &#x60;match: unique&#x60; or omit  Search for all Metric Groups: - &#x60;match: all&#x60;  Each result includes the group&#39;s current &#x60;labels&#x60;. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.MetricGroupsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    MetricGroupsApi apiInstance = new MetricGroupsApi(defaultClient);
    MetricGroup metricGroup = new MetricGroup(); // MetricGroup | 
    try {
      List<MetricGroup> result = apiInstance.searchMetricGroups(metricGroup);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling MetricGroupsApi#searchMetricGroups");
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
| **metricGroup** | [**MetricGroup**](MetricGroup.md)|  | |

### Return type

[**List&lt;MetricGroup&gt;**](MetricGroup.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | A list of metric groups. |  -  |
| **409** | A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **404** | Entity not found |  -  |

<a id="setMetricGroup"></a>
# **setMetricGroup**
> MetricGroup setMetricGroup(setMetricGroupRequest)

Create or update a metric group

A metric group is your organization&#39;s name for one kind of measurement (for example \&quot;Line Speed\&quot; or \&quot;Melt Temperature\&quot;) that metrics on many lines are mapped into. Its &#x60;unit_kind_of_quantity&#x60; says what the measurement is (&#x60;VELOCITY&#x60;, &#x60;TEMPERATURE&#x60;, ...); a metric can only be mapped into a group whose kind matches the metric&#39;s unit.  **Create** (no &#x60;id&#x60;): &#x60;name&#x60; and &#x60;unit_kind_of_quantity&#x60; are required. The group is created in your organization. If your organization already has a group with exactly this &#x60;name&#x60;, it is not duplicated: with the same &#x60;unit_kind_of_quantity&#x60; it is returned (with &#x60;description&#x60; applied when you sent one), and with a different &#x60;unit_kind_of_quantity&#x60; the request is a 409. Calling create again is therefore safe.  **Update** (with &#x60;id&#x60;): fields you omit keep their current value. A group cannot be moved to another organization. Renaming onto the name of another of the organization&#39;s groups is a 409. Changing &#x60;unit_kind_of_quantity&#x60; clears the unit of every metric mapped into the group, because those units no longer match.  Labels are not changed here; use &#x60;set_metric_group_labels&#x60;. The response includes the group&#39;s current labels.  Requires an organization admin token. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.MetricGroupsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    MetricGroupsApi apiInstance = new MetricGroupsApi(defaultClient);
    SetMetricGroupRequest setMetricGroupRequest = new SetMetricGroupRequest(); // SetMetricGroupRequest | 
    try {
      MetricGroup result = apiInstance.setMetricGroup(setMetricGroupRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling MetricGroupsApi#setMetricGroup");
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
| **setMetricGroupRequest** | [**SetMetricGroupRequest**](SetMetricGroupRequest.md)|  | |

### Return type

[**MetricGroup**](MetricGroup.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The metric group after set. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **409** | The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="setMetricGroupLabels"></a>
# **setMetricGroupLabels**
> MetricGroup setMetricGroupLabels(setMetricGroupLabelsRequest)

Replace a metric group&#39;s labels

Labels tell the platform what a metric group means for a line, for example which group is a line&#39;s &#x60;PERFORMANCE&#x60; (speed), &#x60;PRODUCTION&#x60; (output count) or &#x60;QUALITY&#x60; measure.  **This replaces the group&#39;s whole label set.** Labels you leave out are removed, and &#x60;labels: []&#x60; clears them all. To add one label, read the current labels with &#x60;search_metric_groups&#x60; and send them back together with the new one.  &#x60;priority&#x60; is required (an integer of 1 or more) for &#x60;COST&#x60;, &#x60;COST_TARGET&#x60;, &#x60;CYCLE_TIME&#x60;, &#x60;MATERIAL&#x60;, &#x60;PERFORMANCE&#x60;, &#x60;PRODUCTION&#x60; and &#x60;QUALITY&#x60;, and optional for the others. When a line has metrics in several groups with the same label, the group with the lowest priority number wins. Within an organization each (label, priority) pair can be held by only one group; taking a pair another group holds is a 409 that names that group.  Requires an organization admin token. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.MetricGroupsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    MetricGroupsApi apiInstance = new MetricGroupsApi(defaultClient);
    SetMetricGroupLabelsRequest setMetricGroupLabelsRequest = new SetMetricGroupLabelsRequest(); // SetMetricGroupLabelsRequest | 
    try {
      MetricGroup result = apiInstance.setMetricGroupLabels(setMetricGroupLabelsRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling MetricGroupsApi#setMetricGroupLabels");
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
| **setMetricGroupLabelsRequest** | [**SetMetricGroupLabelsRequest**](SetMetricGroupLabelsRequest.md)|  | |

### Return type

[**MetricGroup**](MetricGroup.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The metric group with its new labels. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **409** | The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="setMetricGroupMappings"></a>
# **setMetricGroupMappings**
> List&lt;MetricGroupMapping&gt; setMetricGroupMappings(setMetricGroupMappingsRequest)

Map metrics into metric groups

Maps each &#x60;metric_id&#x60; into its &#x60;metric_group&#x60; (by &#x60;id&#x60; or &#x60;name&#x60;). A metric may belong to several groups; existing mappings are kept and reported with &#x60;changed: false&#x60;, so calling this again is a no-op.  Every metric must be an active metric on a line of the group&#39;s organization that you can write to, and a metric that has a unit must have one whose kind matches the group&#39;s &#x60;unit_kind_of_quantity&#x60;. The whole request is checked before anything is written, then applied in one transaction: either every mapping is made or none is. At most 500 mappings per request.  Requires an organization admin token. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.MetricGroupsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    MetricGroupsApi apiInstance = new MetricGroupsApi(defaultClient);
    SetMetricGroupMappingsRequest setMetricGroupMappingsRequest = new SetMetricGroupMappingsRequest(); // SetMetricGroupMappingsRequest | 
    try {
      List<MetricGroupMapping> result = apiInstance.setMetricGroupMappings(setMetricGroupMappingsRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling MetricGroupsApi#setMetricGroupMappings");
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
| **setMetricGroupMappingsRequest** | [**SetMetricGroupMappingsRequest**](SetMetricGroupMappingsRequest.md)|  | |

### Return type

[**List&lt;MetricGroupMapping&gt;**](MetricGroupMapping.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | One result per requested mapping, in request order. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **409** | A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

