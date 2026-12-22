# LineAttributesApi

All URIs are relative to *https://api.oden.app*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**deleteAttributeType**](LineAttributesApi.md#deleteAttributeType) | **POST** /v2/attribute_type/delete | Delete a line attribute type |
| [**deleteLineAttributes**](LineAttributesApi.md#deleteLineAttributes) | **POST** /v2/line_attributes/delete | Remove attribute values from a line |
| [**searchAttributeTypes**](LineAttributesApi.md#searchAttributeTypes) | **POST** /v2/attribute_type/search | Search line attribute types |
| [**searchLineAttributes**](LineAttributesApi.md#searchLineAttributes) | **POST** /v2/line_attributes/search | Get the attribute values set on lines |
| [**searchLinesByAttribute**](LineAttributesApi.md#searchLinesByAttribute) | **POST** /v2/line/search_by_attributes | Find lines by attribute value |
| [**setAttributeType**](LineAttributesApi.md#setAttributeType) | **POST** /v2/attribute_type/set | Create or update a line attribute type |
| [**setLineAttributes**](LineAttributesApi.md#setLineAttributes) | **POST** /v2/line_attributes/set | Set attribute values on a line |


<a id="deleteAttributeType"></a>
# **deleteAttributeType**
> AttributeType deleteAttributeType(attributeType)

Delete a line attribute type

Deletes a line attribute type identified by &#x60;id&#x60; or by &#x60;name&#x60; (&#x60;id&#x60; wins when both are sent). Its values are deleted with it, and every line tagged with one of them loses that tag. Returns the type as it was before deletion. Deleting a type that does not exist (or was already deleted) is a 404.  Requires an organization admin token. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.LineAttributesApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    LineAttributesApi apiInstance = new LineAttributesApi(defaultClient);
    AttributeType attributeType = new AttributeType(); // AttributeType | 
    try {
      AttributeType result = apiInstance.deleteAttributeType(attributeType);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling LineAttributesApi#deleteAttributeType");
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
| **attributeType** | [**AttributeType**](AttributeType.md)|  | |

### Return type

[**AttributeType**](AttributeType.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The deleted attribute type. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="deleteLineAttributes"></a>
# **deleteLineAttributes**
> SearchLineAttributes200ResponseInner deleteLineAttributes(deleteLineAttributesRequest)

Remove attribute values from a line

Removes the listed attribute values from one &#x60;line&#x60; (required; by &#x60;id&#x60;, or &#x60;name&#x60; plus &#x60;factory&#x60;). &#x60;attributes&#x60; is required and needs at least one entry, each an attribute type (by &#x60;id&#x60; or &#x60;name&#x60;) and a &#x60;value&#x60; that type allows. Removing a value the line does not carry is a no-op, so the call is idempotent. The attribute types and their values are not changed. Returns the line&#39;s complete attribute set after the change.  Requires an organization admin token and write permission on the line. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.LineAttributesApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    LineAttributesApi apiInstance = new LineAttributesApi(defaultClient);
    DeleteLineAttributesRequest deleteLineAttributesRequest = new DeleteLineAttributesRequest(); // DeleteLineAttributesRequest | 
    try {
      SearchLineAttributes200ResponseInner result = apiInstance.deleteLineAttributes(deleteLineAttributesRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling LineAttributesApi#deleteLineAttributes");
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
| **deleteLineAttributesRequest** | [**DeleteLineAttributesRequest**](DeleteLineAttributesRequest.md)|  | |

### Return type

[**SearchLineAttributes200ResponseInner**](SearchLineAttributes200ResponseInner.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The line&#39;s attributes after the change. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **409** | A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="searchAttributeTypes"></a>
# **searchAttributeTypes**
> List&lt;AttributeType&gt; searchAttributeTypes(setCalculatedMetricRequestMachine)

Search line attribute types

Lists the line attribute types defined for your organization, each with the values it allows. A line attribute type (for example \&quot;Process Type\&quot; with values \&quot;Extrusion\&quot; and \&quot;Molding\&quot;) classifies lines; use &#x60;set_line_attributes&#x60; to tag a line with one of its values and &#x60;search_lines_by_attribute&#x60; to find lines by value.  Filter by &#x60;id&#x60; or exact &#x60;name&#x60;; send &#x60;{}&#x60; to list every type. The result is always an array, empty when nothing matches. Sorted by name.  Line attribute types are not product attributes: for those use &#x60;search_product_attributes&#x60;. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.LineAttributesApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    LineAttributesApi apiInstance = new LineAttributesApi(defaultClient);
    SetCalculatedMetricRequestMachine setCalculatedMetricRequestMachine = new SetCalculatedMetricRequestMachine(); // SetCalculatedMetricRequestMachine | 
    try {
      List<AttributeType> result = apiInstance.searchAttributeTypes(setCalculatedMetricRequestMachine);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling LineAttributesApi#searchAttributeTypes");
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
| **setCalculatedMetricRequestMachine** | [**SetCalculatedMetricRequestMachine**](SetCalculatedMetricRequestMachine.md)|  | |

### Return type

[**List&lt;AttributeType&gt;**](AttributeType.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The matching attribute types. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="searchLineAttributes"></a>
# **searchLineAttributes**
> List&lt;SearchLineAttributes200ResponseInner&gt; searchLineAttributes(searchLineAttributesRequest)

Get the attribute values set on lines

Returns the attribute values currently set on each of the given &#x60;lines&#x60; (required, at least one). Identify each line by &#x60;id&#x60;, or by &#x60;name&#x60; plus &#x60;factory&#x60;, as in &#x60;search_lines&#x60;; each entry must resolve to exactly one line. Returns one entry per line, in request order, with an empty &#x60;attributes&#x60; list for a line that has none. Requires read permission on every line. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.LineAttributesApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    LineAttributesApi apiInstance = new LineAttributesApi(defaultClient);
    SearchLineAttributesRequest searchLineAttributesRequest = new SearchLineAttributesRequest(); // SearchLineAttributesRequest | 
    try {
      List<SearchLineAttributes200ResponseInner> result = apiInstance.searchLineAttributes(searchLineAttributesRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling LineAttributesApi#searchLineAttributes");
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
| **searchLineAttributesRequest** | [**SearchLineAttributesRequest**](SearchLineAttributesRequest.md)|  | |

### Return type

[**List&lt;SearchLineAttributes200ResponseInner&gt;**](SearchLineAttributes200ResponseInner.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The attributes of each requested line. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **409** | A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="searchLinesByAttribute"></a>
# **searchLinesByAttribute**
> List&lt;Line&gt; searchLinesByAttribute(searchLinesByAttributeRequest)

Find lines by attribute value

Returns the visible lines of your organization whose attribute values match &#x60;conditions&#x60; (required, at least one). Each condition names an attribute type (by &#x60;id&#x60; or &#x60;name&#x60;), a &#x60;value&#x60; that type allows, and an &#x60;operator&#x60;: &#x60;equal&#x60; (default, the line carries the value) or &#x60;not_equal&#x60; (it does not). &#x60;combiner&#x60; joins the conditions: &#x60;and&#x60; (default, every condition holds) or &#x60;or&#x60; (at least one holds).  Lines you cannot read are left out. Returns an empty array when nothing matches; an unknown attribute type is 404 and a value the type does not allow is 400. Sorted by line name. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.LineAttributesApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    LineAttributesApi apiInstance = new LineAttributesApi(defaultClient);
    SearchLinesByAttributeRequest searchLinesByAttributeRequest = new SearchLinesByAttributeRequest(); // SearchLinesByAttributeRequest | 
    try {
      List<Line> result = apiInstance.searchLinesByAttribute(searchLinesByAttributeRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling LineAttributesApi#searchLinesByAttribute");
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
| **searchLinesByAttributeRequest** | [**SearchLinesByAttributeRequest**](SearchLinesByAttributeRequest.md)|  | |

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
| **200** | The matching lines. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="setAttributeType"></a>
# **setAttributeType**
> AttributeType setAttributeType(attributeType)

Create or update a line attribute type

**Create** (no &#x60;id&#x60;): &#x60;name&#x60; is required; &#x60;values&#x60; is the optional list of allowed values. Creating a type whose &#x60;name&#x60; already exists in your organization returns the existing type unchanged when &#x60;values&#x60; is omitted or lists exactly the same values (so a retry is safe), and 409 otherwise; update it by &#x60;id&#x60; instead.  **Update** (with &#x60;id&#x60;): &#x60;name&#x60; renames the type (409 if another type already has that name). &#x60;values&#x60;, when present, is the complete new list of allowed values: values not in it are removed, and every line tagged with a removed value loses that tag. Omit &#x60;values&#x60; to keep them unchanged. &#x60;values: []&#x60; is rejected; delete the type instead. Values are case-sensitive and must be unique and non-empty.  Requires an organization admin token. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.LineAttributesApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    LineAttributesApi apiInstance = new LineAttributesApi(defaultClient);
    AttributeType attributeType = new AttributeType(); // AttributeType | 
    try {
      AttributeType result = apiInstance.setAttributeType(attributeType);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling LineAttributesApi#setAttributeType");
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
| **attributeType** | [**AttributeType**](AttributeType.md)|  | |

### Return type

[**AttributeType**](AttributeType.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The attribute type after set. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **409** | The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="setLineAttributes"></a>
# **setLineAttributes**
> SearchLineAttributes200ResponseInner setLineAttributes(setLineAttributesRequest)

Set attribute values on a line

Sets attribute values on one &#x60;line&#x60; (required; by &#x60;id&#x60;, or &#x60;name&#x60; plus &#x60;factory&#x60;). Each entry of &#x60;attributes&#x60; names an attribute type (by &#x60;id&#x60; or &#x60;name&#x60;) of the line&#39;s organization and one of that type&#39;s allowed &#x60;values&#x60;; the type and value must already exist (create them with &#x60;set_attribute_type&#x60;). A line may carry several values of the same type.  &#x60;mode&#x60; decides what happens to values already on the line: - &#x60;replace_types&#x60; (default): for each attribute type mentioned in   &#x60;attributes&#x60;, the line&#39;s values of that type become exactly the ones sent;   values of types not mentioned are kept. Setting \&quot;Process Type\&quot; does not drop   an existing \&quot;Region\&quot;. - &#x60;replace_all&#x60;: &#x60;attributes&#x60; is the line&#39;s complete new set; every current   value not in it is removed. &#x60;attributes: []&#x60; clears the line. - &#x60;add&#x60;: the values are added; nothing is removed.  Every mode is idempotent. Unknown or other-organization attribute types are 404, values a type does not allow are 400 (the error lists the allowed values), and nothing is written in either case. Returns the line&#39;s complete attribute set after the change.  Requires an organization admin token and write permission on the line. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.LineAttributesApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    LineAttributesApi apiInstance = new LineAttributesApi(defaultClient);
    SetLineAttributesRequest setLineAttributesRequest = new SetLineAttributesRequest(); // SetLineAttributesRequest | 
    try {
      SearchLineAttributes200ResponseInner result = apiInstance.setLineAttributes(setLineAttributesRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling LineAttributesApi#setLineAttributes");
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
| **setLineAttributesRequest** | [**SetLineAttributesRequest**](SetLineAttributesRequest.md)|  | |

### Return type

[**SearchLineAttributes200ResponseInner**](SearchLineAttributes200ResponseInner.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The line&#39;s attributes after the change. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **409** | A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

