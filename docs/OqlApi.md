# OqlApi

All URIs are relative to *https://api.oden.app*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**deleteOqlMacro**](OqlApi.md#deleteOqlMacro) | **POST** /v2/oql_macro/delete | Delete an OQL macro |
| [**restoreOqlMacroRevision**](OqlApi.md#restoreOqlMacroRevision) | **POST** /v2/oql_macro_revision/restore | Restore an OQL macro to an earlier revision |
| [**runOqlQuery**](OqlApi.md#runOqlQuery) | **POST** /v2/oql/query | Run an OQL query |
| [**searchOqlMacroRevisions**](OqlApi.md#searchOqlMacroRevisions) | **POST** /v2/oql_macro_revision/search | List an OQL macro&#39;s revisions |
| [**searchOqlMacros**](OqlApi.md#searchOqlMacros) | **POST** /v2/oql_macro/search | Search OQL macros |
| [**setOqlMacro**](OqlApi.md#setOqlMacro) | **POST** /v2/oql_macro/set | Create or update an OQL macro |


<a id="deleteOqlMacro"></a>
# **deleteOqlMacro**
> OQLMacro deleteOqlMacro(searchUnmappedTagsRequestDevicesInner)

Delete an OQL macro

Deletes a macro by &#x60;id&#x60; (required) and returns it as it was before deletion. A macro that is still in use, for example by a page, an app, a scheduled query or an OQL-generated metric, is not deleted: the call returns a 412 that says what uses it. Remove those uses first. The revision history is kept, and &#x60;search_oql_macro_revisions&#x60; still lists it. Deleting an already deleted macro, or another organization&#39;s macro, is a 404.  Requires an organization admin token; global macros can be deleted only by Oden admins. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.OqlApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    OqlApi apiInstance = new OqlApi(defaultClient);
    SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner = new SearchUnmappedTagsRequestDevicesInner(); // SearchUnmappedTagsRequestDevicesInner | 
    try {
      OQLMacro result = apiInstance.deleteOqlMacro(searchUnmappedTagsRequestDevicesInner);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling OqlApi#deleteOqlMacro");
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
| **searchUnmappedTagsRequestDevicesInner** | [**SearchUnmappedTagsRequestDevicesInner**](SearchUnmappedTagsRequestDevicesInner.md)|  | |

### Return type

[**OQLMacro**](OQLMacro.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The macro as it was before deletion. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **404** | Entity not found |  -  |
| **412** | The request is valid, but cannot be carried out in the current state: the data it needs is not available yet, or the entity is still in use.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="restoreOqlMacroRevision"></a>
# **restoreOqlMacroRevision**
> OQLMacro restoreOqlMacroRevision(restoreOqlMacroRevisionRequest)

Restore an OQL macro to an earlier revision

Writes the &#x60;name&#x60;, &#x60;expansion&#x60;, &#x60;description&#x60;, &#x60;variables&#x60;, &#x60;returns&#x60; and &#x60;update_frequency&#x60; of revision &#x60;revision&#x60; of macro &#x60;id&#x60; as a new revision, and returns the macro after the restore. Earlier revisions are untouched, so a restore can itself be undone. &#x60;forge_enabled&#x60; keeps its current value. Both &#x60;id&#x60; and &#x60;revision&#x60; are required.  A deleted macro cannot be restored (400); create a new one with &#x60;set_oql_macro&#x60; from the revision&#39;s content instead. If the restored &#x60;name&#x60; is now used by another macro of your organization, the restore is a 409.  Requires an organization admin token; global macros can be restored only by Oden admins. Another organization&#39;s macro, or a revision that does not exist, is a 404. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.OqlApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    OqlApi apiInstance = new OqlApi(defaultClient);
    RestoreOqlMacroRevisionRequest restoreOqlMacroRevisionRequest = new RestoreOqlMacroRevisionRequest(); // RestoreOqlMacroRevisionRequest | 
    try {
      OQLMacro result = apiInstance.restoreOqlMacroRevision(restoreOqlMacroRevisionRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling OqlApi#restoreOqlMacroRevision");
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
| **restoreOqlMacroRevisionRequest** | [**RestoreOqlMacroRevisionRequest**](RestoreOqlMacroRevisionRequest.md)|  | |

### Return type

[**OQLMacro**](OQLMacro.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The macro after the restore. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **404** | Entity not found |  -  |
| **409** | The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="runOqlQuery"></a>
# **runOqlQuery**
> runOqlQuery(oqLQuery, format)

Run an OQL query

Run an OQL (Oden Query Language) query.  For reference on writing OQL queries, see:  [https://platform.oden.app/knowledge/how-do-i-write-queries-in-oden-query-language-oql](https://platform.oden.app/knowledge/how-do-i-write-queries-in-oden-query-language-oql) 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.OqlApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    OqlApi apiInstance = new OqlApi(defaultClient);
    OQLQuery oqLQuery = new OQLQuery(); // OQLQuery | 
    String format = "json"; // String | Format of the response. Can be `json`, `jsonextended` or `csv`. If unspecified, defaults to `jsonextended`. 
    try {
      apiInstance.runOqlQuery(oqLQuery, format);
    } catch (ApiException e) {
      System.err.println("Exception when calling OqlApi#runOqlQuery");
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
| **oqLQuery** | [**OQLQuery**](OQLQuery.md)|  | |
| **format** | **String**| Format of the response. Can be &#x60;json&#x60;, &#x60;jsonextended&#x60; or &#x60;csv&#x60;. If unspecified, defaults to &#x60;jsonextended&#x60;.  | [optional] [default to json] [enum: json, jsonextended, csv] |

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
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **409** | A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  |  -  |
| **412** | The request is valid, but cannot be carried out in the current state: the data it needs is not available yet, or the entity is still in use.  |  -  |
| **429** | Too many requests |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="searchOqlMacroRevisions"></a>
# **searchOqlMacroRevisions**
> List&lt;OQLMacroRevision&gt; searchOqlMacroRevisions(searchOqlMacroRevisionsRequest)

List an OQL macro&#39;s revisions

Returns the revision history of one macro (&#x60;id&#x60; required), newest first, including deleted macros. Each revision carries the full macro content at that point, when it was in effect (&#x60;valid_from&#x60;/&#x60;valid_to&#x60;; &#x60;valid_to&#x60; is absent on the current revision) and who wrote it. The final revision of a deleted macro has &#x60;deleted: true&#x60;. &#x60;limit&#x60; caps how many are returned (default 20, maximum 200).  Use a &#x60;revision&#x60; number with &#x60;restore_oql_macro_revision&#x60; to roll back.  Any user of the organization may list revisions of its own and global macros; another organization&#39;s macro is a 404. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.OqlApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    OqlApi apiInstance = new OqlApi(defaultClient);
    SearchOqlMacroRevisionsRequest searchOqlMacroRevisionsRequest = new SearchOqlMacroRevisionsRequest(); // SearchOqlMacroRevisionsRequest | 
    try {
      List<OQLMacroRevision> result = apiInstance.searchOqlMacroRevisions(searchOqlMacroRevisionsRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling OqlApi#searchOqlMacroRevisions");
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
| **searchOqlMacroRevisionsRequest** | [**SearchOqlMacroRevisionsRequest**](SearchOqlMacroRevisionsRequest.md)|  | |

### Return type

[**List&lt;OQLMacroRevision&gt;**](OQLMacroRevision.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The macro&#39;s revisions, newest first. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **404** | Entity not found |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="searchOqlMacros"></a>
# **searchOqlMacros**
> List&lt;OQLMacro&gt; searchOqlMacros(searchOqlMacrosRequest)

Search OQL macros

Lists the OQL macros your organization can use: its own macros plus Oden&#39;s global macros (&#x60;global: true&#x60;). Filter by exact &#x60;id&#x60;, exact &#x60;name&#x60;, or a case-insensitive &#x60;name_contains&#x60; substring; omit all filters to list every macro. Filters combine with AND. No match returns an empty list.  A macro&#39;s &#x60;id&#x60; is the &#x60;datasetId&#x60; Page Builder components reference, and the &#x60;macro_id&#x60; of turbine scheduled queries. Macros with a &#x60;returns&#x60; schema (&#x60;is_dataset: true&#x60;) are usable as Page Builder datasets.  Any user of the organization may search. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.OqlApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    OqlApi apiInstance = new OqlApi(defaultClient);
    SearchOqlMacrosRequest searchOqlMacrosRequest = new SearchOqlMacrosRequest(); // SearchOqlMacrosRequest | 
    try {
      List<OQLMacro> result = apiInstance.searchOqlMacros(searchOqlMacrosRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling OqlApi#searchOqlMacros");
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
| **searchOqlMacrosRequest** | [**SearchOqlMacrosRequest**](SearchOqlMacrosRequest.md)|  | |

### Return type

[**List&lt;OQLMacro&gt;**](OQLMacro.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The matching macros. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="setOqlMacro"></a>
# **setOqlMacro**
> OQLMacro setOqlMacro(setOqlMacroRequest)

Create or update an OQL macro

**Create** (no &#x60;id&#x60;): &#x60;name&#x60; and &#x60;expansion&#x60; are required. The macro is created in your organization. A name already used by another active macro of your organization is a 409; update that macro by &#x60;id&#x60; instead. Create is not idempotent: repeating it after a success returns 409.  **Update** (with &#x60;id&#x60;): fields you omit keep their current value; send &#x60;description: \&quot;\&quot;&#x60; to clear the description, and &#x60;null&#x60; for &#x60;variables&#x60;, &#x60;returns&#x60; or &#x60;update_frequency&#x60; to clear them. Every update writes a new revision (see &#x60;search_oql_macro_revisions&#x60;). Another organization&#39;s macro is reported as not found. Updating a deleted macro is a 404.  &#x60;name&#x60; is the macro&#39;s call signature, e.g. &#x60;line_oee($line_id, $start, $end)&#x60;, and &#x60;expansion&#x60; is the OQL body, with &#x60;$variable&#x60; placeholders for the parameters. The body is not executed or validated here; run it with &#x60;run_oql_query&#x60; first. When a dashboard, page or scheduled query uses the macro, it runs with the permissions of the user viewing or running it.  Requires an organization admin token. Global macros (&#x60;global: true&#x60;) can be created, updated or deleted only by Oden admins, and only Oden admins can set &#x60;forge_enabled&#x60;. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.OqlApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    OqlApi apiInstance = new OqlApi(defaultClient);
    SetOqlMacroRequest setOqlMacroRequest = new SetOqlMacroRequest(); // SetOqlMacroRequest | 
    try {
      OQLMacro result = apiInstance.setOqlMacro(setOqlMacroRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling OqlApi#setOqlMacro");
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
| **setOqlMacroRequest** | [**SetOqlMacroRequest**](SetOqlMacroRequest.md)|  | |

### Return type

[**OQLMacro**](OQLMacro.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The macro after set. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **404** | Entity not found |  -  |
| **409** | The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

