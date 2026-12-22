# AlertsApi

All URIs are relative to *https://api.oden.app*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**disableAlert**](AlertsApi.md#disableAlert) | **POST** /v2/alert/disable | Disable a threshold alert |
| [**searchAlerts**](AlertsApi.md#searchAlerts) | **POST** /v2/alert/search | Search threshold alerts |
| [**setAlert**](AlertsApi.md#setAlert) | **POST** /v2/alert/set | Create or update a threshold alert |


<a id="disableAlert"></a>
# **disableAlert**
> Alert disableAlert(searchUnmappedTagsRequestDevicesInner)

Disable a threshold alert

Stops an alert from firing by setting &#x60;active: false&#x60;. Alerts cannot be deleted: a disabled alert keeps its definition, lines and subscribers, still appears in &#x60;search_alerts&#x60;, and comes back with &#x60;set_alert&#x60; and &#x60;active: true&#x60;. Disabling an alert that is already disabled returns it unchanged.  Requires an organization admin token, plus write permission on a target alert&#39;s lines. A state-duration alert&#39;s lines cannot be read yet, so disabling one checks only the organization admin role. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.AlertsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    AlertsApi apiInstance = new AlertsApi(defaultClient);
    SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner = new SearchUnmappedTagsRequestDevicesInner(); // SearchUnmappedTagsRequestDevicesInner | 
    try {
      Alert result = apiInstance.disableAlert(searchUnmappedTagsRequestDevicesInner);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling AlertsApi#disableAlert");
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

[**Alert**](Alert.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The alert after it was disabled. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="searchAlerts"></a>
# **searchAlerts**
> List&lt;Alert&gt; searchAlerts(searchAlertsRequest)

Search threshold alerts

Returns your organization&#39;s threshold alerts (the platform&#39;s \&quot;Manage Organization - Alerts\&quot;), optionally filtered by &#x60;id&#x60;, exact &#x60;name&#x60;, &#x60;kind&#x60;, or &#x60;active&#x60;. Omit every filter to list all alerts, enabled and disabled.  There are two kinds: - &#x60;target&#x60;: fires when a metric group&#39;s value on a line stays past a   limit derived from the running product&#39;s target for at least   &#x60;duration_seconds&#x60;, while the line is in &#x60;category&#x60;. The limit is   &#x60;usl * scale + offset&#x60; for &#x60;bound: upper&#x60; and &#x60;lsl * scale + offset&#x60;   for &#x60;bound: lower&#x60;. - &#x60;state_duration&#x60;: fires when a line stays in &#x60;category&#x60; (and, if set,   the state reason &#x60;reason_name&#x60;) for at least &#x60;duration_seconds&#x60;.  Each alert lists its email &#x60;subscriptions&#x60;. &#x60;lines&#x60; is listed for target alerts. It is omitted for state-duration alerts because the platform cannot list their lines yet.  Any user in the organization may search. Target alerts on lines you cannot read are left out. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.AlertsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    AlertsApi apiInstance = new AlertsApi(defaultClient);
    SearchAlertsRequest searchAlertsRequest = new SearchAlertsRequest(); // SearchAlertsRequest | 
    try {
      List<Alert> result = apiInstance.searchAlerts(searchAlertsRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling AlertsApi#searchAlerts");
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
| **searchAlertsRequest** | [**SearchAlertsRequest**](SearchAlertsRequest.md)|  | |

### Return type

[**List&lt;Alert&gt;**](Alert.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The matching alerts. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

<a id="setAlert"></a>
# **setAlert**
> Alert setAlert(setAlertRequest)

Create or update a threshold alert

**Create** (no &#x60;id&#x60;): &#x60;kind&#x60;, &#x60;name&#x60;, &#x60;category&#x60;, &#x60;duration_seconds&#x60; and at least one entry in &#x60;lines&#x60; are required. Target alerts also need &#x60;metric_group&#x60; and &#x60;bound&#x60;. &#x60;scale&#x60; defaults to 1, &#x60;offset&#x60; to 0, and &#x60;active&#x60; to true. A name that another alert of your organization already uses is a 409, so a retried create does not make a duplicate.  **Update** (with &#x60;id&#x60;): fields you omit keep their current value. &#x60;kind&#x60; cannot change. Send &#x60;reason_name: \&quot;\&quot;&#x60; to clear a state-duration alert&#39;s reason.  &#x60;lines&#x60; and &#x60;subscriptions.emails&#x60; **add to** what the alert already has. Lines and subscribers cannot be removed through this API. To stop an alert, call &#x60;disable_alert&#x60; (or send &#x60;active: false&#x60;). Re-sending a line or email that is already attached is a no-op. &#x60;auto_snooze_seconds&#x60; and &#x60;once_per_violation&#x60; apply to every email in this request&#39;s &#x60;subscriptions.emails&#x60;. A new subscriber without them gets 1800 seconds and true.  References: - &#x60;lines&#x60;: each by &#x60;id&#x60;, by &#x60;name&#x60; plus &#x60;factory&#x60;, or by &#x60;secondary_name&#x60;. - &#x60;metric_group&#x60;: by &#x60;id&#x60; or &#x60;name&#x60;. - &#x60;category&#x60;: by &#x60;id&#x60; or &#x60;name&#x60;. It can be one of your organization&#39;s   categories or a built-in one. - &#x60;reason_name&#x60; (state-duration only): must be a state reason under   &#x60;category&#x60; on at least one line in this request&#39;s &#x60;lines&#x60;. It is   checked whenever &#x60;reason_name&#x60; or &#x60;category&#x60; is sent, so include a   line that defines the reason in those updates.  Everything referenced must belong to your organization. You also need write permission on every line in &#x60;lines&#x60; and, for a target alert being updated, on the lines it already has. A state-duration alert&#39;s existing lines cannot be read yet, so an update to one checks only the lines in the request.  Requires an organization admin token. A token not associated with an organization gets a 403. 

### Example
```java
// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.models.*;
import oden.api.AlertsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    AlertsApi apiInstance = new AlertsApi(defaultClient);
    SetAlertRequest setAlertRequest = new SetAlertRequest(); // SetAlertRequest | 
    try {
      Alert result = apiInstance.setAlert(setAlertRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling AlertsApi#setAlert");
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
| **setAlertRequest** | [**SetAlertRequest**](SetAlertRequest.md)|  | |

### Return type

[**Alert**](Alert.md)

### Authorization

[APIKeyAuth](../README.md#APIKeyAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The alert after set. |  -  |
| **400** | The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  |  -  |
| **401** | User has provided either no credentials or invalid credentials |  -  |
| **403** | User has provided valid credentials but is not authorized to access the entity  |  -  |
| **404** | Entity not found |  -  |
| **409** | The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  |  -  |
| **500** | An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  |  -  |

