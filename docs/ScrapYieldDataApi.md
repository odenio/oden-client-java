# ScrapYieldDataApi

All URIs are relative to *https://api.oden.app*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**deleteScrapYield**](ScrapYieldDataApi.md#deleteScrapYield) | **POST** /v2/scrap_yield/delete | Delete a scrap/yield record |
| [**deleteScrapYieldSchema**](ScrapYieldDataApi.md#deleteScrapYieldSchema) | **POST** /v2/scrap_yield_schema/delete | Delete a factory&#39;s scrap/yield schema |
| [**searchScrapCodes**](ScrapYieldDataApi.md#searchScrapCodes) | **POST** /v2/scrap_code/search | Search a factory&#39;s scrap codes |
| [**searchScrapYield**](ScrapYieldDataApi.md#searchScrapYield) | **POST** /v2/scrap_yield/search | Search scrap/yield records |
| [**searchScrapYieldSchemas**](ScrapYieldDataApi.md#searchScrapYieldSchemas) | **POST** /v2/scrap_yield_schema/search | Get a factory&#39;s scrap/yield schema |
| [**setScrapCodes**](ScrapYieldDataApi.md#setScrapCodes) | **POST** /v2/scrap_codes/set | Create scrap codes for a factory |
| [**setScrapYield**](ScrapYieldDataApi.md#setScrapYield) | **POST** /v2/scrap_yield/set | Create or update a scrap/yield record |
| [**setScrapYieldSchema**](ScrapYieldDataApi.md#setScrapYieldSchema) | **POST** /v2/scrap_yield_schema/set | Create or update a factory&#39;s scrap/yield schema |


<a id="deleteScrapYield"></a>
# **deleteScrapYield**
> deleteScrapYield(searchScrapYieldRequest)

Delete a scrap/yield record

Deletes Scrap Yield record by ID and line 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.ScrapYieldDataApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    ScrapYieldDataApi apiInstance = new ScrapYieldDataApi(defaultClient);
    SearchScrapYieldRequest searchScrapYieldRequest = new SearchScrapYieldRequest(); // SearchScrapYieldRequest | 
    try {
      apiInstance.deleteScrapYield(searchScrapYieldRequest);
    } catch (ApiException e) {
      System.err.println("Exception when calling ScrapYieldDataApi#deleteScrapYield");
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
| **searchScrapYieldRequest** | [**SearchScrapYieldRequest**](SearchScrapYieldRequest.md)|  | |

### Return type

null (empty response body)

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
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **404** | Entity not found |  -  |

<a id="deleteScrapYieldSchema"></a>
# **deleteScrapYieldSchema**
> ScrapYieldSchema deleteScrapYieldSchema(scrapYieldSchema)

Delete a factory&#39;s scrap/yield schema

Deletes the factory&#39;s scrap/yield schema, identified by &#x60;factory&#x60; or by schema &#x60;id&#x60;. Scrap/yield records already sent are kept, but the factory has no schema to read new ones until another is set. Returns the deleted schema; deleting a factory with no schema is a 404.  Requires an organization admin token and write access to the factory. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.ScrapYieldDataApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    ScrapYieldDataApi apiInstance = new ScrapYieldDataApi(defaultClient);
    ScrapYieldSchema scrapYieldSchema = new ScrapYieldSchema(); // ScrapYieldSchema | 
    try {
      ScrapYieldSchema result = apiInstance.deleteScrapYieldSchema(scrapYieldSchema);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ScrapYieldDataApi#deleteScrapYieldSchema");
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
| **scrapYieldSchema** | [**ScrapYieldSchema**](ScrapYieldSchema.md)|  | |

### Return type

[**ScrapYieldSchema**](ScrapYieldSchema.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The deleted schema. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **409** | A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="searchScrapCodes"></a>
# **searchScrapCodes**
> List&lt;ScrapCode&gt; searchScrapCodes(searchScrapCodesRequest)

Search a factory&#39;s scrap codes

Lists the scrap codes (scrap reasons) defined for a factory, sorted by &#x60;code&#x60;. &#x60;factory&#x60; is required; optionally filter by exact &#x60;code&#x60; or &#x60;display_name&#x60;. Returns an empty list when nothing matches.  Requires read access to the factory. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.ScrapYieldDataApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    ScrapYieldDataApi apiInstance = new ScrapYieldDataApi(defaultClient);
    SearchScrapCodesRequest searchScrapCodesRequest = new SearchScrapCodesRequest(); // SearchScrapCodesRequest | 
    try {
      List<ScrapCode> result = apiInstance.searchScrapCodes(searchScrapCodesRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ScrapYieldDataApi#searchScrapCodes");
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
| **searchScrapCodesRequest** | [**SearchScrapCodesRequest**](SearchScrapCodesRequest.md)|  | |

### Return type

[**List&lt;ScrapCode&gt;**](ScrapCode.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The matching scrap codes. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **409** | A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="searchScrapYield"></a>
# **searchScrapYield**
> searchScrapYield(searchScrapYieldRequest)

Search scrap/yield records

Searches for scrap/yield records for a given Interval 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.ScrapYieldDataApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    ScrapYieldDataApi apiInstance = new ScrapYieldDataApi(defaultClient);
    SearchScrapYieldRequest searchScrapYieldRequest = new SearchScrapYieldRequest(); // SearchScrapYieldRequest | 
    try {
      apiInstance.searchScrapYield(searchScrapYieldRequest);
    } catch (ApiException e) {
      System.err.println("Exception when calling ScrapYieldDataApi#searchScrapYield");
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
| **searchScrapYieldRequest** | [**SearchScrapYieldRequest**](SearchScrapYieldRequest.md)|  | |

### Return type

null (empty response body)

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
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **404** | Entity not found |  -  |

<a id="searchScrapYieldSchemas"></a>
# **searchScrapYieldSchemas**
> List&lt;ScrapYieldSchema&gt; searchScrapYieldSchemas(scrapYieldSchema)

Get a factory&#39;s scrap/yield schema

Returns the scrap/yield schema that tells Oden how to read the &#x60;raw_data&#x60; of scrap/yield records sent to &#x60;set_scrap_yield&#x60;. A factory has at most one active schema.  Identify it by &#x60;factory&#x60; (by &#x60;id&#x60; or &#x60;name&#x60;) or by the schema &#x60;id&#x60;. Searching by factory returns an empty list when the factory has no schema; an unknown schema &#x60;id&#x60; is a 404.  Requires read access to the factory. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.ScrapYieldDataApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    ScrapYieldDataApi apiInstance = new ScrapYieldDataApi(defaultClient);
    ScrapYieldSchema scrapYieldSchema = new ScrapYieldSchema(); // ScrapYieldSchema | 
    try {
      List<ScrapYieldSchema> result = apiInstance.searchScrapYieldSchemas(scrapYieldSchema);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ScrapYieldDataApi#searchScrapYieldSchemas");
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
| **scrapYieldSchema** | [**ScrapYieldSchema**](ScrapYieldSchema.md)|  | |

### Return type

[**List&lt;ScrapYieldSchema&gt;**](ScrapYieldSchema.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The factory&#39;s schema, or an empty list if it has none. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **409** | A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="setScrapCodes"></a>
# **setScrapCodes**
> List&lt;ScrapCode&gt; setScrapCodes(setScrapCodesRequest)

Create scrap codes for a factory

Ensures each listed scrap code exists in the factory, creating the missing ones. Idempotent: a code that already exists is returned as it is, and its &#x60;display_name&#x60; is NOT changed (renaming existing codes is not supported). Codes not in the list are left alone.  &#x60;factory&#x60; and at least one entry in &#x60;scrap_codes&#x60; are required; each entry needs a non-empty &#x60;code&#x60;, unique within the request (at most 500 per call). The scrap code values in scrap/yield &#x60;raw_data&#x60; (see &#x60;scrap_code_json_path&#x60; on the factory&#39;s scrap/yield schema) refer to &#x60;code&#x60;.  Requires an organization admin token and write access to the factory. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.ScrapYieldDataApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    ScrapYieldDataApi apiInstance = new ScrapYieldDataApi(defaultClient);
    SetScrapCodesRequest setScrapCodesRequest = new SetScrapCodesRequest(); // SetScrapCodesRequest | 
    try {
      List<ScrapCode> result = apiInstance.setScrapCodes(setScrapCodesRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ScrapYieldDataApi#setScrapCodes");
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
| **setScrapCodesRequest** | [**SetScrapCodesRequest**](SetScrapCodesRequest.md)|  | |

### Return type

[**List&lt;ScrapCode&gt;**](ScrapCode.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Every requested code as stored, in request order. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **409** | A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="setScrapYield"></a>
# **setScrapYield**
> setScrapYield(setScrapYieldRequest, pattern)

Create or update a scrap/yield record

Uploads scrap or yield raw data.  Notes:  - If &#x60;id&#x60; is provided the existing Scrap/Yield record will be updated.  - If &#x60;id&#x60; is omitted a new Scrap/Yield record will be created.  - The scrap yield for an interval is an aggregate of all scrap yield raw data records associated with that interval     - Therefore, multiple scrap yield records can exist for a single interval, each contributing to the \&quot;aggregate\&quot; (i.e. sum total) scrap/yield of that interval  - Changing an aggregate can be done by either adding another record with an offset, or updating an existing record.     - Example: If you have 3 scrap records in an interval: 50 50 50 &#x3D; 150 and want to make the aggregate 100 for a given interval, either update one of the existing scrap records from 50 -&gt; 0, or add a new one with value -50  - Duplicate keys should be avoided, see Schema docs above for details. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.ScrapYieldDataApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    ScrapYieldDataApi apiInstance = new ScrapYieldDataApi(defaultClient);
    SetScrapYieldRequest setScrapYieldRequest = new SetScrapYieldRequest(); // SetScrapYieldRequest | 
    String pattern = "exact"; // String | Optional pattern type to use for matching: - `exact` for exact match - `contains` for the string to be contained in the query - `regex` to match based on a regular expression 
    try {
      apiInstance.setScrapYield(setScrapYieldRequest, pattern);
    } catch (ApiException e) {
      System.err.println("Exception when calling ScrapYieldDataApi#setScrapYield");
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
| **setScrapYieldRequest** | [**SetScrapYieldRequest**](SetScrapYieldRequest.md)|  | |
| **pattern** | **String**| Optional pattern type to use for matching: - &#x60;exact&#x60; for exact match - &#x60;contains&#x60; for the string to be contained in the query - &#x60;regex&#x60; to match based on a regular expression  | [optional] [default to exact] [enum: exact, contains, regex] |

### Return type

null (empty response body)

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
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **404** | Entity not found |  -  |

<a id="setScrapYieldSchema"></a>
# **setScrapYieldSchema**
> ScrapYieldSchema setScrapYieldSchema(scrapYieldSchema)

Create or update a factory&#39;s scrap/yield schema

Configures how scrap/yield &#x60;raw_data&#x60; is read for a factory. A factory has at most one schema, so this is an upsert keyed on the factory.  - &#x60;scrap_json_path&#x60; / &#x60;yield_json_path&#x60;: the top-level key in   &#x60;raw_data&#x60; holding the scrap / yield amount, e.g. &#x60;scrap&#x60; for   &#x60;{\&quot;scrap\&quot;: 12.5, \&quot;yield\&quot;: 300}&#x60;. This is a plain key name, not a   JSONPath expression (no &#x60;$.&#x60;), and nested keys are not supported. - &#x60;scrap_code_json_path&#x60;: optional top-level key holding the scrap code   (reason); send an empty string to clear it. - &#x60;scrap_conversion_factor&#x60; / &#x60;yield_conversion_factor&#x60;: multipliers   (greater than 0) applied to the raw amounts. - &#x60;scrap_unit&#x60; / &#x60;yield_unit&#x60;: the unit of the converted amounts, by   &#x60;id&#x60;. Unit ids are not validated against the unit catalog.  **Create** (the factory has no schema yet): &#x60;factory&#x60; and every field above except &#x60;scrap_code_json_path&#x60; are required.  **Update** (the factory already has a schema, or &#x60;id&#x60; is given): fields you omit keep their current value. A schema cannot be moved to another factory. Sending the current values again is a no-op.  Requires an organization admin token and write access to the factory. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.ScrapYieldDataApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    ScrapYieldDataApi apiInstance = new ScrapYieldDataApi(defaultClient);
    ScrapYieldSchema scrapYieldSchema = new ScrapYieldSchema(); // ScrapYieldSchema | 
    try {
      ScrapYieldSchema result = apiInstance.setScrapYieldSchema(scrapYieldSchema);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ScrapYieldDataApi#setScrapYieldSchema");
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
| **scrapYieldSchema** | [**ScrapYieldSchema**](ScrapYieldSchema.md)|  | |

### Return type

[**ScrapYieldSchema**](ScrapYieldSchema.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The schema after set. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **409** | A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

