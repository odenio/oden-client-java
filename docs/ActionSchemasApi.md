# ActionSchemasApi

All URIs are relative to *https://api.oden.app*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**deleteActionSchema**](ActionSchemasApi.md#deleteActionSchema) | **POST** /v2/action_schema/delete | Delete an action schema |
| [**restoreActionSchemaRevision**](ActionSchemasApi.md#restoreActionSchemaRevision) | **POST** /v2/action_schema_revision/restore | Restore an action schema to an earlier revision |
| [**searchActionSchemaRevisions**](ActionSchemasApi.md#searchActionSchemaRevisions) | **POST** /v2/action_schema_revision/search | List an action schema&#39;s revisions |
| [**searchActionSchemas**](ActionSchemasApi.md#searchActionSchemas) | **POST** /v2/action_schema/search | Search action schemas |
| [**setActionSchema**](ActionSchemasApi.md#setActionSchema) | **POST** /v2/action_schema/set | Create or update an action schema |


<a id="deleteActionSchema"></a>
# **deleteActionSchema**
> ActionSchema deleteActionSchema(searchUnmappedTagsRequestDevicesInner)

Delete an action schema

Deletes an action schema by &#x60;id&#x60; (required) and returns it as it was before deletion. Page Builder buttons that reference it stop working; nothing checks for them first. The revision history is kept and &#x60;search_action_schema_revisions&#x60; still lists it. Deleting an already deleted schema, or another organization&#39;s schema, is a 404.  Requires an organization admin token. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.ActionSchemasApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    ActionSchemasApi apiInstance = new ActionSchemasApi(defaultClient);
    SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner = new SearchUnmappedTagsRequestDevicesInner(); // SearchUnmappedTagsRequestDevicesInner | 
    try {
      ActionSchema result = apiInstance.deleteActionSchema(searchUnmappedTagsRequestDevicesInner);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ActionSchemasApi#deleteActionSchema");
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

[**ActionSchema**](ActionSchema.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The action schema as it was before deletion. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="restoreActionSchemaRevision"></a>
# **restoreActionSchemaRevision**
> ActionSchema restoreActionSchemaRevision(restoreActionSchemaRevisionRequest)

Restore an action schema to an earlier revision

Writes the &#x60;name&#x60;, &#x60;inputs&#x60;, &#x60;form_schema&#x60;, &#x60;ui_schema&#x60; and &#x60;write_template&#x60; of revision &#x60;revision&#x60; of schema &#x60;id&#x60; as a new revision, and returns the schema after the restore. Earlier revisions are untouched, so a restore can itself be undone. Both &#x60;id&#x60; and &#x60;revision&#x60; are required.  A deleted schema cannot be restored (400); create a new one with &#x60;set_action_schema&#x60; from the revision&#39;s content instead. If the restored &#x60;name&#x60; is now used by another schema of your organization, the restore is a 409.  Requires an organization admin token. Another organization&#39;s schema, or a revision that does not exist, is a 404. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.ActionSchemasApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    ActionSchemasApi apiInstance = new ActionSchemasApi(defaultClient);
    RestoreActionSchemaRevisionRequest restoreActionSchemaRevisionRequest = new RestoreActionSchemaRevisionRequest(); // RestoreActionSchemaRevisionRequest | 
    try {
      ActionSchema result = apiInstance.restoreActionSchemaRevision(restoreActionSchemaRevisionRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ActionSchemasApi#restoreActionSchemaRevision");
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
| **restoreActionSchemaRevisionRequest** | [**RestoreActionSchemaRevisionRequest**](RestoreActionSchemaRevisionRequest.md)|  | |

### Return type

[**ActionSchema**](ActionSchema.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The action schema after the restore. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **409** | The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="searchActionSchemaRevisions"></a>
# **searchActionSchemaRevisions**
> List&lt;ActionSchemaRevision&gt; searchActionSchemaRevisions(searchOqlMacroRevisionsRequest)

List an action schema&#39;s revisions

Returns the revision history of one action schema (&#x60;id&#x60; required), newest first, including deleted schemas. Each revision carries the schema&#39;s full content at that point, when it was in effect (&#x60;valid_from&#x60;/&#x60;valid_to&#x60;; &#x60;valid_to&#x60; is absent on the current revision) and who wrote it. When the newest revision has a &#x60;valid_to&#x60;, the schema has been deleted. Revisions are numbered from 0. &#x60;limit&#x60; caps how many are returned (default 20, maximum 200).  Use a &#x60;revision&#x60; number with &#x60;restore_action_schema_revision&#x60; to roll back.  Any user of the organization may list revisions; another organization&#39;s schema is a 404. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.ActionSchemasApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    ActionSchemasApi apiInstance = new ActionSchemasApi(defaultClient);
    SearchOqlMacroRevisionsRequest searchOqlMacroRevisionsRequest = new SearchOqlMacroRevisionsRequest(); // SearchOqlMacroRevisionsRequest | 
    try {
      List<ActionSchemaRevision> result = apiInstance.searchActionSchemaRevisions(searchOqlMacroRevisionsRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ActionSchemasApi#searchActionSchemaRevisions");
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

[**List&lt;ActionSchemaRevision&gt;**](ActionSchemaRevision.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The schema&#39;s revisions, newest first. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="searchActionSchemas"></a>
# **searchActionSchemas**
> List&lt;ActionSchema&gt; searchActionSchemas(setCalculatedMetricRequestMachine)

Search action schemas

Lists your organization&#39;s action schemas. Filter by exact &#x60;id&#x60; or exact &#x60;name&#x60;; omit both to list every schema. Filters combine with AND. No match returns an empty list. Results are sorted by name.  An action schema defines the form an operator fills in from a Page Builder &#x60;button&#x60; component (which references it as &#x60;actionSchemaId&#x60;) and what the submission writes: - &#x60;inputs&#x60;: runtime context the schema needs, an object mapping a key to   &#x60;{\&quot;type\&quot;: \&quot;string\&quot; | \&quot;number\&quot; | \&quot;options\&quot;, \&quot;required\&quot;: &lt;bool&gt;}&#x60;. - &#x60;form_schema&#x60;: a JSON Schema (draft-07) for the form fields. A field can   take its choices from an input with &#x60;\&quot;x-options\&quot;: \&quot;{{inputs.&lt;key&gt;}}\&quot;&#x60;. - &#x60;ui_schema&#x60;: a react-jsonschema-form UI schema for those fields. - &#x60;write_template&#x60;: what a submission writes, with &#x60;{{formData.&lt;field&gt;}}&#x60;   and &#x60;{{now}}&#x60; expressions. &#x60;{}&#x60; is \&quot;spread mode\&quot;: all form data is   written under the schema&#39;s &#x60;name&#x60; with a &#x60;Responded At&#x60; timestamp.  Any user of the organization may search. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.ActionSchemasApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    ActionSchemasApi apiInstance = new ActionSchemasApi(defaultClient);
    SetCalculatedMetricRequestMachine setCalculatedMetricRequestMachine = new SetCalculatedMetricRequestMachine(); // SetCalculatedMetricRequestMachine | 
    try {
      List<ActionSchema> result = apiInstance.searchActionSchemas(setCalculatedMetricRequestMachine);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ActionSchemasApi#searchActionSchemas");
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

[**List&lt;ActionSchema&gt;**](ActionSchema.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The matching action schemas. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="setActionSchema"></a>
# **setActionSchema**
> ActionSchema setActionSchema(setActionSchemaRequest)

Create or update an action schema

**Create** (no &#x60;id&#x60;): &#x60;name&#x60; is required; &#x60;inputs&#x60;, &#x60;form_schema&#x60;, &#x60;ui_schema&#x60; and &#x60;write_template&#x60; default to &#x60;{}&#x60;. The schema is created in your organization. A name already used by another of your organization&#39;s schemas is a 409; update that schema by &#x60;id&#x60; instead. Create is not idempotent: repeating it after a success returns 409.  **Update** (with &#x60;id&#x60;): fields you omit (or send as &#x60;null&#x60;) keep their current value; send &#x60;{}&#x60; to clear one. Every update writes a new revision (see &#x60;search_action_schema_revisions&#x60;). Pass &#x60;expected_revision&#x60; (the &#x60;revision&#x60; from &#x60;search_action_schemas&#x60;) to fail with a 409 instead of overwriting a change someone else made since you read it. Another organization&#39;s schema, and a deleted one, is a 404.  &#x60;inputs&#x60;, &#x60;form_schema&#x60;, &#x60;ui_schema&#x60; and &#x60;write_template&#x60; must each be a JSON object (a string holding a JSON object is also accepted). Each value of &#x60;inputs&#x60; must be &#x60;{\&quot;type\&quot;: \&quot;string\&quot; | \&quot;number\&quot; | \&quot;options\&quot;, \&quot;required\&quot;: true | false}&#x60;. Template expressions are not checked. See &#x60;search_action_schemas&#x60; for what each field means.  Requires an organization admin token. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.ActionSchemasApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    ActionSchemasApi apiInstance = new ActionSchemasApi(defaultClient);
    SetActionSchemaRequest setActionSchemaRequest = new SetActionSchemaRequest(); // SetActionSchemaRequest | 
    try {
      ActionSchema result = apiInstance.setActionSchema(setActionSchemaRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ActionSchemasApi#setActionSchema");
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
| **setActionSchemaRequest** | [**SetActionSchemaRequest**](SetActionSchemaRequest.md)|  | |

### Return type

[**ActionSchema**](ActionSchema.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The action schema after set. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **409** | The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

