# ShiftsApi

All URIs are relative to *https://api.oden.app*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**deleteShiftGroup**](ShiftsApi.md#deleteShiftGroup) | **POST** /v2/shift_group/delete | Delete a shift group and its shifts |
| [**searchShiftGroups**](ShiftsApi.md#searchShiftGroups) | **POST** /v2/shift_group/search | Search shift groups by id, line, or factory |
| [**setShiftGroup**](ShiftsApi.md#setShiftGroup) | **POST** /v2/shift_group/set | Create or update a shift group, its lines, and its shifts |


<a id="deleteShiftGroup"></a>
# **deleteShiftGroup**
> DeleteShiftGroup200Response deleteShiftGroup(deleteShiftGroupRequest)

Delete a shift group and its shifts

Permanently deletes the shift group with &#x60;id&#x60;, together with its shifts. Its lines no longer have those shifts. Not reversible; find the id with &#x60;search_shift_groups&#x60;.  Requires an organization admin token and write access to the group&#39;s factory and lines. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.ShiftsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    ShiftsApi apiInstance = new ShiftsApi(defaultClient);
    DeleteShiftGroupRequest deleteShiftGroupRequest = new DeleteShiftGroupRequest(); // DeleteShiftGroupRequest | 
    try {
      DeleteShiftGroup200Response result = apiInstance.deleteShiftGroup(deleteShiftGroupRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ShiftsApi#deleteShiftGroup");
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
| **deleteShiftGroupRequest** | [**DeleteShiftGroupRequest**](DeleteShiftGroupRequest.md)|  | |

### Return type

[**DeleteShiftGroup200Response**](DeleteShiftGroup200Response.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The shift group was deleted. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="searchShiftGroups"></a>
# **searchShiftGroups**
> List&lt;ShiftGroup&gt; searchShiftGroups(searchShiftGroupsRequest)

Search shift groups by id, line, or factory

Returns shift groups with their lines and shifts. A shift group belongs to a factory, lists the lines it applies to and the ISO weekdays it covers (1 &#x3D; Monday through 7 &#x3D; Sunday), and contains shifts: named blocks of time with a start hour and minute and a length in minutes, in the factory&#39;s &#x60;timezone&#x60;.  Supply one of: - &#x60;id&#x60;: one shift group. - &#x60;line&#x60; (by &#x60;id&#x60;, or by &#x60;name&#x60; plus &#x60;factory&#x60;): the groups assigned   to that line. - &#x60;factory&#x60; (by &#x60;id&#x60; or &#x60;name&#x60;): every group in the factory, including   groups assigned to no lines.  &#x60;name&#x60; narrows the result to an exact group name. Returns an empty list when nothing matches (an unknown &#x60;id&#x60; is a 404).  Requires read access to the line, or to the factory. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.ShiftsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    ShiftsApi apiInstance = new ShiftsApi(defaultClient);
    SearchShiftGroupsRequest searchShiftGroupsRequest = new SearchShiftGroupsRequest(); // SearchShiftGroupsRequest | 
    try {
      List<ShiftGroup> result = apiInstance.searchShiftGroups(searchShiftGroupsRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ShiftsApi#searchShiftGroups");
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
| **searchShiftGroupsRequest** | [**SearchShiftGroupsRequest**](SearchShiftGroupsRequest.md)|  | |

### Return type

[**List&lt;ShiftGroup&gt;**](ShiftGroup.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The matching shift groups, ordered by id. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **409** | A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="setShiftGroup"></a>
# **setShiftGroup**
> ShiftGroup setShiftGroup(shiftGroup)

Create or update a shift group, its lines, and its shifts

Creates or updates a shift group in a factory, including the lines it applies to and the shifts it contains. Omitted fields keep their current value.  **Which group**: with &#x60;id&#x60;, that group is updated; &#x60;factory&#x60; may be omitted, and if given must be the group&#39;s factory (a group cannot be moved). Without &#x60;id&#x60;, &#x60;factory&#x60; is required and the group is found by &#x60;name&#x60; in that factory: if one exists it is updated, otherwise a new group is created, which needs &#x60;name&#x60; and &#x60;days&#x60;. Repeating a create is therefore safe.  **lines**: when given, replaces the group&#39;s lines (an empty list removes them all). Each entry is a line of the group&#39;s factory, by &#x60;id&#x60; or &#x60;name&#x60;; other line fields are ignored.  **shifts**: when given, is the group&#39;s complete list of shifts. An entry with &#x60;id&#x60;, or with the &#x60;name&#x60; of an existing shift of the group, updates that shift (its omitted fields are kept); any other entry creates a shift and needs &#x60;name&#x60;, &#x60;start_hour&#x60; and &#x60;length_minutes&#x60;. Existing shifts not in the list are deleted, so &#x60;[]&#x60; removes them all. Shift names must be unique within the group and at most one shift may be &#x60;first_shift&#x60;.  &#x60;days&#x60; are ISO weekdays, 1 &#x3D; Monday through 7 &#x3D; Sunday. A line can belong to at most one &#x60;primary&#x60; group, so a primary group cannot take a line that is already in another primary group (400).  Renaming a group onto the name of another group in the same factory is a 409.  Requires an organization admin token and write access to the factory and to every line the group applies to before or after the change. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.ShiftsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    ShiftsApi apiInstance = new ShiftsApi(defaultClient);
    ShiftGroup shiftGroup = new ShiftGroup(); // ShiftGroup | 
    try {
      ShiftGroup result = apiInstance.setShiftGroup(shiftGroup);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ShiftsApi#setShiftGroup");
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
| **shiftGroup** | [**ShiftGroup**](ShiftGroup.md)|  | |

### Return type

[**ShiftGroup**](ShiftGroup.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The shift group after set. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **409** | The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

