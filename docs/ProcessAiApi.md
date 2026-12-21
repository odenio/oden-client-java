# ProcessAiApi

All URIs are relative to *https://api.oden.app*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**getProcessAiConfig**](ProcessAiApi.md#getProcessAiConfig) | **POST** /v2/process_ai_config/search | Get the Process AI config for a line |
| [**searchProcessAiConfigRevisions**](ProcessAiApi.md#searchProcessAiConfigRevisions) | **POST** /v2/process_ai_config_revisions/search | List revisions of a line&#39;s Process AI config |
| [**setProcessAiConfig**](ProcessAiApi.md#setProcessAiConfig) | **POST** /v2/process_ai_config/set | Save and publish a line&#39;s Process AI config |


<a id="getProcessAiConfig"></a>
# **getProcessAiConfig**
> ProcessAIConfig getProcessAiConfig(getProcessAiConfigRequest)

Get the Process AI config for a line

Returns the current (latest revision) Process AI configuration for one line. Identify the line by &#x60;id&#x60;, or by &#x60;name&#x60; plus &#x60;factory&#x60;.  &#x60;config&#x60; is the full configuration document the Platform UI edits: &#x60;stages[]&#x60; (each with &#x60;stageId&#x60;, &#x60;stageName&#x60;, &#x60;stageStatusOQL&#x60;, &#x60;processMetrics[]&#x60;, &#x60;recommendation&#x60;, &#x60;stablePeriods&#x60;, &#x60;currentConditions&#x60;), &#x60;monitorValues[]&#x60;, &#x60;footerValues[]&#x60;, &#x60;variables[]&#x60;, &#x60;valueCapture&#x60;, &#x60;version&#x60; and &#x60;description&#x60;.  &#x60;revision&#x60; is the number to pass back to &#x60;set_process_ai_config&#x60; for optimistic concurrency. A line that only has a legacy (v1) config is returned converted to the stage-based format, with no &#x60;revision&#x60; or &#x60;frontend_config_id&#x60;; saving it creates the first stage-based revision.  Returns 404 when the line does not exist, belongs to another organization, or has no Process AI config. Requires read permission on the line. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.ProcessAiApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    ProcessAiApi apiInstance = new ProcessAiApi(defaultClient);
    GetProcessAiConfigRequest getProcessAiConfigRequest = new GetProcessAiConfigRequest(); // GetProcessAiConfigRequest | 
    try {
      ProcessAIConfig result = apiInstance.getProcessAiConfig(getProcessAiConfigRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ProcessAiApi#getProcessAiConfig");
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
| **getProcessAiConfigRequest** | [**GetProcessAiConfigRequest**](GetProcessAiConfigRequest.md)|  | |

### Return type

[**ProcessAIConfig**](ProcessAIConfig.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The current Process AI config for the line. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **409** | A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="searchProcessAiConfigRevisions"></a>
# **searchProcessAiConfigRevisions**
> List&lt;ProcessAIConfig&gt; searchProcessAiConfigRevisions(searchProcessAiConfigRevisionsRequest)

List revisions of a line&#39;s Process AI config

Returns the revision history of a line&#39;s stage-based Process AI config, newest first, including the full &#x60;config&#x60; of each revision, when it became active (&#x60;valid_from&#x60;), when it was superseded (&#x60;valid_to&#x60;, absent for the current revision) and who saved it.  &#x60;limit&#x60; caps how many revisions are returned (default 10, maximum 50). To roll back, pass an older revision&#39;s &#x60;config&#x60; to &#x60;set_process_ai_config&#x60; with the current &#x60;revision&#x60;.  Returns 404 when the line does not exist or belongs to another organization, and an empty list when the line has no stage-based config. Requires read permission on the line. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.ProcessAiApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    ProcessAiApi apiInstance = new ProcessAiApi(defaultClient);
    SearchProcessAiConfigRevisionsRequest searchProcessAiConfigRevisionsRequest = new SearchProcessAiConfigRevisionsRequest(); // SearchProcessAiConfigRevisionsRequest | 
    try {
      List<ProcessAIConfig> result = apiInstance.searchProcessAiConfigRevisions(searchProcessAiConfigRevisionsRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ProcessAiApi#searchProcessAiConfigRevisions");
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
| **searchProcessAiConfigRevisionsRequest** | [**SearchProcessAiConfigRevisionsRequest**](SearchProcessAiConfigRevisionsRequest.md)|  | |

### Return type

[**List&lt;ProcessAIConfig&gt;**](ProcessAIConfig.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Revisions of the line&#39;s Process AI config, newest first. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **409** | A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="setProcessAiConfig"></a>
# **setProcessAiConfig**
> ProcessAIConfig setProcessAiConfig(setProcessAiConfigRequest)

Save and publish a line&#39;s Process AI config

Replaces the whole Process AI config of a line with &#x60;config&#x60; and publishes it, exactly as Save + Publish in the Platform UI does. Read the current config with &#x60;get_process_ai_config&#x60;, edit it, and send the full document back; fields you leave out of &#x60;config&#x60; are not kept. &#x60;config&#x60; must be a JSON object; only the parts the save acts on (&#x60;stages&#x60;, &#x60;processMetrics[].metricGroupId&#x60;, &#x60;stageStatusOQL&#x60;, &#x60;variables&#x60;) are validated.  Creates the line&#39;s config if it has none, otherwise writes a new revision. Pass the &#x60;revision&#x60; you read to fail with 409 instead of overwriting a newer save; omit it to write unconditionally (and when the line has no config yet).  Saving also, in one transaction: - ensures the &#x60;process_ai_active_recommendation&#x60; and &#x60;Operator Session&#x60;   custom interval types exist with an AUTO workflow on the line; - for every distinct &#x60;processMetrics[].metricGroupId&#x60;, upserts a   recommendation metric (&#x60;&lt;metric name&gt;-rec&#x60;) on the line, a   recommendation metric group and the mapping between them; - when stage status intervals are enabled for the organization,   creates or updates the scheduled query behind each stage&#39;s   &#x60;stageStatusOQL&#x60; (writing &#x60;intervalTypeId&#x60;, &#x60;customIntervalTypeId&#x60;,   &#x60;intervalTypeName&#x60; and &#x60;scheduledQueryId&#x60; back into the stage) and   disables managed stage status queries for the line that no stage   references any more.  Every &#x60;metricGroupId&#x60; and &#x60;scheduledQueryId&#x60; must belong to the line&#39;s organization (404 otherwise). Requires write permission on the line; creating, updating or disabling stage status scheduled queries also requires an organization admin token. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.ProcessAiApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    ProcessAiApi apiInstance = new ProcessAiApi(defaultClient);
    SetProcessAiConfigRequest setProcessAiConfigRequest = new SetProcessAiConfigRequest(); // SetProcessAiConfigRequest | 
    try {
      ProcessAIConfig result = apiInstance.setProcessAiConfig(setProcessAiConfigRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ProcessAiApi#setProcessAiConfig");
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
| **setProcessAiConfigRequest** | [**SetProcessAiConfigRequest**](SetProcessAiConfigRequest.md)|  | |

### Return type

[**ProcessAIConfig**](ProcessAIConfig.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The saved Process AI config. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **409** | The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

