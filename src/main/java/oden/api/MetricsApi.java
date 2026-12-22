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


import oden.model.DeleteMetricsRequest;
import oden.model.DeviceTags;
import oden.model.GenericError;
import oden.model.Metric;
import oden.model.SearchLines400Response;
import oden.model.SearchLines409Response;
import oden.model.SearchLines500Response;
import oden.model.SearchMetricsRequest;
import oden.model.SearchUnmappedTagsRequest;
import oden.model.SetMetricsRequest;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MetricsApi {
    private ApiClient localVarApiClient;
    private int localHostIndex;
    private String localCustomBaseUrl;

    public MetricsApi() {
        this(Configuration.getDefaultApiClient());
    }

    public MetricsApi(ApiClient apiClient) {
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
     * Build call for deleteMetrics
     * @param deleteMetricsRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The deleted metrics, in request order. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call deleteMetricsCall(@javax.annotation.Nonnull DeleteMetricsRequest deleteMetricsRequest, final ApiCallback _callback) throws ApiException {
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

        Object localVarPostBody = deleteMetricsRequest;

        // create path and map variables
        String localVarPath = "/v2/metrics/delete";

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
    private okhttp3.Call deleteMetricsValidateBeforeCall(@javax.annotation.Nonnull DeleteMetricsRequest deleteMetricsRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'deleteMetricsRequest' is set
        if (deleteMetricsRequest == null) {
            throw new ApiException("Missing the required parameter 'deleteMetricsRequest' when calling deleteMetrics(Async)");
        }

        return deleteMetricsCall(deleteMetricsRequest, _callback);

    }

    /**
     * Delete raw metrics from a line
     * Deletes up to 200 raw metrics, given by &#x60;ids&#x60;, that are on &#x60;line&#x60; (required; by &#x60;id&#x60;, or by &#x60;name&#x60; plus &#x60;factory&#x60;), in one transaction. Deleting also removes the metrics&#39; metric group and interval type mappings and their replay-line copies. Deleted metrics stop appearing in &#x60;search_metrics&#x60;; their history is kept. To stop reading a tag but keep it, use &#x60;set_metrics&#x60; with &#x60;disabled: true&#x60; instead.  Every id must be a raw metric currently on &#x60;line&#x60; (disabled metrics included), otherwise nothing is deleted and the response is 404 (unknown id, or a metric on another line) or 400 (a calculated, windowed or other non-raw metric). Requires an organization admin token and write access to &#x60;line&#x60;. Returns the metrics as they were before deletion. 
     * @param deleteMetricsRequest  (required)
     * @return List&lt;Metric&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The deleted metrics, in request order. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public List<Metric> deleteMetrics(@javax.annotation.Nonnull DeleteMetricsRequest deleteMetricsRequest) throws ApiException {
        ApiResponse<List<Metric>> localVarResp = deleteMetricsWithHttpInfo(deleteMetricsRequest);
        return localVarResp.getData();
    }

    /**
     * Delete raw metrics from a line
     * Deletes up to 200 raw metrics, given by &#x60;ids&#x60;, that are on &#x60;line&#x60; (required; by &#x60;id&#x60;, or by &#x60;name&#x60; plus &#x60;factory&#x60;), in one transaction. Deleting also removes the metrics&#39; metric group and interval type mappings and their replay-line copies. Deleted metrics stop appearing in &#x60;search_metrics&#x60;; their history is kept. To stop reading a tag but keep it, use &#x60;set_metrics&#x60; with &#x60;disabled: true&#x60; instead.  Every id must be a raw metric currently on &#x60;line&#x60; (disabled metrics included), otherwise nothing is deleted and the response is 404 (unknown id, or a metric on another line) or 400 (a calculated, windowed or other non-raw metric). Requires an organization admin token and write access to &#x60;line&#x60;. Returns the metrics as they were before deletion. 
     * @param deleteMetricsRequest  (required)
     * @return ApiResponse&lt;List&lt;Metric&gt;&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The deleted metrics, in request order. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<List<Metric>> deleteMetricsWithHttpInfo(@javax.annotation.Nonnull DeleteMetricsRequest deleteMetricsRequest) throws ApiException {
        okhttp3.Call localVarCall = deleteMetricsValidateBeforeCall(deleteMetricsRequest, null);
        Type localVarReturnType = new TypeToken<List<Metric>>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Delete raw metrics from a line (asynchronously)
     * Deletes up to 200 raw metrics, given by &#x60;ids&#x60;, that are on &#x60;line&#x60; (required; by &#x60;id&#x60;, or by &#x60;name&#x60; plus &#x60;factory&#x60;), in one transaction. Deleting also removes the metrics&#39; metric group and interval type mappings and their replay-line copies. Deleted metrics stop appearing in &#x60;search_metrics&#x60;; their history is kept. To stop reading a tag but keep it, use &#x60;set_metrics&#x60; with &#x60;disabled: true&#x60; instead.  Every id must be a raw metric currently on &#x60;line&#x60; (disabled metrics included), otherwise nothing is deleted and the response is 404 (unknown id, or a metric on another line) or 400 (a calculated, windowed or other non-raw metric). Requires an organization admin token and write access to &#x60;line&#x60;. Returns the metrics as they were before deletion. 
     * @param deleteMetricsRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The deleted metrics, in request order. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call deleteMetricsAsync(@javax.annotation.Nonnull DeleteMetricsRequest deleteMetricsRequest, final ApiCallback<List<Metric>> _callback) throws ApiException {

        okhttp3.Call localVarCall = deleteMetricsValidateBeforeCall(deleteMetricsRequest, _callback);
        Type localVarReturnType = new TypeToken<List<Metric>>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for searchMetrics
     * @param searchMetricsRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The matching metrics. An empty list when nothing matches. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call searchMetricsCall(@javax.annotation.Nonnull SearchMetricsRequest searchMetricsRequest, final ApiCallback _callback) throws ApiException {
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

        Object localVarPostBody = searchMetricsRequest;

        // create path and map variables
        String localVarPath = "/v2/metrics/search";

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
    private okhttp3.Call searchMetricsValidateBeforeCall(@javax.annotation.Nonnull SearchMetricsRequest searchMetricsRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'searchMetricsRequest' is set
        if (searchMetricsRequest == null) {
            throw new ApiException("Missing the required parameter 'searchMetricsRequest' when calling searchMetrics(Async)");
        }

        return searchMetricsCall(searchMetricsRequest, _callback);

    }

    /**
     * Search metrics on a line
     * Returns the metrics (tags) on one &#x60;line&#x60; (required; by &#x60;id&#x60;, or by &#x60;name&#x60; plus &#x60;factory&#x60;). Every kind of metric on the line is listed (raw tags, calculated, windowed, predictive, recommendation and OQL-generated), each with its &#x60;kind&#x60;; only &#x60;raw&#x60; metrics can be written with &#x60;set_metrics&#x60;. Disabled metrics are included with &#x60;disabled: true&#x60;; deleted metrics are not. Metrics on a machine with no device are not listed.  Optional filters, combined with AND: - &#x60;id&#x60;: one metric - &#x60;name&#x60;: exact tag name (the key the device sends) - &#x60;display_name&#x60;: exact display name - &#x60;machine&#x60;: a machine on the line, by &#x60;id&#x60; or &#x60;name&#x60; - &#x60;metric_group&#x60;: metrics mapped to this metric group (by &#x60;id&#x60; or &#x60;name&#x60;)  Requires read access to the line. 
     * @param searchMetricsRequest  (required)
     * @return List&lt;Metric&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The matching metrics. An empty list when nothing matches. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public List<Metric> searchMetrics(@javax.annotation.Nonnull SearchMetricsRequest searchMetricsRequest) throws ApiException {
        ApiResponse<List<Metric>> localVarResp = searchMetricsWithHttpInfo(searchMetricsRequest);
        return localVarResp.getData();
    }

    /**
     * Search metrics on a line
     * Returns the metrics (tags) on one &#x60;line&#x60; (required; by &#x60;id&#x60;, or by &#x60;name&#x60; plus &#x60;factory&#x60;). Every kind of metric on the line is listed (raw tags, calculated, windowed, predictive, recommendation and OQL-generated), each with its &#x60;kind&#x60;; only &#x60;raw&#x60; metrics can be written with &#x60;set_metrics&#x60;. Disabled metrics are included with &#x60;disabled: true&#x60;; deleted metrics are not. Metrics on a machine with no device are not listed.  Optional filters, combined with AND: - &#x60;id&#x60;: one metric - &#x60;name&#x60;: exact tag name (the key the device sends) - &#x60;display_name&#x60;: exact display name - &#x60;machine&#x60;: a machine on the line, by &#x60;id&#x60; or &#x60;name&#x60; - &#x60;metric_group&#x60;: metrics mapped to this metric group (by &#x60;id&#x60; or &#x60;name&#x60;)  Requires read access to the line. 
     * @param searchMetricsRequest  (required)
     * @return ApiResponse&lt;List&lt;Metric&gt;&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The matching metrics. An empty list when nothing matches. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<List<Metric>> searchMetricsWithHttpInfo(@javax.annotation.Nonnull SearchMetricsRequest searchMetricsRequest) throws ApiException {
        okhttp3.Call localVarCall = searchMetricsValidateBeforeCall(searchMetricsRequest, null);
        Type localVarReturnType = new TypeToken<List<Metric>>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Search metrics on a line (asynchronously)
     * Returns the metrics (tags) on one &#x60;line&#x60; (required; by &#x60;id&#x60;, or by &#x60;name&#x60; plus &#x60;factory&#x60;). Every kind of metric on the line is listed (raw tags, calculated, windowed, predictive, recommendation and OQL-generated), each with its &#x60;kind&#x60;; only &#x60;raw&#x60; metrics can be written with &#x60;set_metrics&#x60;. Disabled metrics are included with &#x60;disabled: true&#x60;; deleted metrics are not. Metrics on a machine with no device are not listed.  Optional filters, combined with AND: - &#x60;id&#x60;: one metric - &#x60;name&#x60;: exact tag name (the key the device sends) - &#x60;display_name&#x60;: exact display name - &#x60;machine&#x60;: a machine on the line, by &#x60;id&#x60; or &#x60;name&#x60; - &#x60;metric_group&#x60;: metrics mapped to this metric group (by &#x60;id&#x60; or &#x60;name&#x60;)  Requires read access to the line. 
     * @param searchMetricsRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The matching metrics. An empty list when nothing matches. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call searchMetricsAsync(@javax.annotation.Nonnull SearchMetricsRequest searchMetricsRequest, final ApiCallback<List<Metric>> _callback) throws ApiException {

        okhttp3.Call localVarCall = searchMetricsValidateBeforeCall(searchMetricsRequest, _callback);
        Type localVarReturnType = new TypeToken<List<Metric>>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for searchUnmappedTags
     * @param searchUnmappedTagsRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> One entry per device searched, ordered by device display name then id. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  </td><td>  -  </td></tr>
        <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call searchUnmappedTagsCall(@javax.annotation.Nonnull SearchUnmappedTagsRequest searchUnmappedTagsRequest, final ApiCallback _callback) throws ApiException {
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

        Object localVarPostBody = searchUnmappedTagsRequest;

        // create path and map variables
        String localVarPath = "/v2/unmapped_tag/search";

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
    private okhttp3.Call searchUnmappedTagsValidateBeforeCall(@javax.annotation.Nonnull SearchUnmappedTagsRequest searchUnmappedTagsRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'searchUnmappedTagsRequest' is set
        if (searchUnmappedTagsRequest == null) {
            throw new ApiException("Missing the required parameter 'searchUnmappedTagsRequest' when calling searchUnmappedTags(Async)");
        }

        return searchUnmappedTagsCall(searchUnmappedTagsRequest, _callback);

    }

    /**
     * Search the unmapped tags devices are streaming
     * Lists, per device, the tags the device is currently streaming that are not mapped to any metric, so you can see which data is arriving but not yet usable. Read-only.  Scope the search with &#x60;factory&#x60; (by &#x60;id&#x60;, &#x60;name&#x60; or &#x60;secondary_name&#x60;; every device in that factory), &#x60;devices&#x60; (by &#x60;id&#x60;), or both (only the listed devices, each of which must be in &#x60;factory&#x60;). At least one is required; there is no organization-wide search. At most 100 devices can be searched per request, so a factory with more devices must be searched &#x60;devices&#x60; at a time (device ids are in each result and in the platform&#39;s device settings).  Tags are read from one telemetry message each device sent during the current clock hour (UTC); every message carries the device&#39;s full tag set. A device that has sent nothing this hour has &#x60;has_recent_message: false&#x60; and no &#x60;unmapped_tags&#x60;, which does not mean all of its tags are mapped. Tags that stopped streaming are not reported. A tag counts as mapped when an active metric on the device names it in its protocol config.  Any member of the organization with read access to the device&#39;s factory may call this. Every device and the factory must belong to your organization. This endpoint is rate limited separately from the rest of the API; on 429, wait and retry. 
     * @param searchUnmappedTagsRequest  (required)
     * @return List&lt;DeviceTags&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> One entry per device searched, ordered by device display name then id. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  </td><td>  -  </td></tr>
        <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public List<DeviceTags> searchUnmappedTags(@javax.annotation.Nonnull SearchUnmappedTagsRequest searchUnmappedTagsRequest) throws ApiException {
        ApiResponse<List<DeviceTags>> localVarResp = searchUnmappedTagsWithHttpInfo(searchUnmappedTagsRequest);
        return localVarResp.getData();
    }

    /**
     * Search the unmapped tags devices are streaming
     * Lists, per device, the tags the device is currently streaming that are not mapped to any metric, so you can see which data is arriving but not yet usable. Read-only.  Scope the search with &#x60;factory&#x60; (by &#x60;id&#x60;, &#x60;name&#x60; or &#x60;secondary_name&#x60;; every device in that factory), &#x60;devices&#x60; (by &#x60;id&#x60;), or both (only the listed devices, each of which must be in &#x60;factory&#x60;). At least one is required; there is no organization-wide search. At most 100 devices can be searched per request, so a factory with more devices must be searched &#x60;devices&#x60; at a time (device ids are in each result and in the platform&#39;s device settings).  Tags are read from one telemetry message each device sent during the current clock hour (UTC); every message carries the device&#39;s full tag set. A device that has sent nothing this hour has &#x60;has_recent_message: false&#x60; and no &#x60;unmapped_tags&#x60;, which does not mean all of its tags are mapped. Tags that stopped streaming are not reported. A tag counts as mapped when an active metric on the device names it in its protocol config.  Any member of the organization with read access to the device&#39;s factory may call this. Every device and the factory must belong to your organization. This endpoint is rate limited separately from the rest of the API; on 429, wait and retry. 
     * @param searchUnmappedTagsRequest  (required)
     * @return ApiResponse&lt;List&lt;DeviceTags&gt;&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> One entry per device searched, ordered by device display name then id. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  </td><td>  -  </td></tr>
        <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<List<DeviceTags>> searchUnmappedTagsWithHttpInfo(@javax.annotation.Nonnull SearchUnmappedTagsRequest searchUnmappedTagsRequest) throws ApiException {
        okhttp3.Call localVarCall = searchUnmappedTagsValidateBeforeCall(searchUnmappedTagsRequest, null);
        Type localVarReturnType = new TypeToken<List<DeviceTags>>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Search the unmapped tags devices are streaming (asynchronously)
     * Lists, per device, the tags the device is currently streaming that are not mapped to any metric, so you can see which data is arriving but not yet usable. Read-only.  Scope the search with &#x60;factory&#x60; (by &#x60;id&#x60;, &#x60;name&#x60; or &#x60;secondary_name&#x60;; every device in that factory), &#x60;devices&#x60; (by &#x60;id&#x60;), or both (only the listed devices, each of which must be in &#x60;factory&#x60;). At least one is required; there is no organization-wide search. At most 100 devices can be searched per request, so a factory with more devices must be searched &#x60;devices&#x60; at a time (device ids are in each result and in the platform&#39;s device settings).  Tags are read from one telemetry message each device sent during the current clock hour (UTC); every message carries the device&#39;s full tag set. A device that has sent nothing this hour has &#x60;has_recent_message: false&#x60; and no &#x60;unmapped_tags&#x60;, which does not mean all of its tags are mapped. Tags that stopped streaming are not reported. A tag counts as mapped when an active metric on the device names it in its protocol config.  Any member of the organization with read access to the device&#39;s factory may call this. Every device and the factory must belong to your organization. This endpoint is rate limited separately from the rest of the API; on 429, wait and retry. 
     * @param searchUnmappedTagsRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> One entry per device searched, ordered by device display name then id. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  </td><td>  -  </td></tr>
        <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call searchUnmappedTagsAsync(@javax.annotation.Nonnull SearchUnmappedTagsRequest searchUnmappedTagsRequest, final ApiCallback<List<DeviceTags>> _callback) throws ApiException {

        okhttp3.Call localVarCall = searchUnmappedTagsValidateBeforeCall(searchUnmappedTagsRequest, _callback);
        Type localVarReturnType = new TypeToken<List<DeviceTags>>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for setMetrics
     * @param setMetricsRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The written metrics, one per request entry, in request order. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call setMetricsCall(@javax.annotation.Nonnull SetMetricsRequest setMetricsRequest, final ApiCallback _callback) throws ApiException {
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

        Object localVarPostBody = setMetricsRequest;

        // create path and map variables
        String localVarPath = "/v2/metrics/set";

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
    private okhttp3.Call setMetricsValidateBeforeCall(@javax.annotation.Nonnull SetMetricsRequest setMetricsRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'setMetricsRequest' is set
        if (setMetricsRequest == null) {
            throw new ApiException("Missing the required parameter 'setMetricsRequest' when calling setMetrics(Async)");
        }

        return setMetricsCall(setMetricsRequest, _callback);

    }

    /**
     * Create or update raw metrics on a line
     * Creates or updates up to 200 raw metrics (tags) that end up on &#x60;line&#x60; (required; by &#x60;id&#x60;, or by &#x60;name&#x60; plus &#x60;factory&#x60;). Each entry in &#x60;metrics&#x60; is resolved like this:  - With &#x60;id&#x60;: updates that metric. Fields left out keep their current   value. &#x60;name&#x60; (the tag key) cannot be changed; if given it must match.   Without &#x60;machine&#x60; the metric stays on its machine, which must already be   on &#x60;line&#x60;. With &#x60;machine&#x60; the metric moves to that machine, which must be   on &#x60;line&#x60;; a metric can only move between lines of the same organization. - Without &#x60;id&#x60;: &#x60;machine&#x60; and &#x60;name&#x60; are required. If a raw metric with   that &#x60;name&#x60; already exists on that machine it is updated as above;   otherwise a new metric is created. Defaults on create: &#x60;display_name&#x60; &#x3D;   &#x60;name&#x60;, &#x60;visible&#x60; true, &#x60;use_deltasum&#x60; false, &#x60;disabled&#x60; false, no unit.  Field notes: - &#x60;machine&#x60; (by &#x60;id&#x60; or &#x60;name&#x60;) must be a machine on &#x60;line&#x60; that has a device. - &#x60;unit&#x60; is a unit name such as &#x60;kilogram&#x60;, &#x60;meter&#x60;, &#x60;Celsius&#x60; or   &#x60;parts per minute&#x60; (as shown in &#x60;unit.name&#x60; by &#x60;search_metrics&#x60;); &#x60;\&quot;\&quot;&#x60;   clears it. The unit of a metric that is mapped to a metric group cannot be   changed here, because it must match the group&#39;s kind of quantity. - &#x60;protocol_config&#x60; is the device-specific tag configuration (for example   &#x60;{\&quot;tag\&quot;: \&quot;ns&#x3D;2;s&#x3D;Zone4\&quot;}&#x60;); when given it replaces the whole config. - &#x60;type&#x60; says what the tag stream carries: &#x60;metric&#x60; (a numeric   timeseries), &#x60;product&#x60; (the running product&#39;s name), &#x60;batch&#x60; (the   running batch id) or &#x60;interval&#x60; (interval boundaries). It is stored as   &#x60;protocol_config.type&#x60; and overrides a &#x60;type&#x60; given inside   &#x60;protocol_config&#x60;. A line can have only one enabled &#x60;product&#x60; metric and   one enabled &#x60;batch&#x60; metric. - &#x60;disabled: true&#x60; stops the metric from being read without deleting it.  Entries are written one at a time after all of them have been validated, so a failure part way leaves earlier entries written. Sending the same request again is safe: entries without &#x60;id&#x60; find the metric created the first time by machine and name. This endpoint does not push the new configuration to the edge device; that happens on the device&#39;s next configuration refresh.  Requires an organization admin token and write access to &#x60;line&#x60; and to the current line of every updated metric. The response has one entry per request entry, in request order. 
     * @param setMetricsRequest  (required)
     * @return List&lt;Metric&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The written metrics, one per request entry, in request order. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public List<Metric> setMetrics(@javax.annotation.Nonnull SetMetricsRequest setMetricsRequest) throws ApiException {
        ApiResponse<List<Metric>> localVarResp = setMetricsWithHttpInfo(setMetricsRequest);
        return localVarResp.getData();
    }

    /**
     * Create or update raw metrics on a line
     * Creates or updates up to 200 raw metrics (tags) that end up on &#x60;line&#x60; (required; by &#x60;id&#x60;, or by &#x60;name&#x60; plus &#x60;factory&#x60;). Each entry in &#x60;metrics&#x60; is resolved like this:  - With &#x60;id&#x60;: updates that metric. Fields left out keep their current   value. &#x60;name&#x60; (the tag key) cannot be changed; if given it must match.   Without &#x60;machine&#x60; the metric stays on its machine, which must already be   on &#x60;line&#x60;. With &#x60;machine&#x60; the metric moves to that machine, which must be   on &#x60;line&#x60;; a metric can only move between lines of the same organization. - Without &#x60;id&#x60;: &#x60;machine&#x60; and &#x60;name&#x60; are required. If a raw metric with   that &#x60;name&#x60; already exists on that machine it is updated as above;   otherwise a new metric is created. Defaults on create: &#x60;display_name&#x60; &#x3D;   &#x60;name&#x60;, &#x60;visible&#x60; true, &#x60;use_deltasum&#x60; false, &#x60;disabled&#x60; false, no unit.  Field notes: - &#x60;machine&#x60; (by &#x60;id&#x60; or &#x60;name&#x60;) must be a machine on &#x60;line&#x60; that has a device. - &#x60;unit&#x60; is a unit name such as &#x60;kilogram&#x60;, &#x60;meter&#x60;, &#x60;Celsius&#x60; or   &#x60;parts per minute&#x60; (as shown in &#x60;unit.name&#x60; by &#x60;search_metrics&#x60;); &#x60;\&quot;\&quot;&#x60;   clears it. The unit of a metric that is mapped to a metric group cannot be   changed here, because it must match the group&#39;s kind of quantity. - &#x60;protocol_config&#x60; is the device-specific tag configuration (for example   &#x60;{\&quot;tag\&quot;: \&quot;ns&#x3D;2;s&#x3D;Zone4\&quot;}&#x60;); when given it replaces the whole config. - &#x60;type&#x60; says what the tag stream carries: &#x60;metric&#x60; (a numeric   timeseries), &#x60;product&#x60; (the running product&#39;s name), &#x60;batch&#x60; (the   running batch id) or &#x60;interval&#x60; (interval boundaries). It is stored as   &#x60;protocol_config.type&#x60; and overrides a &#x60;type&#x60; given inside   &#x60;protocol_config&#x60;. A line can have only one enabled &#x60;product&#x60; metric and   one enabled &#x60;batch&#x60; metric. - &#x60;disabled: true&#x60; stops the metric from being read without deleting it.  Entries are written one at a time after all of them have been validated, so a failure part way leaves earlier entries written. Sending the same request again is safe: entries without &#x60;id&#x60; find the metric created the first time by machine and name. This endpoint does not push the new configuration to the edge device; that happens on the device&#39;s next configuration refresh.  Requires an organization admin token and write access to &#x60;line&#x60; and to the current line of every updated metric. The response has one entry per request entry, in request order. 
     * @param setMetricsRequest  (required)
     * @return ApiResponse&lt;List&lt;Metric&gt;&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The written metrics, one per request entry, in request order. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<List<Metric>> setMetricsWithHttpInfo(@javax.annotation.Nonnull SetMetricsRequest setMetricsRequest) throws ApiException {
        okhttp3.Call localVarCall = setMetricsValidateBeforeCall(setMetricsRequest, null);
        Type localVarReturnType = new TypeToken<List<Metric>>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Create or update raw metrics on a line (asynchronously)
     * Creates or updates up to 200 raw metrics (tags) that end up on &#x60;line&#x60; (required; by &#x60;id&#x60;, or by &#x60;name&#x60; plus &#x60;factory&#x60;). Each entry in &#x60;metrics&#x60; is resolved like this:  - With &#x60;id&#x60;: updates that metric. Fields left out keep their current   value. &#x60;name&#x60; (the tag key) cannot be changed; if given it must match.   Without &#x60;machine&#x60; the metric stays on its machine, which must already be   on &#x60;line&#x60;. With &#x60;machine&#x60; the metric moves to that machine, which must be   on &#x60;line&#x60;; a metric can only move between lines of the same organization. - Without &#x60;id&#x60;: &#x60;machine&#x60; and &#x60;name&#x60; are required. If a raw metric with   that &#x60;name&#x60; already exists on that machine it is updated as above;   otherwise a new metric is created. Defaults on create: &#x60;display_name&#x60; &#x3D;   &#x60;name&#x60;, &#x60;visible&#x60; true, &#x60;use_deltasum&#x60; false, &#x60;disabled&#x60; false, no unit.  Field notes: - &#x60;machine&#x60; (by &#x60;id&#x60; or &#x60;name&#x60;) must be a machine on &#x60;line&#x60; that has a device. - &#x60;unit&#x60; is a unit name such as &#x60;kilogram&#x60;, &#x60;meter&#x60;, &#x60;Celsius&#x60; or   &#x60;parts per minute&#x60; (as shown in &#x60;unit.name&#x60; by &#x60;search_metrics&#x60;); &#x60;\&quot;\&quot;&#x60;   clears it. The unit of a metric that is mapped to a metric group cannot be   changed here, because it must match the group&#39;s kind of quantity. - &#x60;protocol_config&#x60; is the device-specific tag configuration (for example   &#x60;{\&quot;tag\&quot;: \&quot;ns&#x3D;2;s&#x3D;Zone4\&quot;}&#x60;); when given it replaces the whole config. - &#x60;type&#x60; says what the tag stream carries: &#x60;metric&#x60; (a numeric   timeseries), &#x60;product&#x60; (the running product&#39;s name), &#x60;batch&#x60; (the   running batch id) or &#x60;interval&#x60; (interval boundaries). It is stored as   &#x60;protocol_config.type&#x60; and overrides a &#x60;type&#x60; given inside   &#x60;protocol_config&#x60;. A line can have only one enabled &#x60;product&#x60; metric and   one enabled &#x60;batch&#x60; metric. - &#x60;disabled: true&#x60; stops the metric from being read without deleting it.  Entries are written one at a time after all of them have been validated, so a failure part way leaves earlier entries written. Sending the same request again is safe: entries without &#x60;id&#x60; find the metric created the first time by machine and name. This endpoint does not push the new configuration to the edge device; that happens on the device&#39;s next configuration refresh.  Requires an organization admin token and write access to &#x60;line&#x60; and to the current line of every updated metric. The response has one entry per request entry, in request order. 
     * @param setMetricsRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The written metrics, one per request entry, in request order. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call setMetricsAsync(@javax.annotation.Nonnull SetMetricsRequest setMetricsRequest, final ApiCallback<List<Metric>> _callback) throws ApiException {

        okhttp3.Call localVarCall = setMetricsValidateBeforeCall(setMetricsRequest, _callback);
        Type localVarReturnType = new TypeToken<List<Metric>>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
}
