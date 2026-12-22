/*
 * Oden API
 * The Oden Private Partner API exposes RESTful API endpoints for clients to get, create and update data on the Oden Platform.  The API is based on the OpenAPI 3.0 specification. ### Current Version The URL, and host, for the current version is [https://api.oden.app/v2](https://api.oden.app/v2).  ### Oden's Data Model - **Organization**: This represents the Organization registered as an Oden customer. An organization has an associated collection of users, factories, lines, etc. This is the entity a specific authentication token is associated with. - **Asset** or **Machinegroup**: Assets, or machinegroups, are collections of machines, which may either be a **Factory** or a **Line**:   - **Factory**: Factories are collections of lines, representing a particular manufacturing location.     - **Line**: Lines are collections of machines, often representing a particular production line. Lines may also have **Products** mapped to them, indicating what is currently being manufactured by the specific line.       - **Machine**: Machines are the physical machines that make up a line - **Product**: Products capture what entities a manufacturer produces - **Interval**: An interval is a period of time that takes place on a manufacturing line and expresses some business concern. It's Oden's way of making metrics aggregatable, traceable, and relatable to a manufacturer.   - **Run**: A run is a production interval that labels a period of production as being work on some single product   - **Batch**: A batch is a production interval that represents a portion of a particular run   - **State**: A state is an interval that tracks the availability or utilization of a line     - **State Category**: A state category describes what state a line is in - such as ex. uptime, downtime, scrapping, etc.     - **State Reason**: A state reason describes why a line is in a particular state - such as \"maintenance\" being a reason for the category \"downtime\".   - **Custom**: A custom interval can track any other type of interval-based data a manufacturer might want to analyze. These are created on a per-factory basis. - **Target**: Targets specify values and upper/lower thresholds for metrics when specific products are running on specific lines - **Scrap/Yield**: Scrap/yield output specifies amount of produced product on a line during either a run or batch interval. Oden will categorize all output as either scrap or yield - as specified by the Scrap Yield Schema for a given factory. If you have other categories, like rework/blocked/off-grade, you must choose between categorizing those amounts as either good or bad production by specifying as scrap or yield. Clients may also add scrap codes (i.e., reasons) to a given Scrap Yield Data entry.   - **Scrap Code**: A scrap code is a code that explains the reason for a scrap/yield raw data input - such as \"Rework\" - **Quality Test**: Quality Tests are results of quality assurance tests done on site, and uploaded to Oden. They may be attached to a single Batch or Run. - **Metric**: Known in factories as \"tags\", metrics are the raw data that is collected by Oden from the machines and devices on the factory floor. - **Metric Group**: Metric groups are metrics that represent the same thing across different lines. They provide common display names for tags and allow labeling groups of tags as measuring key types of data like performance or production. - **Maintenance Work Order**: A maintenance work order can be used to track work orders maintained in MaintainX and associate them with an Oden line.   ### Best Practices Under the current implementation, the Oden API does not rate limit requests from clients.  However, rate limiting will be introduced in the near future and it is recommended that users design their API clients to not exceed a request rate of **one per second**.  ### Schema All v2 API access is over HTTPS and accessed from https://api.oden.app/v2 All data is sent and received as JSON.  API requests with duplicate keys will process only the data for the first key detected and ignore the rest, so it's not recommended. Batching multiple messages in this way is currently not possible.   - Example of duplicate key in JSON: {\"raw_data\":{\"scrap\":\"10\",\"scrap\":\"100\"}}  All timestamps are returned in [ISO 8601](https://en.wikipedia.org/wiki/ISO_8601#Times) format:    `YYYY-MM-DDTHH:MM:SSZ`  All durations are returned in [ISO 8601](https://en.wikipedia.org/wiki/ISO_8601#Times) format with the largest unit of time being the hour:     `PT[n]H[n]M[n]S`  All timestamps sent to the API in POST requests should be in ISO 8601 format. ### HTTP Verbs The ONLY HTTP call type (sometimes called *verb* or *method*) used within Oden's API is **POST**. There are three actions supported via a **POST**; call, search, set, and delete, together supporting CRUD operations;   - **search** requests are used to search for and *read* objects in the Oden Platform       - All Oden Objects may be uniquely identified by some combination of, or a single, parameter.         - Ex a `line` my be identified by either:           - `id`           - `name` AND `factory`   - **set** requests are used to *create* or *update* objects   - **delete** requests are used to *delete* objects. If a delete endpoint is not yet implemented for a given object, users may choose to update the values of a specific entity to null or 0 values.  ### URI Components All endpoints may be accessed with the URI pattern: `https://api.oden.app/v2/{object}/{action}`  Where:   - `object` is the name of the object being requested:        - `factory`, `quality_test`, `interval`, `line`, etc...   - `action` is the name of the action being requested     - `search` , `set` , `delete`  e.g. `https://api.oden.app/v2/factory/search`  # Authentication Clients can authenticate through the v2 API using a Token provided by Oden. Tokens are opaque strings similar to [Bearer](https://swagger.io/docs/specification/authentication/bearer-authentication/) tokens that the client must pass in the [HTTP Authorization request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Authorization) in every request. The syntax is as follows:  `Authorization: <type> <credentials>`  Where \\<type\\> is \"Token\" and \\<credentials\\> is the Token string. For example:  `Authorization: Token tokenStringProvidedByOden`  Authenticating with an invalid Token will return `401 Unauthorized Error`.  Authenticating with a Token that is not authorized to read requested data will return `403 Forbidden Error`.  Some endpoints may require requests to be broken out by machinegroup (i.e., line or factory) and the number of requests would scale accordingly. This multiplicity should be taken into consideration when deciding on the frequency the API client makes requests to the Oden endpoints.  To authenticate in this [UI](https://api.oden.app/v2/ui/), click the Lock icon, and copy/paste the token into the Authorize box. 
 *
 * The version of the OpenAPI document: 2.0.0
 * Contact: support@oden.io
 *
 * NOTE: This class is auto generated by OpenAPI Generator (https://openapi-generator.tech).
 * https://openapi-generator.tech
 * Do not edit the class manually.
 */


package oden.api;

import oden.ApiCallback;
import oden.ApiClient;
import oden.ApiException;
import oden.ApiResponse;
import oden.Configuration;
import oden.Pair;
import oden.ProgressRequestBody;
import oden.ProgressResponseBody;

import com.google.gson.reflect.TypeToken;

import java.io.IOException;


import oden.model.Alert;
import oden.model.GenericError;
import oden.model.SearchAlertsRequest;
import oden.model.SearchLines400Response;
import oden.model.SearchLines500Response;
import oden.model.SearchUnmappedTagsRequestDevicesInner;
import oden.model.SetAlertRequest;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AlertsApi {
    private ApiClient localVarApiClient;
    private int localHostIndex;
    private String localCustomBaseUrl;

    public AlertsApi() {
        this(Configuration.getDefaultApiClient());
    }

    public AlertsApi(ApiClient apiClient) {
        this.localVarApiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return localVarApiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.localVarApiClient = apiClient;
    }

    public int getHostIndex() {
        return localHostIndex;
    }

    public void setHostIndex(int hostIndex) {
        this.localHostIndex = hostIndex;
    }

    public String getCustomBaseUrl() {
        return localCustomBaseUrl;
    }

    public void setCustomBaseUrl(String customBaseUrl) {
        this.localCustomBaseUrl = customBaseUrl;
    }

    /**
     * Build call for disableAlert
     * @param searchUnmappedTagsRequestDevicesInner  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The alert after it was disabled. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call disableAlertCall(@javax.annotation.Nonnull SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = searchUnmappedTagsRequestDevicesInner;

        // create path and map variables
        String localVarPath = "/v2/alert/disable";

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "APIKeyAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "POST", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @SuppressWarnings("rawtypes")
    private okhttp3.Call disableAlertValidateBeforeCall(@javax.annotation.Nonnull SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'searchUnmappedTagsRequestDevicesInner' is set
        if (searchUnmappedTagsRequestDevicesInner == null) {
            throw new ApiException("Missing the required parameter 'searchUnmappedTagsRequestDevicesInner' when calling disableAlert(Async)");
        }

        return disableAlertCall(searchUnmappedTagsRequestDevicesInner, _callback);

    }

    /**
     * Disable a threshold alert
     * Stops an alert from firing by setting &#x60;active: false&#x60;. Alerts cannot be deleted: a disabled alert keeps its definition, lines and subscribers, still appears in &#x60;search_alerts&#x60;, and comes back with &#x60;set_alert&#x60; and &#x60;active: true&#x60;. Disabling an alert that is already disabled returns it unchanged.  Requires an organization admin token, plus write permission on a target alert&#39;s lines. A state-duration alert&#39;s lines cannot be read yet, so disabling one checks only the organization admin role. 
     * @param searchUnmappedTagsRequestDevicesInner  (required)
     * @return Alert
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The alert after it was disabled. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public Alert disableAlert(@javax.annotation.Nonnull SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner) throws ApiException {
        ApiResponse<Alert> localVarResp = disableAlertWithHttpInfo(searchUnmappedTagsRequestDevicesInner);
        return localVarResp.getData();
    }

    /**
     * Disable a threshold alert
     * Stops an alert from firing by setting &#x60;active: false&#x60;. Alerts cannot be deleted: a disabled alert keeps its definition, lines and subscribers, still appears in &#x60;search_alerts&#x60;, and comes back with &#x60;set_alert&#x60; and &#x60;active: true&#x60;. Disabling an alert that is already disabled returns it unchanged.  Requires an organization admin token, plus write permission on a target alert&#39;s lines. A state-duration alert&#39;s lines cannot be read yet, so disabling one checks only the organization admin role. 
     * @param searchUnmappedTagsRequestDevicesInner  (required)
     * @return ApiResponse&lt;Alert&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The alert after it was disabled. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<Alert> disableAlertWithHttpInfo(@javax.annotation.Nonnull SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner) throws ApiException {
        okhttp3.Call localVarCall = disableAlertValidateBeforeCall(searchUnmappedTagsRequestDevicesInner, null);
        Type localVarReturnType = new TypeToken<Alert>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Disable a threshold alert (asynchronously)
     * Stops an alert from firing by setting &#x60;active: false&#x60;. Alerts cannot be deleted: a disabled alert keeps its definition, lines and subscribers, still appears in &#x60;search_alerts&#x60;, and comes back with &#x60;set_alert&#x60; and &#x60;active: true&#x60;. Disabling an alert that is already disabled returns it unchanged.  Requires an organization admin token, plus write permission on a target alert&#39;s lines. A state-duration alert&#39;s lines cannot be read yet, so disabling one checks only the organization admin role. 
     * @param searchUnmappedTagsRequestDevicesInner  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The alert after it was disabled. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call disableAlertAsync(@javax.annotation.Nonnull SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner, final ApiCallback<Alert> _callback) throws ApiException {

        okhttp3.Call localVarCall = disableAlertValidateBeforeCall(searchUnmappedTagsRequestDevicesInner, _callback);
        Type localVarReturnType = new TypeToken<Alert>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for searchAlerts
     * @param searchAlertsRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The matching alerts. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call searchAlertsCall(@javax.annotation.Nonnull SearchAlertsRequest searchAlertsRequest, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = searchAlertsRequest;

        // create path and map variables
        String localVarPath = "/v2/alert/search";

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "APIKeyAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "POST", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @SuppressWarnings("rawtypes")
    private okhttp3.Call searchAlertsValidateBeforeCall(@javax.annotation.Nonnull SearchAlertsRequest searchAlertsRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'searchAlertsRequest' is set
        if (searchAlertsRequest == null) {
            throw new ApiException("Missing the required parameter 'searchAlertsRequest' when calling searchAlerts(Async)");
        }

        return searchAlertsCall(searchAlertsRequest, _callback);

    }

    /**
     * Search threshold alerts
     * Returns your organization&#39;s threshold alerts (the platform&#39;s \&quot;Manage Organization - Alerts\&quot;), optionally filtered by &#x60;id&#x60;, exact &#x60;name&#x60;, &#x60;kind&#x60;, or &#x60;active&#x60;. Omit every filter to list all alerts, enabled and disabled.  There are two kinds: - &#x60;target&#x60;: fires when a metric group&#39;s value on a line stays past a   limit derived from the running product&#39;s target for at least   &#x60;duration_seconds&#x60;, while the line is in &#x60;category&#x60;. The limit is   &#x60;usl * scale + offset&#x60; for &#x60;bound: upper&#x60; and &#x60;lsl * scale + offset&#x60;   for &#x60;bound: lower&#x60;. - &#x60;state_duration&#x60;: fires when a line stays in &#x60;category&#x60; (and, if set,   the state reason &#x60;reason_name&#x60;) for at least &#x60;duration_seconds&#x60;.  Each alert lists its email &#x60;subscriptions&#x60;. &#x60;lines&#x60; is listed for target alerts. It is omitted for state-duration alerts because the platform cannot list their lines yet.  Any user in the organization may search. Target alerts on lines you cannot read are left out. 
     * @param searchAlertsRequest  (required)
     * @return List&lt;Alert&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The matching alerts. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public List<Alert> searchAlerts(@javax.annotation.Nonnull SearchAlertsRequest searchAlertsRequest) throws ApiException {
        ApiResponse<List<Alert>> localVarResp = searchAlertsWithHttpInfo(searchAlertsRequest);
        return localVarResp.getData();
    }

    /**
     * Search threshold alerts
     * Returns your organization&#39;s threshold alerts (the platform&#39;s \&quot;Manage Organization - Alerts\&quot;), optionally filtered by &#x60;id&#x60;, exact &#x60;name&#x60;, &#x60;kind&#x60;, or &#x60;active&#x60;. Omit every filter to list all alerts, enabled and disabled.  There are two kinds: - &#x60;target&#x60;: fires when a metric group&#39;s value on a line stays past a   limit derived from the running product&#39;s target for at least   &#x60;duration_seconds&#x60;, while the line is in &#x60;category&#x60;. The limit is   &#x60;usl * scale + offset&#x60; for &#x60;bound: upper&#x60; and &#x60;lsl * scale + offset&#x60;   for &#x60;bound: lower&#x60;. - &#x60;state_duration&#x60;: fires when a line stays in &#x60;category&#x60; (and, if set,   the state reason &#x60;reason_name&#x60;) for at least &#x60;duration_seconds&#x60;.  Each alert lists its email &#x60;subscriptions&#x60;. &#x60;lines&#x60; is listed for target alerts. It is omitted for state-duration alerts because the platform cannot list their lines yet.  Any user in the organization may search. Target alerts on lines you cannot read are left out. 
     * @param searchAlertsRequest  (required)
     * @return ApiResponse&lt;List&lt;Alert&gt;&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The matching alerts. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<List<Alert>> searchAlertsWithHttpInfo(@javax.annotation.Nonnull SearchAlertsRequest searchAlertsRequest) throws ApiException {
        okhttp3.Call localVarCall = searchAlertsValidateBeforeCall(searchAlertsRequest, null);
        Type localVarReturnType = new TypeToken<List<Alert>>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Search threshold alerts (asynchronously)
     * Returns your organization&#39;s threshold alerts (the platform&#39;s \&quot;Manage Organization - Alerts\&quot;), optionally filtered by &#x60;id&#x60;, exact &#x60;name&#x60;, &#x60;kind&#x60;, or &#x60;active&#x60;. Omit every filter to list all alerts, enabled and disabled.  There are two kinds: - &#x60;target&#x60;: fires when a metric group&#39;s value on a line stays past a   limit derived from the running product&#39;s target for at least   &#x60;duration_seconds&#x60;, while the line is in &#x60;category&#x60;. The limit is   &#x60;usl * scale + offset&#x60; for &#x60;bound: upper&#x60; and &#x60;lsl * scale + offset&#x60;   for &#x60;bound: lower&#x60;. - &#x60;state_duration&#x60;: fires when a line stays in &#x60;category&#x60; (and, if set,   the state reason &#x60;reason_name&#x60;) for at least &#x60;duration_seconds&#x60;.  Each alert lists its email &#x60;subscriptions&#x60;. &#x60;lines&#x60; is listed for target alerts. It is omitted for state-duration alerts because the platform cannot list their lines yet.  Any user in the organization may search. Target alerts on lines you cannot read are left out. 
     * @param searchAlertsRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The matching alerts. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call searchAlertsAsync(@javax.annotation.Nonnull SearchAlertsRequest searchAlertsRequest, final ApiCallback<List<Alert>> _callback) throws ApiException {

        okhttp3.Call localVarCall = searchAlertsValidateBeforeCall(searchAlertsRequest, _callback);
        Type localVarReturnType = new TypeToken<List<Alert>>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for setAlert
     * @param setAlertRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The alert after set. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call setAlertCall(@javax.annotation.Nonnull SetAlertRequest setAlertRequest, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = setAlertRequest;

        // create path and map variables
        String localVarPath = "/v2/alert/set";

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "APIKeyAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "POST", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @SuppressWarnings("rawtypes")
    private okhttp3.Call setAlertValidateBeforeCall(@javax.annotation.Nonnull SetAlertRequest setAlertRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'setAlertRequest' is set
        if (setAlertRequest == null) {
            throw new ApiException("Missing the required parameter 'setAlertRequest' when calling setAlert(Async)");
        }

        return setAlertCall(setAlertRequest, _callback);

    }

    /**
     * Create or update a threshold alert
     * **Create** (no &#x60;id&#x60;): &#x60;kind&#x60;, &#x60;name&#x60;, &#x60;category&#x60;, &#x60;duration_seconds&#x60; and at least one entry in &#x60;lines&#x60; are required. Target alerts also need &#x60;metric_group&#x60; and &#x60;bound&#x60;. &#x60;scale&#x60; defaults to 1, &#x60;offset&#x60; to 0, and &#x60;active&#x60; to true. A name that another alert of your organization already uses is a 409, so a retried create does not make a duplicate.  **Update** (with &#x60;id&#x60;): fields you omit keep their current value. &#x60;kind&#x60; cannot change. Send &#x60;reason_name: \&quot;\&quot;&#x60; to clear a state-duration alert&#39;s reason.  &#x60;lines&#x60; and &#x60;subscriptions.emails&#x60; **add to** what the alert already has. Lines and subscribers cannot be removed through this API. To stop an alert, call &#x60;disable_alert&#x60; (or send &#x60;active: false&#x60;). Re-sending a line or email that is already attached is a no-op. &#x60;auto_snooze_seconds&#x60; and &#x60;once_per_violation&#x60; apply to every email in this request&#39;s &#x60;subscriptions.emails&#x60;. A new subscriber without them gets 1800 seconds and true.  References: - &#x60;lines&#x60;: each by &#x60;id&#x60;, by &#x60;name&#x60; plus &#x60;factory&#x60;, or by &#x60;secondary_name&#x60;. - &#x60;metric_group&#x60;: by &#x60;id&#x60; or &#x60;name&#x60;. - &#x60;category&#x60;: by &#x60;id&#x60; or &#x60;name&#x60;. It can be one of your organization&#39;s   categories or a built-in one. - &#x60;reason_name&#x60; (state-duration only): must be a state reason under   &#x60;category&#x60; on at least one line in this request&#39;s &#x60;lines&#x60;. It is   checked whenever &#x60;reason_name&#x60; or &#x60;category&#x60; is sent, so include a   line that defines the reason in those updates.  Everything referenced must belong to your organization. You also need write permission on every line in &#x60;lines&#x60; and, for a target alert being updated, on the lines it already has. A state-duration alert&#39;s existing lines cannot be read yet, so an update to one checks only the lines in the request.  Requires an organization admin token. A token not associated with an organization gets a 403. 
     * @param setAlertRequest  (required)
     * @return Alert
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The alert after set. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public Alert setAlert(@javax.annotation.Nonnull SetAlertRequest setAlertRequest) throws ApiException {
        ApiResponse<Alert> localVarResp = setAlertWithHttpInfo(setAlertRequest);
        return localVarResp.getData();
    }

    /**
     * Create or update a threshold alert
     * **Create** (no &#x60;id&#x60;): &#x60;kind&#x60;, &#x60;name&#x60;, &#x60;category&#x60;, &#x60;duration_seconds&#x60; and at least one entry in &#x60;lines&#x60; are required. Target alerts also need &#x60;metric_group&#x60; and &#x60;bound&#x60;. &#x60;scale&#x60; defaults to 1, &#x60;offset&#x60; to 0, and &#x60;active&#x60; to true. A name that another alert of your organization already uses is a 409, so a retried create does not make a duplicate.  **Update** (with &#x60;id&#x60;): fields you omit keep their current value. &#x60;kind&#x60; cannot change. Send &#x60;reason_name: \&quot;\&quot;&#x60; to clear a state-duration alert&#39;s reason.  &#x60;lines&#x60; and &#x60;subscriptions.emails&#x60; **add to** what the alert already has. Lines and subscribers cannot be removed through this API. To stop an alert, call &#x60;disable_alert&#x60; (or send &#x60;active: false&#x60;). Re-sending a line or email that is already attached is a no-op. &#x60;auto_snooze_seconds&#x60; and &#x60;once_per_violation&#x60; apply to every email in this request&#39;s &#x60;subscriptions.emails&#x60;. A new subscriber without them gets 1800 seconds and true.  References: - &#x60;lines&#x60;: each by &#x60;id&#x60;, by &#x60;name&#x60; plus &#x60;factory&#x60;, or by &#x60;secondary_name&#x60;. - &#x60;metric_group&#x60;: by &#x60;id&#x60; or &#x60;name&#x60;. - &#x60;category&#x60;: by &#x60;id&#x60; or &#x60;name&#x60;. It can be one of your organization&#39;s   categories or a built-in one. - &#x60;reason_name&#x60; (state-duration only): must be a state reason under   &#x60;category&#x60; on at least one line in this request&#39;s &#x60;lines&#x60;. It is   checked whenever &#x60;reason_name&#x60; or &#x60;category&#x60; is sent, so include a   line that defines the reason in those updates.  Everything referenced must belong to your organization. You also need write permission on every line in &#x60;lines&#x60; and, for a target alert being updated, on the lines it already has. A state-duration alert&#39;s existing lines cannot be read yet, so an update to one checks only the lines in the request.  Requires an organization admin token. A token not associated with an organization gets a 403. 
     * @param setAlertRequest  (required)
     * @return ApiResponse&lt;Alert&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The alert after set. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<Alert> setAlertWithHttpInfo(@javax.annotation.Nonnull SetAlertRequest setAlertRequest) throws ApiException {
        okhttp3.Call localVarCall = setAlertValidateBeforeCall(setAlertRequest, null);
        Type localVarReturnType = new TypeToken<Alert>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Create or update a threshold alert (asynchronously)
     * **Create** (no &#x60;id&#x60;): &#x60;kind&#x60;, &#x60;name&#x60;, &#x60;category&#x60;, &#x60;duration_seconds&#x60; and at least one entry in &#x60;lines&#x60; are required. Target alerts also need &#x60;metric_group&#x60; and &#x60;bound&#x60;. &#x60;scale&#x60; defaults to 1, &#x60;offset&#x60; to 0, and &#x60;active&#x60; to true. A name that another alert of your organization already uses is a 409, so a retried create does not make a duplicate.  **Update** (with &#x60;id&#x60;): fields you omit keep their current value. &#x60;kind&#x60; cannot change. Send &#x60;reason_name: \&quot;\&quot;&#x60; to clear a state-duration alert&#39;s reason.  &#x60;lines&#x60; and &#x60;subscriptions.emails&#x60; **add to** what the alert already has. Lines and subscribers cannot be removed through this API. To stop an alert, call &#x60;disable_alert&#x60; (or send &#x60;active: false&#x60;). Re-sending a line or email that is already attached is a no-op. &#x60;auto_snooze_seconds&#x60; and &#x60;once_per_violation&#x60; apply to every email in this request&#39;s &#x60;subscriptions.emails&#x60;. A new subscriber without them gets 1800 seconds and true.  References: - &#x60;lines&#x60;: each by &#x60;id&#x60;, by &#x60;name&#x60; plus &#x60;factory&#x60;, or by &#x60;secondary_name&#x60;. - &#x60;metric_group&#x60;: by &#x60;id&#x60; or &#x60;name&#x60;. - &#x60;category&#x60;: by &#x60;id&#x60; or &#x60;name&#x60;. It can be one of your organization&#39;s   categories or a built-in one. - &#x60;reason_name&#x60; (state-duration only): must be a state reason under   &#x60;category&#x60; on at least one line in this request&#39;s &#x60;lines&#x60;. It is   checked whenever &#x60;reason_name&#x60; or &#x60;category&#x60; is sent, so include a   line that defines the reason in those updates.  Everything referenced must belong to your organization. You also need write permission on every line in &#x60;lines&#x60; and, for a target alert being updated, on the lines it already has. A state-duration alert&#39;s existing lines cannot be read yet, so an update to one checks only the lines in the request.  Requires an organization admin token. A token not associated with an organization gets a 403. 
     * @param setAlertRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The alert after set. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call setAlertAsync(@javax.annotation.Nonnull SetAlertRequest setAlertRequest, final ApiCallback<Alert> _callback) throws ApiException {

        okhttp3.Call localVarCall = setAlertValidateBeforeCall(setAlertRequest, _callback);
        Type localVarReturnType = new TypeToken<Alert>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
}
