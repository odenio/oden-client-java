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


import oden.model.CloneDashboardRequest;
import oden.model.CreateDashboardModuleRequest;
import oden.model.CreateDashboardRequest;
import oden.model.Dashboard;
import oden.model.DashboardExecuteRequest;
import oden.model.DashboardExecuteResult;
import oden.model.DashboardModule;
import oden.model.GenericError;
import oden.model.GetDashboardRequest;
import oden.model.SearchDashboardsRequest;
import oden.model.SearchLines400Response;
import oden.model.SearchLines500Response;
import oden.model.SearchUnmappedTagsRequestDevicesInner;
import oden.model.UpdateDashboardModuleRequest;
import oden.model.UpdateDashboardRequest;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DashboardsApi {
    private ApiClient localVarApiClient;
    private int localHostIndex;
    private String localCustomBaseUrl;

    public DashboardsApi() {
        this(Configuration.getDefaultApiClient());
    }

    public DashboardsApi(ApiClient apiClient) {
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
     * Build call for archiveDashboard
     * @param searchUnmappedTagsRequestDevicesInner  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The archived dashboard, without modules. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call archiveDashboardCall(@javax.annotation.Nonnull SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner, final ApiCallback _callback) throws ApiException {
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
        String localVarPath = "/v2/dashboard/archive";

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
    private okhttp3.Call archiveDashboardValidateBeforeCall(@javax.annotation.Nonnull SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'searchUnmappedTagsRequestDevicesInner' is set
        if (searchUnmappedTagsRequestDevicesInner == null) {
            throw new ApiException("Missing the required parameter 'searchUnmappedTagsRequestDevicesInner' when calling archiveDashboard(Async)");
        }

        return archiveDashboardCall(searchUnmappedTagsRequestDevicesInner, _callback);

    }

    /**
     * Archive a dashboard
     * Archives (deletes) a dashboard by &#x60;id&#x60; together with all its modules, and returns the dashboard as it was. Its history is kept. Archiving a dashboard that is already archived is reported as not found.  Requires an organization admin token. You can only archive a private dashboard if you created it. A dashboard of another organization is reported as not found. 
     * @param searchUnmappedTagsRequestDevicesInner  (required)
     * @return Dashboard
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The archived dashboard, without modules. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public Dashboard archiveDashboard(@javax.annotation.Nonnull SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner) throws ApiException {
        ApiResponse<Dashboard> localVarResp = archiveDashboardWithHttpInfo(searchUnmappedTagsRequestDevicesInner);
        return localVarResp.getData();
    }

    /**
     * Archive a dashboard
     * Archives (deletes) a dashboard by &#x60;id&#x60; together with all its modules, and returns the dashboard as it was. Its history is kept. Archiving a dashboard that is already archived is reported as not found.  Requires an organization admin token. You can only archive a private dashboard if you created it. A dashboard of another organization is reported as not found. 
     * @param searchUnmappedTagsRequestDevicesInner  (required)
     * @return ApiResponse&lt;Dashboard&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The archived dashboard, without modules. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<Dashboard> archiveDashboardWithHttpInfo(@javax.annotation.Nonnull SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner) throws ApiException {
        okhttp3.Call localVarCall = archiveDashboardValidateBeforeCall(searchUnmappedTagsRequestDevicesInner, null);
        Type localVarReturnType = new TypeToken<Dashboard>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Archive a dashboard (asynchronously)
     * Archives (deletes) a dashboard by &#x60;id&#x60; together with all its modules, and returns the dashboard as it was. Its history is kept. Archiving a dashboard that is already archived is reported as not found.  Requires an organization admin token. You can only archive a private dashboard if you created it. A dashboard of another organization is reported as not found. 
     * @param searchUnmappedTagsRequestDevicesInner  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The archived dashboard, without modules. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call archiveDashboardAsync(@javax.annotation.Nonnull SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner, final ApiCallback<Dashboard> _callback) throws ApiException {

        okhttp3.Call localVarCall = archiveDashboardValidateBeforeCall(searchUnmappedTagsRequestDevicesInner, _callback);
        Type localVarReturnType = new TypeToken<Dashboard>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for cloneDashboard
     * @param cloneDashboardRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The new dashboard. Use &#x60;get_dashboard&#x60; to read its modules. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call cloneDashboardCall(@javax.annotation.Nonnull CloneDashboardRequest cloneDashboardRequest, final ApiCallback _callback) throws ApiException {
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

        Object localVarPostBody = cloneDashboardRequest;

        // create path and map variables
        String localVarPath = "/v2/dashboard/clone";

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
    private okhttp3.Call cloneDashboardValidateBeforeCall(@javax.annotation.Nonnull CloneDashboardRequest cloneDashboardRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'cloneDashboardRequest' is set
        if (cloneDashboardRequest == null) {
            throw new ApiException("Missing the required parameter 'cloneDashboardRequest' when calling cloneDashboard(Async)");
        }

        return cloneDashboardCall(cloneDashboardRequest, _callback);

    }

    /**
     * Clone a dashboard into your organization
     * Creates a new dashboard in your organization that copies every module (OQL and legacy) of &#x60;source_dashboard_id&#x60;. The source must be a dashboard you can read with &#x60;get_dashboard&#x60;. The copy always belongs to your organization and you are its creator. Each call creates a new dashboard; it is not idempotent.  Required: &#x60;source_dashboard_id&#x60;, &#x60;name&#x60;. Optional: - &#x60;num_columns&#x60; (1-3), &#x60;description&#x60;, &#x60;variables&#x60;: copied from the   source when omitted. - &#x60;private&#x60; (default false). - &#x60;usergroup_ids&#x60;: teams that can see the copy; each must be a user   group of your organization. - &#x60;module_name_replacements&#x60;: renames copied modules, keyed by the   exact source module name. Module OQL is copied unchanged.  Requires an organization admin token. 
     * @param cloneDashboardRequest  (required)
     * @return Dashboard
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The new dashboard. Use &#x60;get_dashboard&#x60; to read its modules. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public Dashboard cloneDashboard(@javax.annotation.Nonnull CloneDashboardRequest cloneDashboardRequest) throws ApiException {
        ApiResponse<Dashboard> localVarResp = cloneDashboardWithHttpInfo(cloneDashboardRequest);
        return localVarResp.getData();
    }

    /**
     * Clone a dashboard into your organization
     * Creates a new dashboard in your organization that copies every module (OQL and legacy) of &#x60;source_dashboard_id&#x60;. The source must be a dashboard you can read with &#x60;get_dashboard&#x60;. The copy always belongs to your organization and you are its creator. Each call creates a new dashboard; it is not idempotent.  Required: &#x60;source_dashboard_id&#x60;, &#x60;name&#x60;. Optional: - &#x60;num_columns&#x60; (1-3), &#x60;description&#x60;, &#x60;variables&#x60;: copied from the   source when omitted. - &#x60;private&#x60; (default false). - &#x60;usergroup_ids&#x60;: teams that can see the copy; each must be a user   group of your organization. - &#x60;module_name_replacements&#x60;: renames copied modules, keyed by the   exact source module name. Module OQL is copied unchanged.  Requires an organization admin token. 
     * @param cloneDashboardRequest  (required)
     * @return ApiResponse&lt;Dashboard&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The new dashboard. Use &#x60;get_dashboard&#x60; to read its modules. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<Dashboard> cloneDashboardWithHttpInfo(@javax.annotation.Nonnull CloneDashboardRequest cloneDashboardRequest) throws ApiException {
        okhttp3.Call localVarCall = cloneDashboardValidateBeforeCall(cloneDashboardRequest, null);
        Type localVarReturnType = new TypeToken<Dashboard>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Clone a dashboard into your organization (asynchronously)
     * Creates a new dashboard in your organization that copies every module (OQL and legacy) of &#x60;source_dashboard_id&#x60;. The source must be a dashboard you can read with &#x60;get_dashboard&#x60;. The copy always belongs to your organization and you are its creator. Each call creates a new dashboard; it is not idempotent.  Required: &#x60;source_dashboard_id&#x60;, &#x60;name&#x60;. Optional: - &#x60;num_columns&#x60; (1-3), &#x60;description&#x60;, &#x60;variables&#x60;: copied from the   source when omitted. - &#x60;private&#x60; (default false). - &#x60;usergroup_ids&#x60;: teams that can see the copy; each must be a user   group of your organization. - &#x60;module_name_replacements&#x60;: renames copied modules, keyed by the   exact source module name. Module OQL is copied unchanged.  Requires an organization admin token. 
     * @param cloneDashboardRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The new dashboard. Use &#x60;get_dashboard&#x60; to read its modules. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call cloneDashboardAsync(@javax.annotation.Nonnull CloneDashboardRequest cloneDashboardRequest, final ApiCallback<Dashboard> _callback) throws ApiException {

        okhttp3.Call localVarCall = cloneDashboardValidateBeforeCall(cloneDashboardRequest, _callback);
        Type localVarReturnType = new TypeToken<Dashboard>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for createDashboard
     * @param createDashboardRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The created dashboard. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call createDashboardCall(@javax.annotation.Nonnull CreateDashboardRequest createDashboardRequest, final ApiCallback _callback) throws ApiException {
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

        Object localVarPostBody = createDashboardRequest;

        // create path and map variables
        String localVarPath = "/v2/dashboard/create";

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
    private okhttp3.Call createDashboardValidateBeforeCall(@javax.annotation.Nonnull CreateDashboardRequest createDashboardRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'createDashboardRequest' is set
        if (createDashboardRequest == null) {
            throw new ApiException("Missing the required parameter 'createDashboardRequest' when calling createDashboard(Async)");
        }

        return createDashboardCall(createDashboardRequest, _callback);

    }

    /**
     * Create an empty dashboard
     * Creates a new dashboard with no modules in your organization, with you as its creator. Add modules with &#x60;create_dashboard_module&#x60;; to copy an existing dashboard use &#x60;clone_dashboard&#x60;. Each call creates a new dashboard; it is not idempotent.  Required: &#x60;name&#x60;. Optional: &#x60;description&#x60;, &#x60;private&#x60; (default false), &#x60;num_columns&#x60; (1-3, default 2), &#x60;variables&#x60;, and &#x60;usergroup_ids&#x60; (teams that can see it; each must be a user group of your organization).  Requires an organization admin token. 
     * @param createDashboardRequest  (required)
     * @return Dashboard
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The created dashboard. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public Dashboard createDashboard(@javax.annotation.Nonnull CreateDashboardRequest createDashboardRequest) throws ApiException {
        ApiResponse<Dashboard> localVarResp = createDashboardWithHttpInfo(createDashboardRequest);
        return localVarResp.getData();
    }

    /**
     * Create an empty dashboard
     * Creates a new dashboard with no modules in your organization, with you as its creator. Add modules with &#x60;create_dashboard_module&#x60;; to copy an existing dashboard use &#x60;clone_dashboard&#x60;. Each call creates a new dashboard; it is not idempotent.  Required: &#x60;name&#x60;. Optional: &#x60;description&#x60;, &#x60;private&#x60; (default false), &#x60;num_columns&#x60; (1-3, default 2), &#x60;variables&#x60;, and &#x60;usergroup_ids&#x60; (teams that can see it; each must be a user group of your organization).  Requires an organization admin token. 
     * @param createDashboardRequest  (required)
     * @return ApiResponse&lt;Dashboard&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The created dashboard. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<Dashboard> createDashboardWithHttpInfo(@javax.annotation.Nonnull CreateDashboardRequest createDashboardRequest) throws ApiException {
        okhttp3.Call localVarCall = createDashboardValidateBeforeCall(createDashboardRequest, null);
        Type localVarReturnType = new TypeToken<Dashboard>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Create an empty dashboard (asynchronously)
     * Creates a new dashboard with no modules in your organization, with you as its creator. Add modules with &#x60;create_dashboard_module&#x60;; to copy an existing dashboard use &#x60;clone_dashboard&#x60;. Each call creates a new dashboard; it is not idempotent.  Required: &#x60;name&#x60;. Optional: &#x60;description&#x60;, &#x60;private&#x60; (default false), &#x60;num_columns&#x60; (1-3, default 2), &#x60;variables&#x60;, and &#x60;usergroup_ids&#x60; (teams that can see it; each must be a user group of your organization).  Requires an organization admin token. 
     * @param createDashboardRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The created dashboard. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call createDashboardAsync(@javax.annotation.Nonnull CreateDashboardRequest createDashboardRequest, final ApiCallback<Dashboard> _callback) throws ApiException {

        okhttp3.Call localVarCall = createDashboardValidateBeforeCall(createDashboardRequest, _callback);
        Type localVarReturnType = new TypeToken<Dashboard>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for createDashboardModule
     * @param createDashboardModuleRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The created module. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call createDashboardModuleCall(@javax.annotation.Nonnull CreateDashboardModuleRequest createDashboardModuleRequest, final ApiCallback _callback) throws ApiException {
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

        Object localVarPostBody = createDashboardModuleRequest;

        // create path and map variables
        String localVarPath = "/v2/dashboard_module/create";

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
    private okhttp3.Call createDashboardModuleValidateBeforeCall(@javax.annotation.Nonnull CreateDashboardModuleRequest createDashboardModuleRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'createDashboardModuleRequest' is set
        if (createDashboardModuleRequest == null) {
            throw new ApiException("Missing the required parameter 'createDashboardModuleRequest' when calling createDashboardModule(Async)");
        }

        return createDashboardModuleCall(createDashboardModuleRequest, _callback);

    }

    /**
     * Add an OQL module to a dashboard
     * Adds a new OQL (v2) module to an existing dashboard. Each call creates a new module; it is not idempotent. Validate the OQL with &#x60;run_oql_query&#x60; first.  Required: &#x60;dashboard_id&#x60;, &#x60;name&#x60;, &#x60;statement&#x60;, &#x60;visualization&#x60;. Layout: &#x60;row&#x60; (default 0), &#x60;col&#x60; (0-based, default 0) and &#x60;num_columns&#x60; (default 1) must fit the dashboard&#39;s column count: &#x60;col &lt; dashboard.num_columns&#x60; and &#x60;col + num_columns &lt;&#x3D; dashboard.num_columns&#x60;. &#x60;options&#x60; is the visualization&#39;s options, as a JSON object or a JSON-encoded string.  Requires an organization admin token. You can only change a private dashboard if you created it. &#x60;question&#x60; and &#x60;interpretation&#x60; can only be set by Oden admins. 
     * @param createDashboardModuleRequest  (required)
     * @return DashboardModule
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The created module. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public DashboardModule createDashboardModule(@javax.annotation.Nonnull CreateDashboardModuleRequest createDashboardModuleRequest) throws ApiException {
        ApiResponse<DashboardModule> localVarResp = createDashboardModuleWithHttpInfo(createDashboardModuleRequest);
        return localVarResp.getData();
    }

    /**
     * Add an OQL module to a dashboard
     * Adds a new OQL (v2) module to an existing dashboard. Each call creates a new module; it is not idempotent. Validate the OQL with &#x60;run_oql_query&#x60; first.  Required: &#x60;dashboard_id&#x60;, &#x60;name&#x60;, &#x60;statement&#x60;, &#x60;visualization&#x60;. Layout: &#x60;row&#x60; (default 0), &#x60;col&#x60; (0-based, default 0) and &#x60;num_columns&#x60; (default 1) must fit the dashboard&#39;s column count: &#x60;col &lt; dashboard.num_columns&#x60; and &#x60;col + num_columns &lt;&#x3D; dashboard.num_columns&#x60;. &#x60;options&#x60; is the visualization&#39;s options, as a JSON object or a JSON-encoded string.  Requires an organization admin token. You can only change a private dashboard if you created it. &#x60;question&#x60; and &#x60;interpretation&#x60; can only be set by Oden admins. 
     * @param createDashboardModuleRequest  (required)
     * @return ApiResponse&lt;DashboardModule&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The created module. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<DashboardModule> createDashboardModuleWithHttpInfo(@javax.annotation.Nonnull CreateDashboardModuleRequest createDashboardModuleRequest) throws ApiException {
        okhttp3.Call localVarCall = createDashboardModuleValidateBeforeCall(createDashboardModuleRequest, null);
        Type localVarReturnType = new TypeToken<DashboardModule>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Add an OQL module to a dashboard (asynchronously)
     * Adds a new OQL (v2) module to an existing dashboard. Each call creates a new module; it is not idempotent. Validate the OQL with &#x60;run_oql_query&#x60; first.  Required: &#x60;dashboard_id&#x60;, &#x60;name&#x60;, &#x60;statement&#x60;, &#x60;visualization&#x60;. Layout: &#x60;row&#x60; (default 0), &#x60;col&#x60; (0-based, default 0) and &#x60;num_columns&#x60; (default 1) must fit the dashboard&#39;s column count: &#x60;col &lt; dashboard.num_columns&#x60; and &#x60;col + num_columns &lt;&#x3D; dashboard.num_columns&#x60;. &#x60;options&#x60; is the visualization&#39;s options, as a JSON object or a JSON-encoded string.  Requires an organization admin token. You can only change a private dashboard if you created it. &#x60;question&#x60; and &#x60;interpretation&#x60; can only be set by Oden admins. 
     * @param createDashboardModuleRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The created module. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call createDashboardModuleAsync(@javax.annotation.Nonnull CreateDashboardModuleRequest createDashboardModuleRequest, final ApiCallback<DashboardModule> _callback) throws ApiException {

        okhttp3.Call localVarCall = createDashboardModuleValidateBeforeCall(createDashboardModuleRequest, _callback);
        Type localVarReturnType = new TypeToken<DashboardModule>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for deleteDashboardModule
     * @param searchUnmappedTagsRequestDevicesInner  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The deleted module. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call deleteDashboardModuleCall(@javax.annotation.Nonnull SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner, final ApiCallback _callback) throws ApiException {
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
        String localVarPath = "/v2/dashboard_module/delete";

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
    private okhttp3.Call deleteDashboardModuleValidateBeforeCall(@javax.annotation.Nonnull SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'searchUnmappedTagsRequestDevicesInner' is set
        if (searchUnmappedTagsRequestDevicesInner == null) {
            throw new ApiException("Missing the required parameter 'searchUnmappedTagsRequestDevicesInner' when calling deleteDashboardModule(Async)");
        }

        return deleteDashboardModuleCall(searchUnmappedTagsRequestDevicesInner, _callback);

    }

    /**
     * Delete an OQL dashboard module
     * Removes an OQL (v2) module from its dashboard by &#x60;id&#x60; and returns the module as it was. The module&#39;s history is kept. Deleting a module that is already deleted, or a legacy (v1) module, is reported as not found.  Requires an organization admin token. You can only change a private dashboard if you created it. 
     * @param searchUnmappedTagsRequestDevicesInner  (required)
     * @return DashboardModule
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The deleted module. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public DashboardModule deleteDashboardModule(@javax.annotation.Nonnull SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner) throws ApiException {
        ApiResponse<DashboardModule> localVarResp = deleteDashboardModuleWithHttpInfo(searchUnmappedTagsRequestDevicesInner);
        return localVarResp.getData();
    }

    /**
     * Delete an OQL dashboard module
     * Removes an OQL (v2) module from its dashboard by &#x60;id&#x60; and returns the module as it was. The module&#39;s history is kept. Deleting a module that is already deleted, or a legacy (v1) module, is reported as not found.  Requires an organization admin token. You can only change a private dashboard if you created it. 
     * @param searchUnmappedTagsRequestDevicesInner  (required)
     * @return ApiResponse&lt;DashboardModule&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The deleted module. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<DashboardModule> deleteDashboardModuleWithHttpInfo(@javax.annotation.Nonnull SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner) throws ApiException {
        okhttp3.Call localVarCall = deleteDashboardModuleValidateBeforeCall(searchUnmappedTagsRequestDevicesInner, null);
        Type localVarReturnType = new TypeToken<DashboardModule>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Delete an OQL dashboard module (asynchronously)
     * Removes an OQL (v2) module from its dashboard by &#x60;id&#x60; and returns the module as it was. The module&#39;s history is kept. Deleting a module that is already deleted, or a legacy (v1) module, is reported as not found.  Requires an organization admin token. You can only change a private dashboard if you created it. 
     * @param searchUnmappedTagsRequestDevicesInner  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The deleted module. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call deleteDashboardModuleAsync(@javax.annotation.Nonnull SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner, final ApiCallback<DashboardModule> _callback) throws ApiException {

        okhttp3.Call localVarCall = deleteDashboardModuleValidateBeforeCall(searchUnmappedTagsRequestDevicesInner, _callback);
        Type localVarReturnType = new TypeToken<DashboardModule>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for executeDashboard
     * @param dashboardExecuteRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Dashboard loaded and each module executed. Individual modules may still report &#x60;error&#x60; in their result; this is not a 200/non-200 distinction.  </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call executeDashboardCall(@javax.annotation.Nonnull DashboardExecuteRequest dashboardExecuteRequest, final ApiCallback _callback) throws ApiException {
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

        Object localVarPostBody = dashboardExecuteRequest;

        // create path and map variables
        String localVarPath = "/v2/dashboard/execute";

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
    private okhttp3.Call executeDashboardValidateBeforeCall(@javax.annotation.Nonnull DashboardExecuteRequest dashboardExecuteRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'dashboardExecuteRequest' is set
        if (dashboardExecuteRequest == null) {
            throw new ApiException("Missing the required parameter 'dashboardExecuteRequest' when calling executeDashboard(Async)");
        }

        return executeDashboardCall(dashboardExecuteRequest, _callback);

    }

    /**
     * Execute a dashboard
     * Execute every module in a dashboard with shared time-range and filter overrides, returning the columns and rows produced by each module.  Modules execute in parallel and are reported in the dashboard&#39;s stored module order. Per-module failures (parse, dispatch) land in the &#x60;error&#x60; field of that module&#39;s result; siblings continue to run.  Known v1 limitations: - Template variables (&#x60;{var_name}&#x60; in stored OQL) are not substituted   server-side. Modules containing unsubstituted placeholders will   fail at parse time. 
     * @param dashboardExecuteRequest  (required)
     * @return List&lt;DashboardExecuteResult&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Dashboard loaded and each module executed. Individual modules may still report &#x60;error&#x60; in their result; this is not a 200/non-200 distinction.  </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public List<DashboardExecuteResult> executeDashboard(@javax.annotation.Nonnull DashboardExecuteRequest dashboardExecuteRequest) throws ApiException {
        ApiResponse<List<DashboardExecuteResult>> localVarResp = executeDashboardWithHttpInfo(dashboardExecuteRequest);
        return localVarResp.getData();
    }

    /**
     * Execute a dashboard
     * Execute every module in a dashboard with shared time-range and filter overrides, returning the columns and rows produced by each module.  Modules execute in parallel and are reported in the dashboard&#39;s stored module order. Per-module failures (parse, dispatch) land in the &#x60;error&#x60; field of that module&#39;s result; siblings continue to run.  Known v1 limitations: - Template variables (&#x60;{var_name}&#x60; in stored OQL) are not substituted   server-side. Modules containing unsubstituted placeholders will   fail at parse time. 
     * @param dashboardExecuteRequest  (required)
     * @return ApiResponse&lt;List&lt;DashboardExecuteResult&gt;&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Dashboard loaded and each module executed. Individual modules may still report &#x60;error&#x60; in their result; this is not a 200/non-200 distinction.  </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<List<DashboardExecuteResult>> executeDashboardWithHttpInfo(@javax.annotation.Nonnull DashboardExecuteRequest dashboardExecuteRequest) throws ApiException {
        okhttp3.Call localVarCall = executeDashboardValidateBeforeCall(dashboardExecuteRequest, null);
        Type localVarReturnType = new TypeToken<List<DashboardExecuteResult>>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Execute a dashboard (asynchronously)
     * Execute every module in a dashboard with shared time-range and filter overrides, returning the columns and rows produced by each module.  Modules execute in parallel and are reported in the dashboard&#39;s stored module order. Per-module failures (parse, dispatch) land in the &#x60;error&#x60; field of that module&#39;s result; siblings continue to run.  Known v1 limitations: - Template variables (&#x60;{var_name}&#x60; in stored OQL) are not substituted   server-side. Modules containing unsubstituted placeholders will   fail at parse time. 
     * @param dashboardExecuteRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Dashboard loaded and each module executed. Individual modules may still report &#x60;error&#x60; in their result; this is not a 200/non-200 distinction.  </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call executeDashboardAsync(@javax.annotation.Nonnull DashboardExecuteRequest dashboardExecuteRequest, final ApiCallback<List<DashboardExecuteResult>> _callback) throws ApiException {

        okhttp3.Call localVarCall = executeDashboardValidateBeforeCall(dashboardExecuteRequest, _callback);
        Type localVarReturnType = new TypeToken<List<DashboardExecuteResult>>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for getDashboard
     * @param getDashboardRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The dashboard with its modules. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call getDashboardCall(@javax.annotation.Nonnull GetDashboardRequest getDashboardRequest, final ApiCallback _callback) throws ApiException {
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

        Object localVarPostBody = getDashboardRequest;

        // create path and map variables
        String localVarPath = "/v2/dashboard/get";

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
    private okhttp3.Call getDashboardValidateBeforeCall(@javax.annotation.Nonnull GetDashboardRequest getDashboardRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'getDashboardRequest' is set
        if (getDashboardRequest == null) {
            throw new ApiException("Missing the required parameter 'getDashboardRequest' when calling getDashboard(Async)");
        }

        return getDashboardCall(getDashboardRequest, _callback);

    }

    /**
     * Get a dashboard and its modules
     * Returns one dashboard&#39;s metadata (name, description, column count, privacy, variables, creator) and its OQL (v2) modules with their full statement, visualization, options and grid layout. Modules are ordered top-to-bottom, left-to-right. Legacy (v1, non-OQL) modules are not included.  &#x60;dashboard.id&#x60; is required. Find it with &#x60;search_dashboards&#x60;, or in the dashboard&#39;s URL in the Oden app.  Requires an organization admin token. A dashboard of another organization is reported as not found. &#x60;question&#x60; and &#x60;interpretation&#x60; on modules are only returned to Oden admins. 
     * @param getDashboardRequest  (required)
     * @return Dashboard
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The dashboard with its modules. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public Dashboard getDashboard(@javax.annotation.Nonnull GetDashboardRequest getDashboardRequest) throws ApiException {
        ApiResponse<Dashboard> localVarResp = getDashboardWithHttpInfo(getDashboardRequest);
        return localVarResp.getData();
    }

    /**
     * Get a dashboard and its modules
     * Returns one dashboard&#39;s metadata (name, description, column count, privacy, variables, creator) and its OQL (v2) modules with their full statement, visualization, options and grid layout. Modules are ordered top-to-bottom, left-to-right. Legacy (v1, non-OQL) modules are not included.  &#x60;dashboard.id&#x60; is required. Find it with &#x60;search_dashboards&#x60;, or in the dashboard&#39;s URL in the Oden app.  Requires an organization admin token. A dashboard of another organization is reported as not found. &#x60;question&#x60; and &#x60;interpretation&#x60; on modules are only returned to Oden admins. 
     * @param getDashboardRequest  (required)
     * @return ApiResponse&lt;Dashboard&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The dashboard with its modules. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<Dashboard> getDashboardWithHttpInfo(@javax.annotation.Nonnull GetDashboardRequest getDashboardRequest) throws ApiException {
        okhttp3.Call localVarCall = getDashboardValidateBeforeCall(getDashboardRequest, null);
        Type localVarReturnType = new TypeToken<Dashboard>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Get a dashboard and its modules (asynchronously)
     * Returns one dashboard&#39;s metadata (name, description, column count, privacy, variables, creator) and its OQL (v2) modules with their full statement, visualization, options and grid layout. Modules are ordered top-to-bottom, left-to-right. Legacy (v1, non-OQL) modules are not included.  &#x60;dashboard.id&#x60; is required. Find it with &#x60;search_dashboards&#x60;, or in the dashboard&#39;s URL in the Oden app.  Requires an organization admin token. A dashboard of another organization is reported as not found. &#x60;question&#x60; and &#x60;interpretation&#x60; on modules are only returned to Oden admins. 
     * @param getDashboardRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The dashboard with its modules. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call getDashboardAsync(@javax.annotation.Nonnull GetDashboardRequest getDashboardRequest, final ApiCallback<Dashboard> _callback) throws ApiException {

        okhttp3.Call localVarCall = getDashboardValidateBeforeCall(getDashboardRequest, _callback);
        Type localVarReturnType = new TypeToken<Dashboard>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for searchDashboards
     * @param searchDashboardsRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The matching dashboards, without modules. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call searchDashboardsCall(@javax.annotation.Nonnull SearchDashboardsRequest searchDashboardsRequest, final ApiCallback _callback) throws ApiException {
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

        Object localVarPostBody = searchDashboardsRequest;

        // create path and map variables
        String localVarPath = "/v2/dashboard/search";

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
    private okhttp3.Call searchDashboardsValidateBeforeCall(@javax.annotation.Nonnull SearchDashboardsRequest searchDashboardsRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'searchDashboardsRequest' is set
        if (searchDashboardsRequest == null) {
            throw new ApiException("Missing the required parameter 'searchDashboardsRequest' when calling searchDashboards(Async)");
        }

        return searchDashboardsCall(searchDashboardsRequest, _callback);

    }

    /**
     * List the dashboards you can see
     * Lists the active dashboards of your organization that you can see, without their modules (use &#x60;get_dashboard&#x60; for those). Filter with &#x60;name_contains&#x60; (case-insensitive); omit it to list all. Results are ordered by creation time.  Visibility follows the Oden app&#39;s dashboard list: - Private dashboards are only listed for their creator. - Organization admins and Oden admins see every other dashboard. - Other users see a non-private dashboard only when it has no teams   (&#x60;usergroups&#x60;) or they belong to one of its teams.  Any user of the organization can search; reading a dashboard&#39;s modules with &#x60;get_dashboard&#x60; still requires an organization admin. 
     * @param searchDashboardsRequest  (required)
     * @return List&lt;Dashboard&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The matching dashboards, without modules. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public List<Dashboard> searchDashboards(@javax.annotation.Nonnull SearchDashboardsRequest searchDashboardsRequest) throws ApiException {
        ApiResponse<List<Dashboard>> localVarResp = searchDashboardsWithHttpInfo(searchDashboardsRequest);
        return localVarResp.getData();
    }

    /**
     * List the dashboards you can see
     * Lists the active dashboards of your organization that you can see, without their modules (use &#x60;get_dashboard&#x60; for those). Filter with &#x60;name_contains&#x60; (case-insensitive); omit it to list all. Results are ordered by creation time.  Visibility follows the Oden app&#39;s dashboard list: - Private dashboards are only listed for their creator. - Organization admins and Oden admins see every other dashboard. - Other users see a non-private dashboard only when it has no teams   (&#x60;usergroups&#x60;) or they belong to one of its teams.  Any user of the organization can search; reading a dashboard&#39;s modules with &#x60;get_dashboard&#x60; still requires an organization admin. 
     * @param searchDashboardsRequest  (required)
     * @return ApiResponse&lt;List&lt;Dashboard&gt;&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The matching dashboards, without modules. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<List<Dashboard>> searchDashboardsWithHttpInfo(@javax.annotation.Nonnull SearchDashboardsRequest searchDashboardsRequest) throws ApiException {
        okhttp3.Call localVarCall = searchDashboardsValidateBeforeCall(searchDashboardsRequest, null);
        Type localVarReturnType = new TypeToken<List<Dashboard>>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * List the dashboards you can see (asynchronously)
     * Lists the active dashboards of your organization that you can see, without their modules (use &#x60;get_dashboard&#x60; for those). Filter with &#x60;name_contains&#x60; (case-insensitive); omit it to list all. Results are ordered by creation time.  Visibility follows the Oden app&#39;s dashboard list: - Private dashboards are only listed for their creator. - Organization admins and Oden admins see every other dashboard. - Other users see a non-private dashboard only when it has no teams   (&#x60;usergroups&#x60;) or they belong to one of its teams.  Any user of the organization can search; reading a dashboard&#39;s modules with &#x60;get_dashboard&#x60; still requires an organization admin. 
     * @param searchDashboardsRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The matching dashboards, without modules. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call searchDashboardsAsync(@javax.annotation.Nonnull SearchDashboardsRequest searchDashboardsRequest, final ApiCallback<List<Dashboard>> _callback) throws ApiException {

        okhttp3.Call localVarCall = searchDashboardsValidateBeforeCall(searchDashboardsRequest, _callback);
        Type localVarReturnType = new TypeToken<List<Dashboard>>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for updateDashboard
     * @param updateDashboardRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The dashboard after the update, without modules. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call updateDashboardCall(@javax.annotation.Nonnull UpdateDashboardRequest updateDashboardRequest, final ApiCallback _callback) throws ApiException {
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

        Object localVarPostBody = updateDashboardRequest;

        // create path and map variables
        String localVarPath = "/v2/dashboard/update";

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
    private okhttp3.Call updateDashboardValidateBeforeCall(@javax.annotation.Nonnull UpdateDashboardRequest updateDashboardRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'updateDashboardRequest' is set
        if (updateDashboardRequest == null) {
            throw new ApiException("Missing the required parameter 'updateDashboardRequest' when calling updateDashboard(Async)");
        }

        return updateDashboardCall(updateDashboardRequest, _callback);

    }

    /**
     * Update a dashboard&#39;s settings
     * Updates a dashboard&#39;s &#x60;name&#x60;, &#x60;description&#x60;, &#x60;private&#x60;, &#x60;num_columns&#x60;, &#x60;variables&#x60; and teams (&#x60;usergroup_ids&#x60;) by &#x60;id&#x60;. Fields you omit keep their current value; &#x60;description: \&quot;\&quot;&#x60; clears the description, &#x60;usergroup_ids: []&#x60; detaches every team. Modules are not changed; use the &#x60;*_dashboard_module&#x60; endpoints for those.  &#x60;num_columns&#x60; (1-3) cannot be smaller than the columns the dashboard&#39;s modules already use (400). &#x60;usergroup_ids&#x60; must be user groups of the dashboard&#39;s organization.  Requires an organization admin token. You can only change a private dashboard if you created it. A dashboard of another organization is reported as not found. 
     * @param updateDashboardRequest  (required)
     * @return Dashboard
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The dashboard after the update, without modules. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public Dashboard updateDashboard(@javax.annotation.Nonnull UpdateDashboardRequest updateDashboardRequest) throws ApiException {
        ApiResponse<Dashboard> localVarResp = updateDashboardWithHttpInfo(updateDashboardRequest);
        return localVarResp.getData();
    }

    /**
     * Update a dashboard&#39;s settings
     * Updates a dashboard&#39;s &#x60;name&#x60;, &#x60;description&#x60;, &#x60;private&#x60;, &#x60;num_columns&#x60;, &#x60;variables&#x60; and teams (&#x60;usergroup_ids&#x60;) by &#x60;id&#x60;. Fields you omit keep their current value; &#x60;description: \&quot;\&quot;&#x60; clears the description, &#x60;usergroup_ids: []&#x60; detaches every team. Modules are not changed; use the &#x60;*_dashboard_module&#x60; endpoints for those.  &#x60;num_columns&#x60; (1-3) cannot be smaller than the columns the dashboard&#39;s modules already use (400). &#x60;usergroup_ids&#x60; must be user groups of the dashboard&#39;s organization.  Requires an organization admin token. You can only change a private dashboard if you created it. A dashboard of another organization is reported as not found. 
     * @param updateDashboardRequest  (required)
     * @return ApiResponse&lt;Dashboard&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The dashboard after the update, without modules. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<Dashboard> updateDashboardWithHttpInfo(@javax.annotation.Nonnull UpdateDashboardRequest updateDashboardRequest) throws ApiException {
        okhttp3.Call localVarCall = updateDashboardValidateBeforeCall(updateDashboardRequest, null);
        Type localVarReturnType = new TypeToken<Dashboard>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Update a dashboard&#39;s settings (asynchronously)
     * Updates a dashboard&#39;s &#x60;name&#x60;, &#x60;description&#x60;, &#x60;private&#x60;, &#x60;num_columns&#x60;, &#x60;variables&#x60; and teams (&#x60;usergroup_ids&#x60;) by &#x60;id&#x60;. Fields you omit keep their current value; &#x60;description: \&quot;\&quot;&#x60; clears the description, &#x60;usergroup_ids: []&#x60; detaches every team. Modules are not changed; use the &#x60;*_dashboard_module&#x60; endpoints for those.  &#x60;num_columns&#x60; (1-3) cannot be smaller than the columns the dashboard&#39;s modules already use (400). &#x60;usergroup_ids&#x60; must be user groups of the dashboard&#39;s organization.  Requires an organization admin token. You can only change a private dashboard if you created it. A dashboard of another organization is reported as not found. 
     * @param updateDashboardRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The dashboard after the update, without modules. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call updateDashboardAsync(@javax.annotation.Nonnull UpdateDashboardRequest updateDashboardRequest, final ApiCallback<Dashboard> _callback) throws ApiException {

        okhttp3.Call localVarCall = updateDashboardValidateBeforeCall(updateDashboardRequest, _callback);
        Type localVarReturnType = new TypeToken<Dashboard>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for updateDashboardModule
     * @param updateDashboardModuleRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The module after the update. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call updateDashboardModuleCall(@javax.annotation.Nonnull UpdateDashboardModuleRequest updateDashboardModuleRequest, final ApiCallback _callback) throws ApiException {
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

        Object localVarPostBody = updateDashboardModuleRequest;

        // create path and map variables
        String localVarPath = "/v2/dashboard_module/update";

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
    private okhttp3.Call updateDashboardModuleValidateBeforeCall(@javax.annotation.Nonnull UpdateDashboardModuleRequest updateDashboardModuleRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'updateDashboardModuleRequest' is set
        if (updateDashboardModuleRequest == null) {
            throw new ApiException("Missing the required parameter 'updateDashboardModuleRequest' when calling updateDashboardModule(Async)");
        }

        return updateDashboardModuleCall(updateDashboardModuleRequest, _callback);

    }

    /**
     * Update an OQL dashboard module
     * Updates an OQL (v2) module by &#x60;id&#x60;. Fields you omit keep their current value; send &#x60;description: \&quot;\&quot;&#x60; to clear the description. Legacy (v1) modules cannot be updated here and are reported as not found.  The resulting &#x60;col&#x60; / &#x60;num_columns&#x60; must fit the dashboard&#39;s column count (see &#x60;create_dashboard_module&#x60;).  Requires an organization admin token. You can only change a private dashboard if you created it. &#x60;question&#x60; and &#x60;interpretation&#x60; can only be set by Oden admins. 
     * @param updateDashboardModuleRequest  (required)
     * @return DashboardModule
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The module after the update. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public DashboardModule updateDashboardModule(@javax.annotation.Nonnull UpdateDashboardModuleRequest updateDashboardModuleRequest) throws ApiException {
        ApiResponse<DashboardModule> localVarResp = updateDashboardModuleWithHttpInfo(updateDashboardModuleRequest);
        return localVarResp.getData();
    }

    /**
     * Update an OQL dashboard module
     * Updates an OQL (v2) module by &#x60;id&#x60;. Fields you omit keep their current value; send &#x60;description: \&quot;\&quot;&#x60; to clear the description. Legacy (v1) modules cannot be updated here and are reported as not found.  The resulting &#x60;col&#x60; / &#x60;num_columns&#x60; must fit the dashboard&#39;s column count (see &#x60;create_dashboard_module&#x60;).  Requires an organization admin token. You can only change a private dashboard if you created it. &#x60;question&#x60; and &#x60;interpretation&#x60; can only be set by Oden admins. 
     * @param updateDashboardModuleRequest  (required)
     * @return ApiResponse&lt;DashboardModule&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The module after the update. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<DashboardModule> updateDashboardModuleWithHttpInfo(@javax.annotation.Nonnull UpdateDashboardModuleRequest updateDashboardModuleRequest) throws ApiException {
        okhttp3.Call localVarCall = updateDashboardModuleValidateBeforeCall(updateDashboardModuleRequest, null);
        Type localVarReturnType = new TypeToken<DashboardModule>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Update an OQL dashboard module (asynchronously)
     * Updates an OQL (v2) module by &#x60;id&#x60;. Fields you omit keep their current value; send &#x60;description: \&quot;\&quot;&#x60; to clear the description. Legacy (v1) modules cannot be updated here and are reported as not found.  The resulting &#x60;col&#x60; / &#x60;num_columns&#x60; must fit the dashboard&#39;s column count (see &#x60;create_dashboard_module&#x60;).  Requires an organization admin token. You can only change a private dashboard if you created it. &#x60;question&#x60; and &#x60;interpretation&#x60; can only be set by Oden admins. 
     * @param updateDashboardModuleRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The module after the update. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call updateDashboardModuleAsync(@javax.annotation.Nonnull UpdateDashboardModuleRequest updateDashboardModuleRequest, final ApiCallback<DashboardModule> _callback) throws ApiException {

        okhttp3.Call localVarCall = updateDashboardModuleValidateBeforeCall(updateDashboardModuleRequest, _callback);
        Type localVarReturnType = new TypeToken<DashboardModule>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
}
