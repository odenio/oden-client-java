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


import oden.model.GenericError;
import oden.model.GetProcessAiConfigRequest;
import oden.model.ProcessAIConfig;
import oden.model.SearchLines400Response;
import oden.model.SearchLines409Response;
import oden.model.SearchLines500Response;
import oden.model.SearchProcessAiConfigRevisionsRequest;
import oden.model.SetProcessAiConfigRequest;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProcessAiApi {
    private ApiClient localVarApiClient;
    private int localHostIndex;
    private String localCustomBaseUrl;

    public ProcessAiApi() {
        this(Configuration.getDefaultApiClient());
    }

    public ProcessAiApi(ApiClient apiClient) {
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
     * Build call for getProcessAiConfig
     * @param getProcessAiConfigRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The current Process AI config for the line. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call getProcessAiConfigCall(@javax.annotation.Nonnull GetProcessAiConfigRequest getProcessAiConfigRequest, final ApiCallback _callback) throws ApiException {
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

        Object localVarPostBody = getProcessAiConfigRequest;

        // create path and map variables
        String localVarPath = "/v2/process_ai_config/search";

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
    private okhttp3.Call getProcessAiConfigValidateBeforeCall(@javax.annotation.Nonnull GetProcessAiConfigRequest getProcessAiConfigRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'getProcessAiConfigRequest' is set
        if (getProcessAiConfigRequest == null) {
            throw new ApiException("Missing the required parameter 'getProcessAiConfigRequest' when calling getProcessAiConfig(Async)");
        }

        return getProcessAiConfigCall(getProcessAiConfigRequest, _callback);

    }

    /**
     * Get the Process AI config for a line
     * Returns the current (latest revision) Process AI configuration for one line. Identify the line by &#x60;id&#x60;, or by &#x60;name&#x60; plus &#x60;factory&#x60;.  &#x60;config&#x60; is the full configuration document the Platform UI edits: &#x60;stages[]&#x60; (each with &#x60;stageId&#x60;, &#x60;stageName&#x60;, &#x60;stageStatusOQL&#x60;, &#x60;processMetrics[]&#x60;, &#x60;recommendation&#x60;, &#x60;stablePeriods&#x60;, &#x60;currentConditions&#x60;), &#x60;monitorValues[]&#x60;, &#x60;footerValues[]&#x60;, &#x60;variables[]&#x60;, &#x60;valueCapture&#x60;, &#x60;version&#x60; and &#x60;description&#x60;.  &#x60;revision&#x60; is the number to pass back to &#x60;set_process_ai_config&#x60; for optimistic concurrency. A line that only has a legacy (v1) config is returned converted to the stage-based format, with no &#x60;revision&#x60; or &#x60;frontend_config_id&#x60;; saving it creates the first stage-based revision.  Returns 404 when the line does not exist, belongs to another organization, or has no Process AI config. Requires read permission on the line. 
     * @param getProcessAiConfigRequest  (required)
     * @return ProcessAIConfig
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The current Process AI config for the line. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ProcessAIConfig getProcessAiConfig(@javax.annotation.Nonnull GetProcessAiConfigRequest getProcessAiConfigRequest) throws ApiException {
        ApiResponse<ProcessAIConfig> localVarResp = getProcessAiConfigWithHttpInfo(getProcessAiConfigRequest);
        return localVarResp.getData();
    }

    /**
     * Get the Process AI config for a line
     * Returns the current (latest revision) Process AI configuration for one line. Identify the line by &#x60;id&#x60;, or by &#x60;name&#x60; plus &#x60;factory&#x60;.  &#x60;config&#x60; is the full configuration document the Platform UI edits: &#x60;stages[]&#x60; (each with &#x60;stageId&#x60;, &#x60;stageName&#x60;, &#x60;stageStatusOQL&#x60;, &#x60;processMetrics[]&#x60;, &#x60;recommendation&#x60;, &#x60;stablePeriods&#x60;, &#x60;currentConditions&#x60;), &#x60;monitorValues[]&#x60;, &#x60;footerValues[]&#x60;, &#x60;variables[]&#x60;, &#x60;valueCapture&#x60;, &#x60;version&#x60; and &#x60;description&#x60;.  &#x60;revision&#x60; is the number to pass back to &#x60;set_process_ai_config&#x60; for optimistic concurrency. A line that only has a legacy (v1) config is returned converted to the stage-based format, with no &#x60;revision&#x60; or &#x60;frontend_config_id&#x60;; saving it creates the first stage-based revision.  Returns 404 when the line does not exist, belongs to another organization, or has no Process AI config. Requires read permission on the line. 
     * @param getProcessAiConfigRequest  (required)
     * @return ApiResponse&lt;ProcessAIConfig&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The current Process AI config for the line. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<ProcessAIConfig> getProcessAiConfigWithHttpInfo(@javax.annotation.Nonnull GetProcessAiConfigRequest getProcessAiConfigRequest) throws ApiException {
        okhttp3.Call localVarCall = getProcessAiConfigValidateBeforeCall(getProcessAiConfigRequest, null);
        Type localVarReturnType = new TypeToken<ProcessAIConfig>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Get the Process AI config for a line (asynchronously)
     * Returns the current (latest revision) Process AI configuration for one line. Identify the line by &#x60;id&#x60;, or by &#x60;name&#x60; plus &#x60;factory&#x60;.  &#x60;config&#x60; is the full configuration document the Platform UI edits: &#x60;stages[]&#x60; (each with &#x60;stageId&#x60;, &#x60;stageName&#x60;, &#x60;stageStatusOQL&#x60;, &#x60;processMetrics[]&#x60;, &#x60;recommendation&#x60;, &#x60;stablePeriods&#x60;, &#x60;currentConditions&#x60;), &#x60;monitorValues[]&#x60;, &#x60;footerValues[]&#x60;, &#x60;variables[]&#x60;, &#x60;valueCapture&#x60;, &#x60;version&#x60; and &#x60;description&#x60;.  &#x60;revision&#x60; is the number to pass back to &#x60;set_process_ai_config&#x60; for optimistic concurrency. A line that only has a legacy (v1) config is returned converted to the stage-based format, with no &#x60;revision&#x60; or &#x60;frontend_config_id&#x60;; saving it creates the first stage-based revision.  Returns 404 when the line does not exist, belongs to another organization, or has no Process AI config. Requires read permission on the line. 
     * @param getProcessAiConfigRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The current Process AI config for the line. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call getProcessAiConfigAsync(@javax.annotation.Nonnull GetProcessAiConfigRequest getProcessAiConfigRequest, final ApiCallback<ProcessAIConfig> _callback) throws ApiException {

        okhttp3.Call localVarCall = getProcessAiConfigValidateBeforeCall(getProcessAiConfigRequest, _callback);
        Type localVarReturnType = new TypeToken<ProcessAIConfig>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for searchProcessAiConfigRevisions
     * @param searchProcessAiConfigRevisionsRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Revisions of the line&#39;s Process AI config, newest first. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call searchProcessAiConfigRevisionsCall(@javax.annotation.Nonnull SearchProcessAiConfigRevisionsRequest searchProcessAiConfigRevisionsRequest, final ApiCallback _callback) throws ApiException {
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

        Object localVarPostBody = searchProcessAiConfigRevisionsRequest;

        // create path and map variables
        String localVarPath = "/v2/process_ai_config_revisions/search";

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
    private okhttp3.Call searchProcessAiConfigRevisionsValidateBeforeCall(@javax.annotation.Nonnull SearchProcessAiConfigRevisionsRequest searchProcessAiConfigRevisionsRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'searchProcessAiConfigRevisionsRequest' is set
        if (searchProcessAiConfigRevisionsRequest == null) {
            throw new ApiException("Missing the required parameter 'searchProcessAiConfigRevisionsRequest' when calling searchProcessAiConfigRevisions(Async)");
        }

        return searchProcessAiConfigRevisionsCall(searchProcessAiConfigRevisionsRequest, _callback);

    }

    /**
     * List revisions of a line&#39;s Process AI config
     * Returns the revision history of a line&#39;s stage-based Process AI config, newest first, including the full &#x60;config&#x60; of each revision, when it became active (&#x60;valid_from&#x60;), when it was superseded (&#x60;valid_to&#x60;, absent for the current revision) and who saved it.  &#x60;limit&#x60; caps how many revisions are returned (default 10, maximum 50). To roll back, pass an older revision&#39;s &#x60;config&#x60; to &#x60;set_process_ai_config&#x60; with the current &#x60;revision&#x60;.  Returns 404 when the line does not exist or belongs to another organization, and an empty list when the line has no stage-based config. Requires read permission on the line. 
     * @param searchProcessAiConfigRevisionsRequest  (required)
     * @return List&lt;ProcessAIConfig&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Revisions of the line&#39;s Process AI config, newest first. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public List<ProcessAIConfig> searchProcessAiConfigRevisions(@javax.annotation.Nonnull SearchProcessAiConfigRevisionsRequest searchProcessAiConfigRevisionsRequest) throws ApiException {
        ApiResponse<List<ProcessAIConfig>> localVarResp = searchProcessAiConfigRevisionsWithHttpInfo(searchProcessAiConfigRevisionsRequest);
        return localVarResp.getData();
    }

    /**
     * List revisions of a line&#39;s Process AI config
     * Returns the revision history of a line&#39;s stage-based Process AI config, newest first, including the full &#x60;config&#x60; of each revision, when it became active (&#x60;valid_from&#x60;), when it was superseded (&#x60;valid_to&#x60;, absent for the current revision) and who saved it.  &#x60;limit&#x60; caps how many revisions are returned (default 10, maximum 50). To roll back, pass an older revision&#39;s &#x60;config&#x60; to &#x60;set_process_ai_config&#x60; with the current &#x60;revision&#x60;.  Returns 404 when the line does not exist or belongs to another organization, and an empty list when the line has no stage-based config. Requires read permission on the line. 
     * @param searchProcessAiConfigRevisionsRequest  (required)
     * @return ApiResponse&lt;List&lt;ProcessAIConfig&gt;&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Revisions of the line&#39;s Process AI config, newest first. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<List<ProcessAIConfig>> searchProcessAiConfigRevisionsWithHttpInfo(@javax.annotation.Nonnull SearchProcessAiConfigRevisionsRequest searchProcessAiConfigRevisionsRequest) throws ApiException {
        okhttp3.Call localVarCall = searchProcessAiConfigRevisionsValidateBeforeCall(searchProcessAiConfigRevisionsRequest, null);
        Type localVarReturnType = new TypeToken<List<ProcessAIConfig>>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * List revisions of a line&#39;s Process AI config (asynchronously)
     * Returns the revision history of a line&#39;s stage-based Process AI config, newest first, including the full &#x60;config&#x60; of each revision, when it became active (&#x60;valid_from&#x60;), when it was superseded (&#x60;valid_to&#x60;, absent for the current revision) and who saved it.  &#x60;limit&#x60; caps how many revisions are returned (default 10, maximum 50). To roll back, pass an older revision&#39;s &#x60;config&#x60; to &#x60;set_process_ai_config&#x60; with the current &#x60;revision&#x60;.  Returns 404 when the line does not exist or belongs to another organization, and an empty list when the line has no stage-based config. Requires read permission on the line. 
     * @param searchProcessAiConfigRevisionsRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Revisions of the line&#39;s Process AI config, newest first. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call searchProcessAiConfigRevisionsAsync(@javax.annotation.Nonnull SearchProcessAiConfigRevisionsRequest searchProcessAiConfigRevisionsRequest, final ApiCallback<List<ProcessAIConfig>> _callback) throws ApiException {

        okhttp3.Call localVarCall = searchProcessAiConfigRevisionsValidateBeforeCall(searchProcessAiConfigRevisionsRequest, _callback);
        Type localVarReturnType = new TypeToken<List<ProcessAIConfig>>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for setProcessAiConfig
     * @param setProcessAiConfigRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The saved Process AI config. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call setProcessAiConfigCall(@javax.annotation.Nonnull SetProcessAiConfigRequest setProcessAiConfigRequest, final ApiCallback _callback) throws ApiException {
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

        Object localVarPostBody = setProcessAiConfigRequest;

        // create path and map variables
        String localVarPath = "/v2/process_ai_config/set";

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
    private okhttp3.Call setProcessAiConfigValidateBeforeCall(@javax.annotation.Nonnull SetProcessAiConfigRequest setProcessAiConfigRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'setProcessAiConfigRequest' is set
        if (setProcessAiConfigRequest == null) {
            throw new ApiException("Missing the required parameter 'setProcessAiConfigRequest' when calling setProcessAiConfig(Async)");
        }

        return setProcessAiConfigCall(setProcessAiConfigRequest, _callback);

    }

    /**
     * Save and publish a line&#39;s Process AI config
     * Replaces the whole Process AI config of a line with &#x60;config&#x60; and publishes it, exactly as Save + Publish in the Platform UI does. Read the current config with &#x60;get_process_ai_config&#x60;, edit it, and send the full document back; fields you leave out of &#x60;config&#x60; are not kept. &#x60;config&#x60; must be a JSON object; only the parts the save acts on (&#x60;stages&#x60;, &#x60;processMetrics[].metricGroupId&#x60;, &#x60;stageStatusOQL&#x60;, &#x60;variables&#x60;) are validated.  Creates the line&#39;s config if it has none, otherwise writes a new revision. Pass the &#x60;revision&#x60; you read to fail with 409 instead of overwriting a newer save; omit it to write unconditionally (and when the line has no config yet).  Saving also, in one transaction: - ensures the &#x60;process_ai_active_recommendation&#x60; and &#x60;Operator Session&#x60;   custom interval types exist with an AUTO workflow on the line; - for every distinct &#x60;processMetrics[].metricGroupId&#x60;, upserts a   recommendation metric (&#x60;&lt;metric name&gt;-rec&#x60;) on the line, a   recommendation metric group and the mapping between them; - when stage status intervals are enabled for the organization,   creates or updates the scheduled query behind each stage&#39;s   &#x60;stageStatusOQL&#x60; (writing &#x60;intervalTypeId&#x60;, &#x60;customIntervalTypeId&#x60;,   &#x60;intervalTypeName&#x60; and &#x60;scheduledQueryId&#x60; back into the stage) and   disables managed stage status queries for the line that no stage   references any more.  Every &#x60;metricGroupId&#x60; and &#x60;scheduledQueryId&#x60; must belong to the line&#39;s organization (404 otherwise). Requires write permission on the line; creating, updating or disabling stage status scheduled queries also requires an organization admin token. 
     * @param setProcessAiConfigRequest  (required)
     * @return ProcessAIConfig
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The saved Process AI config. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ProcessAIConfig setProcessAiConfig(@javax.annotation.Nonnull SetProcessAiConfigRequest setProcessAiConfigRequest) throws ApiException {
        ApiResponse<ProcessAIConfig> localVarResp = setProcessAiConfigWithHttpInfo(setProcessAiConfigRequest);
        return localVarResp.getData();
    }

    /**
     * Save and publish a line&#39;s Process AI config
     * Replaces the whole Process AI config of a line with &#x60;config&#x60; and publishes it, exactly as Save + Publish in the Platform UI does. Read the current config with &#x60;get_process_ai_config&#x60;, edit it, and send the full document back; fields you leave out of &#x60;config&#x60; are not kept. &#x60;config&#x60; must be a JSON object; only the parts the save acts on (&#x60;stages&#x60;, &#x60;processMetrics[].metricGroupId&#x60;, &#x60;stageStatusOQL&#x60;, &#x60;variables&#x60;) are validated.  Creates the line&#39;s config if it has none, otherwise writes a new revision. Pass the &#x60;revision&#x60; you read to fail with 409 instead of overwriting a newer save; omit it to write unconditionally (and when the line has no config yet).  Saving also, in one transaction: - ensures the &#x60;process_ai_active_recommendation&#x60; and &#x60;Operator Session&#x60;   custom interval types exist with an AUTO workflow on the line; - for every distinct &#x60;processMetrics[].metricGroupId&#x60;, upserts a   recommendation metric (&#x60;&lt;metric name&gt;-rec&#x60;) on the line, a   recommendation metric group and the mapping between them; - when stage status intervals are enabled for the organization,   creates or updates the scheduled query behind each stage&#39;s   &#x60;stageStatusOQL&#x60; (writing &#x60;intervalTypeId&#x60;, &#x60;customIntervalTypeId&#x60;,   &#x60;intervalTypeName&#x60; and &#x60;scheduledQueryId&#x60; back into the stage) and   disables managed stage status queries for the line that no stage   references any more.  Every &#x60;metricGroupId&#x60; and &#x60;scheduledQueryId&#x60; must belong to the line&#39;s organization (404 otherwise). Requires write permission on the line; creating, updating or disabling stage status scheduled queries also requires an organization admin token. 
     * @param setProcessAiConfigRequest  (required)
     * @return ApiResponse&lt;ProcessAIConfig&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The saved Process AI config. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<ProcessAIConfig> setProcessAiConfigWithHttpInfo(@javax.annotation.Nonnull SetProcessAiConfigRequest setProcessAiConfigRequest) throws ApiException {
        okhttp3.Call localVarCall = setProcessAiConfigValidateBeforeCall(setProcessAiConfigRequest, null);
        Type localVarReturnType = new TypeToken<ProcessAIConfig>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Save and publish a line&#39;s Process AI config (asynchronously)
     * Replaces the whole Process AI config of a line with &#x60;config&#x60; and publishes it, exactly as Save + Publish in the Platform UI does. Read the current config with &#x60;get_process_ai_config&#x60;, edit it, and send the full document back; fields you leave out of &#x60;config&#x60; are not kept. &#x60;config&#x60; must be a JSON object; only the parts the save acts on (&#x60;stages&#x60;, &#x60;processMetrics[].metricGroupId&#x60;, &#x60;stageStatusOQL&#x60;, &#x60;variables&#x60;) are validated.  Creates the line&#39;s config if it has none, otherwise writes a new revision. Pass the &#x60;revision&#x60; you read to fail with 409 instead of overwriting a newer save; omit it to write unconditionally (and when the line has no config yet).  Saving also, in one transaction: - ensures the &#x60;process_ai_active_recommendation&#x60; and &#x60;Operator Session&#x60;   custom interval types exist with an AUTO workflow on the line; - for every distinct &#x60;processMetrics[].metricGroupId&#x60;, upserts a   recommendation metric (&#x60;&lt;metric name&gt;-rec&#x60;) on the line, a   recommendation metric group and the mapping between them; - when stage status intervals are enabled for the organization,   creates or updates the scheduled query behind each stage&#39;s   &#x60;stageStatusOQL&#x60; (writing &#x60;intervalTypeId&#x60;, &#x60;customIntervalTypeId&#x60;,   &#x60;intervalTypeName&#x60; and &#x60;scheduledQueryId&#x60; back into the stage) and   disables managed stage status queries for the line that no stage   references any more.  Every &#x60;metricGroupId&#x60; and &#x60;scheduledQueryId&#x60; must belong to the line&#39;s organization (404 otherwise). Requires write permission on the line; creating, updating or disabling stage status scheduled queries also requires an organization admin token. 
     * @param setProcessAiConfigRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The saved Process AI config. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call setProcessAiConfigAsync(@javax.annotation.Nonnull SetProcessAiConfigRequest setProcessAiConfigRequest, final ApiCallback<ProcessAIConfig> _callback) throws ApiException {

        okhttp3.Call localVarCall = setProcessAiConfigValidateBeforeCall(setProcessAiConfigRequest, _callback);
        Type localVarReturnType = new TypeToken<ProcessAIConfig>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
}
