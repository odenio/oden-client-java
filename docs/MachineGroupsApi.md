# MachineGroupsApi

All URIs are relative to *https://api.oden.app*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**searchDevices**](MachineGroupsApi.md#searchDevices) | **POST** /v2/device/search | Search devices |
| [**searchFactories**](MachineGroupsApi.md#searchFactories) | **POST** /v2/factory/search | Search factories |
| [**searchLines**](MachineGroupsApi.md#searchLines) | **POST** /v2/line/search | Search production lines |
| [**searchMachines**](MachineGroupsApi.md#searchMachines) | **POST** /v2/machine/search | List the machines on a line |
| [**setDevice**](MachineGroupsApi.md#setDevice) | **POST** /v2/device/set | Create or update a device |
| [**setFactory**](MachineGroupsApi.md#setFactory) | **POST** /v2/factory/set | Create or update a factory |
| [**setLine**](MachineGroupsApi.md#setLine) | **POST** /v2/line/set | Create or update a production line |
| [**setMachine**](MachineGroupsApi.md#setMachine) | **POST** /v2/machine/set | Create or update a machine on a line |


<a id="searchDevices"></a>
# **searchDevices**
> List&lt;Device&gt; searchDevices(searchDevicesRequest)

Search devices

Returns devices (the data sources machines read tags from) in your organization. Filter by &#x60;id&#x60;, by &#x60;factory&#x60; (by &#x60;id&#x60; or &#x60;name&#x60;), or by &#x60;display_name&#x60;; omit all to list every device you can read. Devices in factories you cannot read are left out of an unfiltered listing. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.MachineGroupsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    MachineGroupsApi apiInstance = new MachineGroupsApi(defaultClient);
    SearchDevicesRequest searchDevicesRequest = new SearchDevicesRequest(); // SearchDevicesRequest | 
    try {
      List<Device> result = apiInstance.searchDevices(searchDevicesRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling MachineGroupsApi#searchDevices");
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
| **searchDevicesRequest** | [**SearchDevicesRequest**](SearchDevicesRequest.md)|  | |

### Return type

[**List&lt;Device&gt;**](Device.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The matching devices; an empty list when none match. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **409** | A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="searchFactories"></a>
# **searchFactories**
> List&lt;Factory&gt; searchFactories(factory)

Search factories

Search for a specific Factory by a unique indentifier: - &#x60;name&#x60; - &#x60;match: unique&#x60; or omit  OR  - &#x60;id&#x60; - &#x60;match: unique&#x60; or omit  Search for all factories: - &#x60;match: all&#x60; 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.MachineGroupsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    MachineGroupsApi apiInstance = new MachineGroupsApi(defaultClient);
    Factory factory = new Factory(); // Factory | 
    try {
      List<Factory> result = apiInstance.searchFactories(factory);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling MachineGroupsApi#searchFactories");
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
| **factory** | [**Factory**](Factory.md)|  | |

### Return type

[**List&lt;Factory&gt;**](Factory.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | A list of factories. |  -  |
| **409** | A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **404** | Entity not found |  -  |

<a id="searchLines"></a>
# **searchLines**
> List&lt;Line&gt; searchLines(line)

Search production lines

Search for specific Line by any Line identifier. Either: - &#x60;id&#x60; - &#x60;match: unique&#x60; or omit  OR - &#x60;factory&#x60;   - &#x60;name&#x60; or &#x60;id&#x60; - line &#x60;name&#x60; - &#x60;match: unique&#x60; or omit  Search for all Lines for a given Factory: - &#x60;factory&#x60;   - &#x60;name&#x60; or &#x60;id&#x60; - &#x60;match: all&#x60; 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.MachineGroupsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    MachineGroupsApi apiInstance = new MachineGroupsApi(defaultClient);
    Line line = new Line(); // Line | 
    try {
      List<Line> result = apiInstance.searchLines(line);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling MachineGroupsApi#searchLines");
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
| **line** | [**Line**](Line.md)|  | |

### Return type

[**List&lt;Line&gt;**](Line.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | A list of lines. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **409** | A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="searchMachines"></a>
# **searchMachines**
> List&lt;Machine&gt; searchMachines(searchMachinesRequest)

List the machines on a line

Returns the machines on &#x60;line&#x60; (required; by &#x60;id&#x60;, or by &#x60;name&#x60; and &#x60;factory&#x60;), each with the device it reads from. Filter by machine &#x60;id&#x60; or &#x60;name&#x60;; omit both to list all. Requires read access to the line. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.MachineGroupsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    MachineGroupsApi apiInstance = new MachineGroupsApi(defaultClient);
    SearchMachinesRequest searchMachinesRequest = new SearchMachinesRequest(); // SearchMachinesRequest | 
    try {
      List<Machine> result = apiInstance.searchMachines(searchMachinesRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling MachineGroupsApi#searchMachines");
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
| **searchMachinesRequest** | [**SearchMachinesRequest**](SearchMachinesRequest.md)|  | |

### Return type

[**List&lt;Machine&gt;**](Machine.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The matching machines; an empty list when none match. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **409** | A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="setDevice"></a>
# **setDevice**
> Device setDevice(setDeviceRequest)

Create or update a device

Requires an Oden admin token. Writes the device record and its configuration file; it does not provision cloud resources.  **Create** (no &#x60;id&#x60;): &#x60;factory&#x60; (by &#x60;id&#x60; or &#x60;name&#x60;) and &#x60;display_name&#x60; are required. &#x60;customer_slug&#x60; and &#x60;site_slug&#x60; default to the organization and factory names. A device with the same &#x60;display_name&#x60; already in the factory is a 409 naming the existing id.  **Update** (with &#x60;id&#x60;): omitted, empty or zero fields keep their current value, so &#x60;edge_address&#x60;, &#x60;port&#x60; and &#x60;batch_size&#x60; cannot be cleared. A device never changes factory (&#x60;factory&#x60;, if sent, must be its current factory) and its slugs cannot be changed. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.MachineGroupsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    MachineGroupsApi apiInstance = new MachineGroupsApi(defaultClient);
    SetDeviceRequest setDeviceRequest = new SetDeviceRequest(); // SetDeviceRequest | 
    try {
      Device result = apiInstance.setDevice(setDeviceRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling MachineGroupsApi#setDevice");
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
| **setDeviceRequest** | [**SetDeviceRequest**](SetDeviceRequest.md)|  | |

### Return type

[**Device**](Device.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The device after set. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **409** | The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="setFactory"></a>
# **setFactory**
> Factory setFactory(setFactoryRequest)

Create or update a factory

**Create** (no &#x60;id&#x60;): requires an Oden admin token. &#x60;name&#x60; and &#x60;timezone&#x60; (an IANA zone such as &#x60;America/New_York&#x60;) are required; &#x60;visible&#x60; defaults to true. The factory is created in your organization, or in &#x60;organization_id&#x60; when given. A factory with the same &#x60;name&#x60; already in that organization is a 409 naming the existing id, so a retried create never makes a duplicate.  **Update** (with &#x60;id&#x60;): requires an organization admin of the factory&#39;s organization (or an Oden admin) with write access to the factory. Fields you omit keep their current value; send &#x60;secondary_name: \&quot;\&quot;&#x60; to clear it. A factory never changes organization: &#x60;organization_id&#x60;, if sent on update, must equal the factory&#39;s current organization.  Set &#x60;visible: false&#x60; to hide a factory instead of deleting it. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.MachineGroupsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    MachineGroupsApi apiInstance = new MachineGroupsApi(defaultClient);
    SetFactoryRequest setFactoryRequest = new SetFactoryRequest(); // SetFactoryRequest | 
    try {
      Factory result = apiInstance.setFactory(setFactoryRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling MachineGroupsApi#setFactory");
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
| **setFactoryRequest** | [**SetFactoryRequest**](SetFactoryRequest.md)|  | |

### Return type

[**Factory**](Factory.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The factory after set. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **409** | The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="setLine"></a>
# **setLine**
> Line setLine(setLineRequest)

Create or update a production line

Requires an organization admin token (or an Oden admin).  **Create** (no &#x60;id&#x60;): &#x60;name&#x60; and &#x60;factory&#x60; (by &#x60;id&#x60;, or by &#x60;name&#x60; within your organization) are required. The factory must belong to your organization and you need write access to it. &#x60;visible&#x60; defaults to true and each workflow (&#x60;workflow_runs&#x60;, &#x60;workflow_batches&#x60;, &#x60;workflow_states&#x60;) defaults to &#x60;off&#x60;. A line with the same &#x60;name&#x60; already in that factory is a 409 naming the existing id.  **Update** (with &#x60;id&#x60;): you need write access to the line. Fields you omit keep their current value; send &#x60;secondary_name: \&quot;\&quot;&#x60; to clear it. Sending a different &#x60;factory&#x60; moves the line, which is only allowed to another factory of the same organization; a line never changes organization.  Workflows: &#x60;auto&#x60; lets Oden&#39;s workflows create the intervals, &#x60;manual&#x60; means they are entered by hand or through the API, &#x60;off&#x60; disables them. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.MachineGroupsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    MachineGroupsApi apiInstance = new MachineGroupsApi(defaultClient);
    SetLineRequest setLineRequest = new SetLineRequest(); // SetLineRequest | 
    try {
      Line result = apiInstance.setLine(setLineRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling MachineGroupsApi#setLine");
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
| **setLineRequest** | [**SetLineRequest**](SetLineRequest.md)|  | |

### Return type

[**Line**](Line.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The line after set. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **409** | The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="setMachine"></a>
# **setMachine**
> Machine setMachine(setMachineRequest)

Create or update a machine on a line

Requires an organization admin token (or an Oden admin) and write access to &#x60;line&#x60;, which is required (by &#x60;id&#x60;, or by &#x60;name&#x60; and &#x60;factory&#x60;).  &#x60;device&#x60; (by &#x60;id&#x60;, or by &#x60;display_name&#x60; within the line&#39;s factory) is the device the machine reads from; it must be in the same factory as the line.  **Create** (no &#x60;id&#x60;): &#x60;name&#x60; and &#x60;device&#x60; are required. A machine with the same &#x60;name&#x60; already on the line is a 409 naming the existing id.  **Update** (with &#x60;id&#x60;): the machine must belong to the same organization as &#x60;line&#x60;. Omitted &#x60;name&#x60; and &#x60;device&#x60; keep their current value. If &#x60;line&#x60; differs from the machine&#39;s current line the machine moves there, which also needs write access to the current line. Switching to a device with a different tag schema is refused. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.MachineGroupsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    MachineGroupsApi apiInstance = new MachineGroupsApi(defaultClient);
    SetMachineRequest setMachineRequest = new SetMachineRequest(); // SetMachineRequest | 
    try {
      Machine result = apiInstance.setMachine(setMachineRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling MachineGroupsApi#setMachine");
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
| **setMachineRequest** | [**SetMachineRequest**](SetMachineRequest.md)|  | |

### Return type

[**Machine**](Machine.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The machine after set. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **409** | The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

