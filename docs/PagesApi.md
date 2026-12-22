# PagesApi

All URIs are relative to *https://api.oden.app*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**deletePage**](PagesApi.md#deletePage) | **POST** /v2/page/delete | Delete a page |
| [**deletePageComponentTemplate**](PagesApi.md#deletePageComponentTemplate) | **POST** /v2/page_component_template/delete | Delete a page component template |
| [**getPage**](PagesApi.md#getPage) | **POST** /v2/page/get | Get a page&#39;s full configuration |
| [**publishPage**](PagesApi.md#publishPage) | **POST** /v2/page/publish | Publish a page revision |
| [**restorePageRevision**](PagesApi.md#restorePageRevision) | **POST** /v2/page_revision/restore | Restore an earlier page revision |
| [**searchPageComponentTemplates**](PagesApi.md#searchPageComponentTemplates) | **POST** /v2/page_component_template/search | Search page component templates |
| [**searchPageRevisions**](PagesApi.md#searchPageRevisions) | **POST** /v2/page_revision/search | List a page&#39;s revisions |
| [**searchPageTemplates**](PagesApi.md#searchPageTemplates) | **POST** /v2/page_template/search | Search page templates |
| [**searchPages**](PagesApi.md#searchPages) | **POST** /v2/page/search | Search Page Builder pages |
| [**setPage**](PagesApi.md#setPage) | **POST** /v2/page/set | Create a page, or save a new revision of one |
| [**setPageComponentTemplate**](PagesApi.md#setPageComponentTemplate) | **POST** /v2/page_component_template/set | Create or update a page component template |


<a id="deletePage"></a>
# **deletePage**
> SearchUnmappedTagsRequestDevicesInner deletePage(searchUnmappedTagsRequestDevicesInner)

Delete a page

Deletes a page and its components. The history is kept but the page no longer appears in searches and cannot be read or restored through the API. Deleting a page that does not exist (or was already deleted) is a 404.  Requires an organization admin token. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.PagesApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    PagesApi apiInstance = new PagesApi(defaultClient);
    SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner = new SearchUnmappedTagsRequestDevicesInner(); // SearchUnmappedTagsRequestDevicesInner | 
    try {
      SearchUnmappedTagsRequestDevicesInner result = apiInstance.deletePage(searchUnmappedTagsRequestDevicesInner);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling PagesApi#deletePage");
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

[**SearchUnmappedTagsRequestDevicesInner**](SearchUnmappedTagsRequestDevicesInner.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The page was deleted. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="deletePageComponentTemplate"></a>
# **deletePageComponentTemplate**
> SearchUnmappedTagsRequestDevicesInner deletePageComponentTemplate(searchUnmappedTagsRequestDevicesInner)

Delete a page component template

Deletes one of your organization&#39;s component templates. Pages that copied its components keep them; a &#x60;templateLink&#x60; to it no longer resolves. Global templates can only be deleted by Oden admins.  Requires an organization admin token. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.PagesApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    PagesApi apiInstance = new PagesApi(defaultClient);
    SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner = new SearchUnmappedTagsRequestDevicesInner(); // SearchUnmappedTagsRequestDevicesInner | 
    try {
      SearchUnmappedTagsRequestDevicesInner result = apiInstance.deletePageComponentTemplate(searchUnmappedTagsRequestDevicesInner);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling PagesApi#deletePageComponentTemplate");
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

[**SearchUnmappedTagsRequestDevicesInner**](SearchUnmappedTagsRequestDevicesInner.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The template was deleted. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="getPage"></a>
# **getPage**
> Page getPage(getPageRequest)

Get a page&#39;s full configuration

Returns one page with its component tree, variables and config. Identify the page by &#x60;id&#x60; or by &#x60;url_slug&#x60;.  Which revision is returned: - default: the active (published) revision, which is what users see. - &#x60;draft: true&#x60;: the most recently written revision. This is an   unpublished draft when one has been saved since the last publish,   otherwise it is the active revision. Check &#x60;status&#x60;. - &#x60;revision: N&#x60;: that revision from the page&#39;s history (see   &#x60;search_page_revisions&#x60;).  &#x60;revision&#x60; and &#x60;draft&#x60; cannot be combined. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.PagesApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    PagesApi apiInstance = new PagesApi(defaultClient);
    GetPageRequest getPageRequest = new GetPageRequest(); // GetPageRequest | 
    try {
      Page result = apiInstance.getPage(getPageRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling PagesApi#getPage");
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
| **getPageRequest** | [**GetPageRequest**](GetPageRequest.md)|  | |

### Return type

[**Page**](Page.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The page. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="publishPage"></a>
# **publishPage**
> Page publishPage(publishPageRequest)

Publish a page revision

Makes a revision the active one users see. Omit &#x60;revision&#x60; to publish the latest revision (normally the draft saved with &#x60;set_page&#x60; &#x60;as_draft: true&#x60;). Publishing the revision that is already active is a no-op that returns the page.  To bring back an older, superseded revision use &#x60;restore_page_revision&#x60; instead, which copies it into a new revision.  Requires an organization admin token. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.PagesApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    PagesApi apiInstance = new PagesApi(defaultClient);
    PublishPageRequest publishPageRequest = new PublishPageRequest(); // PublishPageRequest | 
    try {
      Page result = apiInstance.publishPage(publishPageRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling PagesApi#publishPage");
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
| **publishPageRequest** | [**PublishPageRequest**](PublishPageRequest.md)|  | |

### Return type

[**Page**](Page.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The active revision after publishing. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **409** | The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="restorePageRevision"></a>
# **restorePageRevision**
> Page restorePageRevision(restorePageRevisionRequest)

Restore an earlier page revision

Copies revision &#x60;revision&#x60; (metadata and component tree) into a new revision of the page. History is kept: the restored content gets the next revision number. Published immediately unless &#x60;as_draft: true&#x60;. The same dataset and template checks as &#x60;set_page&#x60; apply.  &#x60;expected_revision&#x60; works as in &#x60;set_page&#x60;.  Requires an organization admin token. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.PagesApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    PagesApi apiInstance = new PagesApi(defaultClient);
    RestorePageRevisionRequest restorePageRevisionRequest = new RestorePageRevisionRequest(); // RestorePageRevisionRequest | 
    try {
      Page result = apiInstance.restorePageRevision(restorePageRevisionRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling PagesApi#restorePageRevision");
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
| **restorePageRevisionRequest** | [**RestorePageRevisionRequest**](RestorePageRevisionRequest.md)|  | |

### Return type

[**Page**](Page.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The new revision holding the restored content. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **409** | The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="searchPageComponentTemplates"></a>
# **searchPageComponentTemplates**
> List&lt;PageComponentTemplate&gt; searchPageComponentTemplates(setCalculatedMetricRequestMachine)

Search page component templates

Lists the reusable component subtrees available to your organization: its own and Oden&#39;s global ones (&#x60;global: true&#x60;). Filter by &#x60;id&#x60; or by &#x60;name&#x60; (case-insensitive substring).  A template&#39;s &#x60;config&#x60; is normally &#x60;{\&quot;root_id\&quot;: \&quot;...\&quot;, \&quot;components\&quot;: [{\&quot;id\&quot;, \&quot;parent_id\&quot;, \&quot;type\&quot;, \&quot;parameters\&quot;}]}&#x60;. To use one, copy its components into a page with &#x60;set_page&#x60; (new ids are fine) and optionally set &#x60;templateLink: {\&quot;templateId\&quot;: \&quot;&lt;id&gt;\&quot;}&#x60; in the root component&#39;s &#x60;parameters&#x60;. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.PagesApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    PagesApi apiInstance = new PagesApi(defaultClient);
    SetCalculatedMetricRequestMachine setCalculatedMetricRequestMachine = new SetCalculatedMetricRequestMachine(); // SetCalculatedMetricRequestMachine | 
    try {
      List<PageComponentTemplate> result = apiInstance.searchPageComponentTemplates(setCalculatedMetricRequestMachine);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling PagesApi#searchPageComponentTemplates");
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

[**List&lt;PageComponentTemplate&gt;**](PageComponentTemplate.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The matching component templates. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="searchPageRevisions"></a>
# **searchPageRevisions**
> List&lt;PageRevision&gt; searchPageRevisions(searchPageRevisionsRequest)

List a page&#39;s revisions

Lists a page&#39;s revisions, newest first, without their components. Use &#x60;get_page&#x60; with &#x60;revision&#x60; to read one in full.  &#x60;status&#x60; is &#x60;active&#x60; for the published revision, &#x60;draft&#x60; for a revision saved as a draft and never published, and &#x60;inactive&#x60; for a revision that was active earlier and has been superseded. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.PagesApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    PagesApi apiInstance = new PagesApi(defaultClient);
    SearchPageRevisionsRequest searchPageRevisionsRequest = new SearchPageRevisionsRequest(); // SearchPageRevisionsRequest | 
    try {
      List<PageRevision> result = apiInstance.searchPageRevisions(searchPageRevisionsRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling PagesApi#searchPageRevisions");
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
| **searchPageRevisionsRequest** | [**SearchPageRevisionsRequest**](SearchPageRevisionsRequest.md)|  | |

### Return type

[**List&lt;PageRevision&gt;**](PageRevision.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The revisions, newest first. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="searchPageTemplates"></a>
# **searchPageTemplates**
> List&lt;PageTemplate&gt; searchPageTemplates(setCalculatedMetricRequestMachine)

Search page templates

Lists the whole-page templates available to your organization: its own and Oden&#39;s global ones (&#x60;global: true&#x60;). Filter by &#x60;id&#x60; or by &#x60;name&#x60; (case-insensitive substring). Read-only. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.PagesApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    PagesApi apiInstance = new PagesApi(defaultClient);
    SetCalculatedMetricRequestMachine setCalculatedMetricRequestMachine = new SetCalculatedMetricRequestMachine(); // SetCalculatedMetricRequestMachine | 
    try {
      List<PageTemplate> result = apiInstance.searchPageTemplates(setCalculatedMetricRequestMachine);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling PagesApi#searchPageTemplates");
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

[**List&lt;PageTemplate&gt;**](PageTemplate.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The matching templates. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="searchPages"></a>
# **searchPages**
> List&lt;Page&gt; searchPages(searchPagesRequest)

Search Page Builder pages

Lists your organization&#39;s Page Builder pages (the successor to dashboards). Returns metadata only; use &#x60;get_page&#x60; for a page&#39;s components, variables and config.  Every filter is optional and they combine with AND: &#x60;id&#x60; and &#x60;url_slug&#x60; match exactly, &#x60;name&#x60; is a case-insensitive substring match, &#x60;label&#x60; matches any label value. Results are sorted by name.  Any user of the organization can read its pages. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.PagesApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    PagesApi apiInstance = new PagesApi(defaultClient);
    SearchPagesRequest searchPagesRequest = new SearchPagesRequest(); // SearchPagesRequest | 
    try {
      List<Page> result = apiInstance.searchPages(searchPagesRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling PagesApi#searchPages");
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
| **searchPagesRequest** | [**SearchPagesRequest**](SearchPagesRequest.md)|  | |

### Return type

[**List&lt;Page&gt;**](Page.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The matching pages. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="setPage"></a>
# **setPage**
> Page setPage(setPageRequest)

Create a page, or save a new revision of one

**Create** (no &#x60;id&#x60;): &#x60;name&#x60; and &#x60;url_slug&#x60; are required. The page is created in your organization and published immediately; &#x60;as_draft&#x60; and &#x60;expected_revision&#x60; are not accepted on create.  **Update** (with &#x60;id&#x60;): writes a new revision. Fields you omit keep their current value. With &#x60;as_draft: true&#x60; the revision is saved as a draft that users do not see until &#x60;publish_page&#x60;; drafts are based on the latest revision. Without it the revision is published immediately and is based on the active revision (an unpublished draft is left in history, not merged).  &#x60;components&#x60;, when sent, is the **whole** component tree and replaces the previous one; omit it to keep the current tree. To change one component, read the page with &#x60;get_page&#x60;, edit the tree, and send it back. An empty list is rejected.  Component ids: keep the &#x60;id&#x60; of components already on the page. For new components use a placeholder such as &#x60;\&quot;new:tile-1\&quot;&#x60; and refer to it from &#x60;parent_id&#x60; or from inside other components&#39; &#x60;parameters&#x60; (e.g. &#x60;childOrder&#x60;, layout entries); the server replaces it with a new UUID everywhere it appears as a whole string or object key, so pick a placeholder that is not otherwise used in &#x60;parameters&#x60;. Any id that is not already on this page is treated as a placeholder. The response carries the final ids. Every &#x60;parent_id&#x60; must name another component in the request.  Datasets: every &#x60;datasetId&#x60; inside component &#x60;parameters&#x60; must be the id of an OQL macro of the page&#39;s organization or a global macro, and every &#x60;templateLink.templateId&#x60; must be a component template of the page&#39;s organization or a global one.  &#x60;expected_revision&#x60; enables optimistic concurrency: the write is refused with 409 when the page&#39;s latest revision is not that number. The check runs just before the write and is not atomic with it.  Requires an organization admin token. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.PagesApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    PagesApi apiInstance = new PagesApi(defaultClient);
    SetPageRequest setPageRequest = new SetPageRequest(); // SetPageRequest | 
    try {
      Page result = apiInstance.setPage(setPageRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling PagesApi#setPage");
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
| **setPageRequest** | [**SetPageRequest**](SetPageRequest.md)|  | |

### Return type

[**Page**](Page.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The revision that was written. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **409** | The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="setPageComponentTemplate"></a>
# **setPageComponentTemplate**
> PageComponentTemplate setPageComponentTemplate(pageComponentTemplate)

Create or update a page component template

**Create** (no &#x60;id&#x60;): &#x60;name&#x60; and &#x60;config&#x60; are required. The template belongs to your organization, or is global when &#x60;global: true&#x60;.  **Update** (with &#x60;id&#x60;): fields you omit keep their current value. A template cannot move between your organization and global.  Every &#x60;datasetId&#x60; inside &#x60;config&#x60; must be an OQL macro of the template&#39;s organization or a global macro (global templates may only reference global macros).  Requires an organization admin token; global templates can only be written by Oden admins. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.PagesApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    PagesApi apiInstance = new PagesApi(defaultClient);
    PageComponentTemplate pageComponentTemplate = new PageComponentTemplate(); // PageComponentTemplate | 
    try {
      PageComponentTemplate result = apiInstance.setPageComponentTemplate(pageComponentTemplate);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling PagesApi#setPageComponentTemplate");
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
| **pageComponentTemplate** | [**PageComponentTemplate**](PageComponentTemplate.md)|  | |

### Return type

[**PageComponentTemplate**](PageComponentTemplate.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The template after the write. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

