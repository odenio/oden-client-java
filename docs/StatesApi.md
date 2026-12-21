# StatesApi

All URIs are relative to *https://api.oden.app*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**deleteStateCategory**](StatesApi.md#deleteStateCategory) | **POST** /v2/state_category/delete | Delete a state category |
| [**deleteStateReasons**](StatesApi.md#deleteStateReasons) | **POST** /v2/state_reason/delete | Remove a state reason from one or more lines |
| [**searchStateCategories**](StatesApi.md#searchStateCategories) | **POST** /v2/state_category/search | Search state categories |
| [**searchStateReasons**](StatesApi.md#searchStateReasons) | **POST** /v2/state_reason/search | Search state reasons on one or more lines |
| [**setStateCategory**](StatesApi.md#setStateCategory) | **POST** /v2/state_category/set | Create or update a state category |
| [**setStateReasons**](StatesApi.md#setStateReasons) | **POST** /v2/state_reason/set | Create a state reason on one or more lines |
| [**updateStateReasons**](StatesApi.md#updateStateReasons) | **POST** /v2/state_reason/update | Rename, activate or deactivate a state reason on one or more lines |


<a id="deleteStateCategory"></a>
# **deleteStateCategory**
> StateCategoryDetail deleteStateCategory(stateCategory)

Delete a state category

Permanently deletes one of your organization&#39;s own state categories, named by &#x60;id&#x60; or by &#x60;name&#x60;. Oden&#39;s built-in categories cannot be deleted (400), and a category of another organization is reported as not found.  Only a category that nothing refers to can be deleted. A category that has ever had state reasons (including ones since removed with &#x60;delete_state_reasons&#x60;), labeled states, or state duration thresholds is kept, and the call returns 409; deactivate it instead with &#x60;set_state_category&#x60; and &#x60;active: false&#x60;, which hides it from operators without losing history. Reasons are never deleted as a side effect.  Deleting is not repeatable: once the category is gone, a second call returns 404. Returns the deleted category.  Requires an organization admin token. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.StatesApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    StatesApi apiInstance = new StatesApi(defaultClient);
    StateCategory stateCategory = new StateCategory(); // StateCategory | 
    try {
      StateCategoryDetail result = apiInstance.deleteStateCategory(stateCategory);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling StatesApi#deleteStateCategory");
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
| **stateCategory** | [**StateCategory**](StateCategory.md)|  | |

### Return type

[**StateCategoryDetail**](StateCategoryDetail.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The deleted state category. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **409** | The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="deleteStateReasons"></a>
# **deleteStateReasons**
> List&lt;StateReasonDetail&gt; deleteStateReasons(deleteStateReasonsRequest)

Remove a state reason from one or more lines

Removes the reason &#x60;name&#x60; under &#x60;category&#x60; from every line in &#x60;lines&#x60;. States already labeled with it keep their label; the reason is just no longer defined on the line. To hide a reason while keeping it, use &#x60;update_state_reasons&#x60; with &#x60;active: false&#x60; instead.  Lines that do not have the reason are skipped, so calling this again is a no-op. Returns the reasons that were removed, in request order (empty when there was nothing to remove).  &#x60;category&#x60; may be given by &#x60;id&#x60; or &#x60;name&#x60;, and may be one of Oden&#39;s built-in categories; only reasons on your own lines are removed.  Requires an organization admin token and write access to every line. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.StatesApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    StatesApi apiInstance = new StatesApi(defaultClient);
    DeleteStateReasonsRequest deleteStateReasonsRequest = new DeleteStateReasonsRequest(); // DeleteStateReasonsRequest | 
    try {
      List<StateReasonDetail> result = apiInstance.deleteStateReasons(deleteStateReasonsRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling StatesApi#deleteStateReasons");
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
| **deleteStateReasonsRequest** | [**DeleteStateReasonsRequest**](DeleteStateReasonsRequest.md)|  | |

### Return type

[**List&lt;StateReasonDetail&gt;**](StateReasonDetail.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The state reasons that were removed. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="searchStateCategories"></a>
# **searchStateCategories**
> List&lt;StateCategoryDetail&gt; searchStateCategories(stateCategorySearch)

Search state categories

Returns the state categories available to your organization, including Oden&#39;s built-in ones. Filter by &#x60;id&#x60; or &#x60;name&#x60;; omit both to list all. Built-in categories have no &#x60;organization&#x60; and cannot be modified.  &#x60;type&#x60; summarises how the platform treats time in the category: - &#x60;uptime&#x60;: producing good product - &#x60;scrapping&#x60;: running but not producing good product - &#x60;planned_downtime&#x60;, &#x60;unplanned_downtime&#x60;: not running 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.StatesApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    StatesApi apiInstance = new StatesApi(defaultClient);
    StateCategorySearch stateCategorySearch = new StateCategorySearch(); // StateCategorySearch | 
    try {
      List<StateCategoryDetail> result = apiInstance.searchStateCategories(stateCategorySearch);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling StatesApi#searchStateCategories");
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
| **stateCategorySearch** | [**StateCategorySearch**](StateCategorySearch.md)|  | |

### Return type

[**List&lt;StateCategoryDetail&gt;**](StateCategoryDetail.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The matching state categories. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="searchStateReasons"></a>
# **searchStateReasons**
> List&lt;StateReasonDetail&gt; searchStateReasons(stateReasonSearch)

Search state reasons on one or more lines

Returns the state reasons defined on every line in &#x60;lines&#x60; (required; each by &#x60;id&#x60;, or by &#x60;name&#x60; plus &#x60;factory&#x60;), optionally restricted to one &#x60;category&#x60; (by &#x60;id&#x60; or &#x60;name&#x60;). Each result names its line, so one request can audit a whole fleet. Inactive reasons are included, with &#x60;active: false&#x60;. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.StatesApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    StatesApi apiInstance = new StatesApi(defaultClient);
    StateReasonSearch stateReasonSearch = new StateReasonSearch(); // StateReasonSearch | 
    try {
      List<StateReasonDetail> result = apiInstance.searchStateReasons(stateReasonSearch);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling StatesApi#searchStateReasons");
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
| **stateReasonSearch** | [**StateReasonSearch**](StateReasonSearch.md)|  | |

### Return type

[**List&lt;StateReasonDetail&gt;**](StateReasonDetail.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The matching state reasons. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="setStateCategory"></a>
# **setStateCategory**
> StateCategoryDetail setStateCategory(stateCategorySet)

Create or update a state category

**Create** (no &#x60;id&#x60;): &#x60;name&#x60; and &#x60;type&#x60; are required. If a category with that &#x60;name&#x60; already exists for your organization and has the same &#x60;type&#x60;, it is returned unchanged; a different &#x60;type&#x60; is a 409.  **Update** (with &#x60;id&#x60;): fields you omit keep their current value. Built-in categories (no organization) cannot be updated.  Requires an organization admin token. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.StatesApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    StatesApi apiInstance = new StatesApi(defaultClient);
    StateCategorySet stateCategorySet = new StateCategorySet(); // StateCategorySet | 
    try {
      StateCategoryDetail result = apiInstance.setStateCategory(stateCategorySet);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling StatesApi#setStateCategory");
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
| **stateCategorySet** | [**StateCategorySet**](StateCategorySet.md)|  | |

### Return type

[**StateCategoryDetail**](StateCategoryDetail.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The state category after set. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **409** | The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="setStateReasons"></a>
# **setStateReasons**
> List&lt;StateReasonDetail&gt; setStateReasons(stateReasonSet)

Create a state reason on one or more lines

Ensures the reason &#x60;name&#x60; exists under &#x60;category&#x60; on every line in &#x60;lines&#x60;. Lines that already have it are returned as they are; the rest are created in one transaction. The response has one entry per line, in request order, so calling this again is a no-op.  &#x60;category&#x60; may be given by &#x60;id&#x60; or &#x60;name&#x60; and must be one of your organization&#39;s own categories; Oden&#39;s built-in categories are read-only. &#x60;active&#x60; defaults to true and also re-activates an existing inactive reason (or deactivates with &#x60;false&#x60;).  Requires an organization admin token and write access to every line. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.StatesApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    StatesApi apiInstance = new StatesApi(defaultClient);
    StateReasonSet stateReasonSet = new StateReasonSet(); // StateReasonSet | 
    try {
      List<StateReasonDetail> result = apiInstance.setStateReasons(stateReasonSet);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling StatesApi#setStateReasons");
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
| **stateReasonSet** | [**StateReasonSet**](StateReasonSet.md)|  | |

### Return type

[**List&lt;StateReasonDetail&gt;**](StateReasonDetail.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The state reason on each requested line. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **409** | The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="updateStateReasons"></a>
# **updateStateReasons**
> List&lt;StateReasonDetail&gt; updateStateReasons(updateStateReasonsRequest)

Rename, activate or deactivate a state reason on one or more lines

Changes the existing reason &#x60;name&#x60; under &#x60;category&#x60; on every line in &#x60;lines&#x60;: &#x60;new_name&#x60; renames it, and &#x60;active&#x60; activates (&#x60;true&#x60;) or deactivates (&#x60;false&#x60;) it. Give at least one of the two; fields you omit keep each line&#39;s current value. Deactivated reasons stay on the line and in history but are no longer offered to operators.  Every line must already have the reason (create it with &#x60;set_state_reasons&#x60;); a line without it is a 404 and nothing is changed. A line that already has a reason called &#x60;new_name&#x60; under the category, besides the one being renamed, is a 409.  Calling this again is a no-op: a line whose reason already carries &#x60;new_name&#x60; (and no longer &#x60;name&#x60;) counts as renamed, and lines already in the requested state are returned unchanged. The response has one entry per line, in request order. Lines are updated one at a time, so if the call fails part way, call it again to finish.  &#x60;category&#x60; may be given by &#x60;id&#x60; or &#x60;name&#x60;, and may be one of Oden&#39;s built-in categories; only reasons on your own lines are changed.  Requires an organization admin token and write access to every line. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.StatesApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    StatesApi apiInstance = new StatesApi(defaultClient);
    UpdateStateReasonsRequest updateStateReasonsRequest = new UpdateStateReasonsRequest(); // UpdateStateReasonsRequest | 
    try {
      List<StateReasonDetail> result = apiInstance.updateStateReasons(updateStateReasonsRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling StatesApi#updateStateReasons");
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
| **updateStateReasonsRequest** | [**UpdateStateReasonsRequest**](UpdateStateReasonsRequest.md)|  | |

### Return type

[**List&lt;StateReasonDetail&gt;**](StateReasonDetail.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The state reason on each requested line after the update. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **409** | The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

