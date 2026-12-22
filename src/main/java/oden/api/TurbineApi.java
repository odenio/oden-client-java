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
import oden.model.OQLGeneratedMetric;
import oden.model.ScheduledQuery;
import oden.model.ScheduledQueryTask;
import oden.model.SearchLines400Response;
import oden.model.SearchLines409Response;
import oden.model.SearchLines500Response;
import oden.model.SearchOqlGeneratedMetricsRequest;
import oden.model.SearchScheduledQueriesRequest;
import oden.model.SearchScheduledQueryTasksRequest;
import oden.model.SearchUnmappedTagsRequestDevicesInner;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TurbineApi {
    private ApiClient localVarApiClient;
    private int localHostIndex;
    private String localCustomBaseUrl;

    public TurbineApi() {
        this(Configuration.getDefaultApiClient());
    }

    public TurbineApi(ApiClient apiClient) {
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
     * Build call for deleteOqlGeneratedMetric
     * @param searchUnmappedTagsRequestDevicesInner  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The deleted OQL-generated metric. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call deleteOqlGeneratedMetricCall(@javax.annotation.Nonnull SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner, final ApiCallback _callback) throws ApiException {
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
        String localVarPath = "/v2/oql_generated_metric/delete";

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
    private okhttp3.Call deleteOqlGeneratedMetricValidateBeforeCall(@javax.annotation.Nonnull SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'searchUnmappedTagsRequestDevicesInner' is set
        if (searchUnmappedTagsRequestDevicesInner == null) {
            throw new ApiException("Missing the required parameter 'searchUnmappedTagsRequestDevicesInner' when calling deleteOqlGeneratedMetric(Async)");
        }

        return deleteOqlGeneratedMetricCall(searchUnmappedTagsRequestDevicesInner, _callback);

    }

    /**
     * Delete an OQL-generated metric
     * Deletes an OQL-generated metric by &#x60;id&#x60; (required) and returns it as it was. It stops publishing within about a minute; values already published are kept. Deleting an id that does not exist, or was already deleted, is a 404. Requires an organization admin token and write access to the metric&#39;s line. 
     * @param searchUnmappedTagsRequestDevicesInner  (required)
     * @return OQLGeneratedMetric
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The deleted OQL-generated metric. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public OQLGeneratedMetric deleteOqlGeneratedMetric(@javax.annotation.Nonnull SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner) throws ApiException {
        ApiResponse<OQLGeneratedMetric> localVarResp = deleteOqlGeneratedMetricWithHttpInfo(searchUnmappedTagsRequestDevicesInner);
        return localVarResp.getData();
    }

    /**
     * Delete an OQL-generated metric
     * Deletes an OQL-generated metric by &#x60;id&#x60; (required) and returns it as it was. It stops publishing within about a minute; values already published are kept. Deleting an id that does not exist, or was already deleted, is a 404. Requires an organization admin token and write access to the metric&#39;s line. 
     * @param searchUnmappedTagsRequestDevicesInner  (required)
     * @return ApiResponse&lt;OQLGeneratedMetric&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The deleted OQL-generated metric. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<OQLGeneratedMetric> deleteOqlGeneratedMetricWithHttpInfo(@javax.annotation.Nonnull SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner) throws ApiException {
        okhttp3.Call localVarCall = deleteOqlGeneratedMetricValidateBeforeCall(searchUnmappedTagsRequestDevicesInner, null);
        Type localVarReturnType = new TypeToken<OQLGeneratedMetric>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Delete an OQL-generated metric (asynchronously)
     * Deletes an OQL-generated metric by &#x60;id&#x60; (required) and returns it as it was. It stops publishing within about a minute; values already published are kept. Deleting an id that does not exist, or was already deleted, is a 404. Requires an organization admin token and write access to the metric&#39;s line. 
     * @param searchUnmappedTagsRequestDevicesInner  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The deleted OQL-generated metric. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call deleteOqlGeneratedMetricAsync(@javax.annotation.Nonnull SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner, final ApiCallback<OQLGeneratedMetric> _callback) throws ApiException {

        okhttp3.Call localVarCall = deleteOqlGeneratedMetricValidateBeforeCall(searchUnmappedTagsRequestDevicesInner, _callback);
        Type localVarReturnType = new TypeToken<OQLGeneratedMetric>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for deleteScheduledQuery
     * @param searchUnmappedTagsRequestDevicesInner  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The deleted scheduled query. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call deleteScheduledQueryCall(@javax.annotation.Nonnull SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner, final ApiCallback _callback) throws ApiException {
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
        String localVarPath = "/v2/scheduled_query/delete";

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
    private okhttp3.Call deleteScheduledQueryValidateBeforeCall(@javax.annotation.Nonnull SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'searchUnmappedTagsRequestDevicesInner' is set
        if (searchUnmappedTagsRequestDevicesInner == null) {
            throw new ApiException("Missing the required parameter 'searchUnmappedTagsRequestDevicesInner' when calling deleteScheduledQuery(Async)");
        }

        return deleteScheduledQueryCall(searchUnmappedTagsRequestDevicesInner, _callback);

    }

    /**
     * Delete a scheduled OQL query
     * Deletes a scheduled query by &#x60;id&#x60; (required) and returns it as it was. It stops running within about a minute. Intervals it already wrote are kept. Deleting an id that does not exist, or was already deleted, is a 404. Requires an organization admin token. 
     * @param searchUnmappedTagsRequestDevicesInner  (required)
     * @return ScheduledQuery
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The deleted scheduled query. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ScheduledQuery deleteScheduledQuery(@javax.annotation.Nonnull SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner) throws ApiException {
        ApiResponse<ScheduledQuery> localVarResp = deleteScheduledQueryWithHttpInfo(searchUnmappedTagsRequestDevicesInner);
        return localVarResp.getData();
    }

    /**
     * Delete a scheduled OQL query
     * Deletes a scheduled query by &#x60;id&#x60; (required) and returns it as it was. It stops running within about a minute. Intervals it already wrote are kept. Deleting an id that does not exist, or was already deleted, is a 404. Requires an organization admin token. 
     * @param searchUnmappedTagsRequestDevicesInner  (required)
     * @return ApiResponse&lt;ScheduledQuery&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The deleted scheduled query. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<ScheduledQuery> deleteScheduledQueryWithHttpInfo(@javax.annotation.Nonnull SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner) throws ApiException {
        okhttp3.Call localVarCall = deleteScheduledQueryValidateBeforeCall(searchUnmappedTagsRequestDevicesInner, null);
        Type localVarReturnType = new TypeToken<ScheduledQuery>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Delete a scheduled OQL query (asynchronously)
     * Deletes a scheduled query by &#x60;id&#x60; (required) and returns it as it was. It stops running within about a minute. Intervals it already wrote are kept. Deleting an id that does not exist, or was already deleted, is a 404. Requires an organization admin token. 
     * @param searchUnmappedTagsRequestDevicesInner  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The deleted scheduled query. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call deleteScheduledQueryAsync(@javax.annotation.Nonnull SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner, final ApiCallback<ScheduledQuery> _callback) throws ApiException {

        okhttp3.Call localVarCall = deleteScheduledQueryValidateBeforeCall(searchUnmappedTagsRequestDevicesInner, _callback);
        Type localVarReturnType = new TypeToken<ScheduledQuery>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for searchOqlGeneratedMetrics
     * @param searchOqlGeneratedMetricsRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The matching OQL-generated metrics. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call searchOqlGeneratedMetricsCall(@javax.annotation.Nonnull SearchOqlGeneratedMetricsRequest searchOqlGeneratedMetricsRequest, final ApiCallback _callback) throws ApiException {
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

        Object localVarPostBody = searchOqlGeneratedMetricsRequest;

        // create path and map variables
        String localVarPath = "/v2/oql_generated_metric/search";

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
    private okhttp3.Call searchOqlGeneratedMetricsValidateBeforeCall(@javax.annotation.Nonnull SearchOqlGeneratedMetricsRequest searchOqlGeneratedMetricsRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'searchOqlGeneratedMetricsRequest' is set
        if (searchOqlGeneratedMetricsRequest == null) {
            throw new ApiException("Missing the required parameter 'searchOqlGeneratedMetricsRequest' when calling searchOqlGeneratedMetrics(Async)");
        }

        return searchOqlGeneratedMetricsCall(searchOqlGeneratedMetricsRequest, _callback);

    }

    /**
     * Search OQL-generated metrics
     * Lists your organization&#39;s OQL-generated metrics: metrics whose values are computed by an OQL macro on a &#x60;schedule&#x60; and published as if a machine had reported them.  Every filter is optional and they combine with AND; send &#x60;{}&#x60; to list all. &#x60;line&#x60; may be given by &#x60;id&#x60;, or by &#x60;name&#x60; and &#x60;factory&#x60;. Metrics on lines you cannot read are left out. 
     * @param searchOqlGeneratedMetricsRequest  (required)
     * @return List&lt;OQLGeneratedMetric&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The matching OQL-generated metrics. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public List<OQLGeneratedMetric> searchOqlGeneratedMetrics(@javax.annotation.Nonnull SearchOqlGeneratedMetricsRequest searchOqlGeneratedMetricsRequest) throws ApiException {
        ApiResponse<List<OQLGeneratedMetric>> localVarResp = searchOqlGeneratedMetricsWithHttpInfo(searchOqlGeneratedMetricsRequest);
        return localVarResp.getData();
    }

    /**
     * Search OQL-generated metrics
     * Lists your organization&#39;s OQL-generated metrics: metrics whose values are computed by an OQL macro on a &#x60;schedule&#x60; and published as if a machine had reported them.  Every filter is optional and they combine with AND; send &#x60;{}&#x60; to list all. &#x60;line&#x60; may be given by &#x60;id&#x60;, or by &#x60;name&#x60; and &#x60;factory&#x60;. Metrics on lines you cannot read are left out. 
     * @param searchOqlGeneratedMetricsRequest  (required)
     * @return ApiResponse&lt;List&lt;OQLGeneratedMetric&gt;&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The matching OQL-generated metrics. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<List<OQLGeneratedMetric>> searchOqlGeneratedMetricsWithHttpInfo(@javax.annotation.Nonnull SearchOqlGeneratedMetricsRequest searchOqlGeneratedMetricsRequest) throws ApiException {
        okhttp3.Call localVarCall = searchOqlGeneratedMetricsValidateBeforeCall(searchOqlGeneratedMetricsRequest, null);
        Type localVarReturnType = new TypeToken<List<OQLGeneratedMetric>>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Search OQL-generated metrics (asynchronously)
     * Lists your organization&#39;s OQL-generated metrics: metrics whose values are computed by an OQL macro on a &#x60;schedule&#x60; and published as if a machine had reported them.  Every filter is optional and they combine with AND; send &#x60;{}&#x60; to list all. &#x60;line&#x60; may be given by &#x60;id&#x60;, or by &#x60;name&#x60; and &#x60;factory&#x60;. Metrics on lines you cannot read are left out. 
     * @param searchOqlGeneratedMetricsRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The matching OQL-generated metrics. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call searchOqlGeneratedMetricsAsync(@javax.annotation.Nonnull SearchOqlGeneratedMetricsRequest searchOqlGeneratedMetricsRequest, final ApiCallback<List<OQLGeneratedMetric>> _callback) throws ApiException {

        okhttp3.Call localVarCall = searchOqlGeneratedMetricsValidateBeforeCall(searchOqlGeneratedMetricsRequest, _callback);
        Type localVarReturnType = new TypeToken<List<OQLGeneratedMetric>>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for searchScheduledQueries
     * @param searchScheduledQueriesRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The matching scheduled queries. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call searchScheduledQueriesCall(@javax.annotation.Nonnull SearchScheduledQueriesRequest searchScheduledQueriesRequest, final ApiCallback _callback) throws ApiException {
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

        Object localVarPostBody = searchScheduledQueriesRequest;

        // create path and map variables
        String localVarPath = "/v2/scheduled_query/search";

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
    private okhttp3.Call searchScheduledQueriesValidateBeforeCall(@javax.annotation.Nonnull SearchScheduledQueriesRequest searchScheduledQueriesRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'searchScheduledQueriesRequest' is set
        if (searchScheduledQueriesRequest == null) {
            throw new ApiException("Missing the required parameter 'searchScheduledQueriesRequest' when calling searchScheduledQueries(Async)");
        }

        return searchScheduledQueriesCall(searchScheduledQueriesRequest, _callback);

    }

    /**
     * Search scheduled OQL queries
     * Lists your organization&#39;s scheduled OQL queries (also called Turbine queries or detectors). Each one runs an OQL query, or an OQL macro, on a fixed &#x60;schedule&#x60; and writes intervals of &#x60;interval_type&#x60; from the result.  Every filter is optional and they combine with AND; send &#x60;{}&#x60; to list all. &#x60;interval_type&#x60; may be given by &#x60;id&#x60; or &#x60;name&#x60;.  The response includes the full OQL text. Use &#x60;search_scheduled_query_tasks&#x60; to see whether recent executions failed and why. 
     * @param searchScheduledQueriesRequest  (required)
     * @return List&lt;ScheduledQuery&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The matching scheduled queries. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public List<ScheduledQuery> searchScheduledQueries(@javax.annotation.Nonnull SearchScheduledQueriesRequest searchScheduledQueriesRequest) throws ApiException {
        ApiResponse<List<ScheduledQuery>> localVarResp = searchScheduledQueriesWithHttpInfo(searchScheduledQueriesRequest);
        return localVarResp.getData();
    }

    /**
     * Search scheduled OQL queries
     * Lists your organization&#39;s scheduled OQL queries (also called Turbine queries or detectors). Each one runs an OQL query, or an OQL macro, on a fixed &#x60;schedule&#x60; and writes intervals of &#x60;interval_type&#x60; from the result.  Every filter is optional and they combine with AND; send &#x60;{}&#x60; to list all. &#x60;interval_type&#x60; may be given by &#x60;id&#x60; or &#x60;name&#x60;.  The response includes the full OQL text. Use &#x60;search_scheduled_query_tasks&#x60; to see whether recent executions failed and why. 
     * @param searchScheduledQueriesRequest  (required)
     * @return ApiResponse&lt;List&lt;ScheduledQuery&gt;&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The matching scheduled queries. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<List<ScheduledQuery>> searchScheduledQueriesWithHttpInfo(@javax.annotation.Nonnull SearchScheduledQueriesRequest searchScheduledQueriesRequest) throws ApiException {
        okhttp3.Call localVarCall = searchScheduledQueriesValidateBeforeCall(searchScheduledQueriesRequest, null);
        Type localVarReturnType = new TypeToken<List<ScheduledQuery>>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Search scheduled OQL queries (asynchronously)
     * Lists your organization&#39;s scheduled OQL queries (also called Turbine queries or detectors). Each one runs an OQL query, or an OQL macro, on a fixed &#x60;schedule&#x60; and writes intervals of &#x60;interval_type&#x60; from the result.  Every filter is optional and they combine with AND; send &#x60;{}&#x60; to list all. &#x60;interval_type&#x60; may be given by &#x60;id&#x60; or &#x60;name&#x60;.  The response includes the full OQL text. Use &#x60;search_scheduled_query_tasks&#x60; to see whether recent executions failed and why. 
     * @param searchScheduledQueriesRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The matching scheduled queries. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call searchScheduledQueriesAsync(@javax.annotation.Nonnull SearchScheduledQueriesRequest searchScheduledQueriesRequest, final ApiCallback<List<ScheduledQuery>> _callback) throws ApiException {

        okhttp3.Call localVarCall = searchScheduledQueriesValidateBeforeCall(searchScheduledQueriesRequest, _callback);
        Type localVarReturnType = new TypeToken<List<ScheduledQuery>>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for searchScheduledQueryTasks
     * @param searchScheduledQueryTasksRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The matching tasks, newest first. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call searchScheduledQueryTasksCall(@javax.annotation.Nonnull SearchScheduledQueryTasksRequest searchScheduledQueryTasksRequest, final ApiCallback _callback) throws ApiException {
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

        Object localVarPostBody = searchScheduledQueryTasksRequest;

        // create path and map variables
        String localVarPath = "/v2/scheduled_query_task/search";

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
    private okhttp3.Call searchScheduledQueryTasksValidateBeforeCall(@javax.annotation.Nonnull SearchScheduledQueryTasksRequest searchScheduledQueryTasksRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'searchScheduledQueryTasksRequest' is set
        if (searchScheduledQueryTasksRequest == null) {
            throw new ApiException("Missing the required parameter 'searchScheduledQueryTasksRequest' when calling searchScheduledQueryTasks(Async)");
        }

        return searchScheduledQueryTasksCall(searchScheduledQueryTasksRequest, _callback);

    }

    /**
     * Search scheduled query executions
     * Lists executions (tasks) of your organization&#39;s scheduled queries whose scheduled time falls in [&#x60;start&#x60;, &#x60;end&#x60;). Use it to find out whether a detector is failing and why: failed tasks carry the error in &#x60;metadata&#x60;.  &#x60;start&#x60; and &#x60;end&#x60; are required and at most 24 hours apart. &#x60;status&#x60; defaults to &#x60;[failed]&#x60;. Asking for &#x60;success&#x60; requires &#x60;scheduled_query&#x60;, since a busy organization records a successful task every few seconds. Results are newest first and capped at 1000; narrow the window if you hit the cap. 
     * @param searchScheduledQueryTasksRequest  (required)
     * @return List&lt;ScheduledQueryTask&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The matching tasks, newest first. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public List<ScheduledQueryTask> searchScheduledQueryTasks(@javax.annotation.Nonnull SearchScheduledQueryTasksRequest searchScheduledQueryTasksRequest) throws ApiException {
        ApiResponse<List<ScheduledQueryTask>> localVarResp = searchScheduledQueryTasksWithHttpInfo(searchScheduledQueryTasksRequest);
        return localVarResp.getData();
    }

    /**
     * Search scheduled query executions
     * Lists executions (tasks) of your organization&#39;s scheduled queries whose scheduled time falls in [&#x60;start&#x60;, &#x60;end&#x60;). Use it to find out whether a detector is failing and why: failed tasks carry the error in &#x60;metadata&#x60;.  &#x60;start&#x60; and &#x60;end&#x60; are required and at most 24 hours apart. &#x60;status&#x60; defaults to &#x60;[failed]&#x60;. Asking for &#x60;success&#x60; requires &#x60;scheduled_query&#x60;, since a busy organization records a successful task every few seconds. Results are newest first and capped at 1000; narrow the window if you hit the cap. 
     * @param searchScheduledQueryTasksRequest  (required)
     * @return ApiResponse&lt;List&lt;ScheduledQueryTask&gt;&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The matching tasks, newest first. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<List<ScheduledQueryTask>> searchScheduledQueryTasksWithHttpInfo(@javax.annotation.Nonnull SearchScheduledQueryTasksRequest searchScheduledQueryTasksRequest) throws ApiException {
        okhttp3.Call localVarCall = searchScheduledQueryTasksValidateBeforeCall(searchScheduledQueryTasksRequest, null);
        Type localVarReturnType = new TypeToken<List<ScheduledQueryTask>>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Search scheduled query executions (asynchronously)
     * Lists executions (tasks) of your organization&#39;s scheduled queries whose scheduled time falls in [&#x60;start&#x60;, &#x60;end&#x60;). Use it to find out whether a detector is failing and why: failed tasks carry the error in &#x60;metadata&#x60;.  &#x60;start&#x60; and &#x60;end&#x60; are required and at most 24 hours apart. &#x60;status&#x60; defaults to &#x60;[failed]&#x60;. Asking for &#x60;success&#x60; requires &#x60;scheduled_query&#x60;, since a busy organization records a successful task every few seconds. Results are newest first and capped at 1000; narrow the window if you hit the cap. 
     * @param searchScheduledQueryTasksRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The matching tasks, newest first. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call searchScheduledQueryTasksAsync(@javax.annotation.Nonnull SearchScheduledQueryTasksRequest searchScheduledQueryTasksRequest, final ApiCallback<List<ScheduledQueryTask>> _callback) throws ApiException {

        okhttp3.Call localVarCall = searchScheduledQueryTasksValidateBeforeCall(searchScheduledQueryTasksRequest, _callback);
        Type localVarReturnType = new TypeToken<List<ScheduledQueryTask>>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for setOqlGeneratedMetric
     * @param oqLGeneratedMetric  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The OQL-generated metric after set. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call setOqlGeneratedMetricCall(@javax.annotation.Nonnull OQLGeneratedMetric oqLGeneratedMetric, final ApiCallback _callback) throws ApiException {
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

        Object localVarPostBody = oqLGeneratedMetric;

        // create path and map variables
        String localVarPath = "/v2/oql_generated_metric/set";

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
    private okhttp3.Call setOqlGeneratedMetricValidateBeforeCall(@javax.annotation.Nonnull OQLGeneratedMetric oqLGeneratedMetric, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'oqLGeneratedMetric' is set
        if (oqLGeneratedMetric == null) {
            throw new ApiException("Missing the required parameter 'oqLGeneratedMetric' when calling setOqlGeneratedMetric(Async)");
        }

        return setOqlGeneratedMetricCall(oqLGeneratedMetric, _callback);

    }

    /**
     * Create or update an OQL-generated metric
     * **Create** (no &#x60;id&#x60;): &#x60;machine_id&#x60;, &#x60;display_name&#x60;, &#x60;macro_id&#x60; and &#x60;column_config&#x60; are required. The metric is published on the line of &#x60;machine_id&#x60;, under &#x60;name&#x60;, which is &#x60;display_name&#x60; in snake_case. Defaults: &#x60;schedule&#x60; &#x60;60s&#x60;, &#x60;enabled&#x60; &#x60;true&#x60;, &#x60;display_decimals&#x60; 2, &#x60;use_deltasum&#x60; &#x60;false&#x60;. Create is not idempotent: search by &#x60;display_name&#x60; before retrying.  **Update** (with &#x60;id&#x60;): fields you omit keep their current value. &#x60;variables&#x60; and &#x60;column_config&#x60;, when sent, replace the whole map. Changing &#x60;display_name&#x60; changes &#x60;name&#x60;.  &#x60;column_config&#x60; maps metric fields to columns the macro returns: &#x60;value&#x60; is required; &#x60;event_timestamp&#x60; is required when the macro returns more than one row per execution (otherwise the end of the query window is used). &#x60;variables&#x60; are static &#x60;$name&#x60; substitutions applied to the macro. &#x60;schedule&#x60; is a duration from &#x60;60s&#x60; to &#x60;10m&#x60;.  The machine must be on a line in your organization that you can write to, and the macro must be your organization&#39;s own or a global one. Requires an organization admin token. 
     * @param oqLGeneratedMetric  (required)
     * @return OQLGeneratedMetric
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The OQL-generated metric after set. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public OQLGeneratedMetric setOqlGeneratedMetric(@javax.annotation.Nonnull OQLGeneratedMetric oqLGeneratedMetric) throws ApiException {
        ApiResponse<OQLGeneratedMetric> localVarResp = setOqlGeneratedMetricWithHttpInfo(oqLGeneratedMetric);
        return localVarResp.getData();
    }

    /**
     * Create or update an OQL-generated metric
     * **Create** (no &#x60;id&#x60;): &#x60;machine_id&#x60;, &#x60;display_name&#x60;, &#x60;macro_id&#x60; and &#x60;column_config&#x60; are required. The metric is published on the line of &#x60;machine_id&#x60;, under &#x60;name&#x60;, which is &#x60;display_name&#x60; in snake_case. Defaults: &#x60;schedule&#x60; &#x60;60s&#x60;, &#x60;enabled&#x60; &#x60;true&#x60;, &#x60;display_decimals&#x60; 2, &#x60;use_deltasum&#x60; &#x60;false&#x60;. Create is not idempotent: search by &#x60;display_name&#x60; before retrying.  **Update** (with &#x60;id&#x60;): fields you omit keep their current value. &#x60;variables&#x60; and &#x60;column_config&#x60;, when sent, replace the whole map. Changing &#x60;display_name&#x60; changes &#x60;name&#x60;.  &#x60;column_config&#x60; maps metric fields to columns the macro returns: &#x60;value&#x60; is required; &#x60;event_timestamp&#x60; is required when the macro returns more than one row per execution (otherwise the end of the query window is used). &#x60;variables&#x60; are static &#x60;$name&#x60; substitutions applied to the macro. &#x60;schedule&#x60; is a duration from &#x60;60s&#x60; to &#x60;10m&#x60;.  The machine must be on a line in your organization that you can write to, and the macro must be your organization&#39;s own or a global one. Requires an organization admin token. 
     * @param oqLGeneratedMetric  (required)
     * @return ApiResponse&lt;OQLGeneratedMetric&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The OQL-generated metric after set. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<OQLGeneratedMetric> setOqlGeneratedMetricWithHttpInfo(@javax.annotation.Nonnull OQLGeneratedMetric oqLGeneratedMetric) throws ApiException {
        okhttp3.Call localVarCall = setOqlGeneratedMetricValidateBeforeCall(oqLGeneratedMetric, null);
        Type localVarReturnType = new TypeToken<OQLGeneratedMetric>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Create or update an OQL-generated metric (asynchronously)
     * **Create** (no &#x60;id&#x60;): &#x60;machine_id&#x60;, &#x60;display_name&#x60;, &#x60;macro_id&#x60; and &#x60;column_config&#x60; are required. The metric is published on the line of &#x60;machine_id&#x60;, under &#x60;name&#x60;, which is &#x60;display_name&#x60; in snake_case. Defaults: &#x60;schedule&#x60; &#x60;60s&#x60;, &#x60;enabled&#x60; &#x60;true&#x60;, &#x60;display_decimals&#x60; 2, &#x60;use_deltasum&#x60; &#x60;false&#x60;. Create is not idempotent: search by &#x60;display_name&#x60; before retrying.  **Update** (with &#x60;id&#x60;): fields you omit keep their current value. &#x60;variables&#x60; and &#x60;column_config&#x60;, when sent, replace the whole map. Changing &#x60;display_name&#x60; changes &#x60;name&#x60;.  &#x60;column_config&#x60; maps metric fields to columns the macro returns: &#x60;value&#x60; is required; &#x60;event_timestamp&#x60; is required when the macro returns more than one row per execution (otherwise the end of the query window is used). &#x60;variables&#x60; are static &#x60;$name&#x60; substitutions applied to the macro. &#x60;schedule&#x60; is a duration from &#x60;60s&#x60; to &#x60;10m&#x60;.  The machine must be on a line in your organization that you can write to, and the macro must be your organization&#39;s own or a global one. Requires an organization admin token. 
     * @param oqLGeneratedMetric  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The OQL-generated metric after set. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call setOqlGeneratedMetricAsync(@javax.annotation.Nonnull OQLGeneratedMetric oqLGeneratedMetric, final ApiCallback<OQLGeneratedMetric> _callback) throws ApiException {

        okhttp3.Call localVarCall = setOqlGeneratedMetricValidateBeforeCall(oqLGeneratedMetric, _callback);
        Type localVarReturnType = new TypeToken<OQLGeneratedMetric>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for setScheduledQuery
     * @param scheduledQuery  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The scheduled query after set. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call setScheduledQueryCall(@javax.annotation.Nonnull ScheduledQuery scheduledQuery, final ApiCallback _callback) throws ApiException {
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

        Object localVarPostBody = scheduledQuery;

        // create path and map variables
        String localVarPath = "/v2/scheduled_query/set";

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
    private okhttp3.Call setScheduledQueryValidateBeforeCall(@javax.annotation.Nonnull ScheduledQuery scheduledQuery, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'scheduledQuery' is set
        if (scheduledQuery == null) {
            throw new ApiException("Missing the required parameter 'scheduledQuery' when calling setScheduledQuery(Async)");
        }

        return setScheduledQueryCall(scheduledQuery, _callback);

    }

    /**
     * Create or update a scheduled OQL query
     * **Create** (no &#x60;id&#x60;): &#x60;label&#x60;, &#x60;task_type&#x60;, and exactly one of &#x60;query&#x60; or &#x60;macro_id&#x60; are required. &#x60;interval_type&#x60; is required unless &#x60;task_type&#x60; is &#x60;create_run_interval&#x60;, where it defaults to the built-in &#x60;RUN&#x60; type. &#x60;schedule&#x60; defaults to &#x60;60s&#x60;, &#x60;enabled&#x60; to &#x60;true&#x60;. Create is not idempotent: sending the same body twice creates two scheduled queries, so search by &#x60;label&#x60; first when retrying.  **Update** (with &#x60;id&#x60;): fields you omit keep their current value. Sending &#x60;query&#x60; switches the scheduled query to that inline OQL and clears its macro; sending &#x60;macro_id&#x60; does the reverse. &#x60;variables&#x60;, when sent, replaces the whole map (&#x60;{}&#x60; clears it).  **Task types and the columns the OQL must return:** - &#x60;create_custom_interval&#x60;: line id, bucket timestamp, then a boolean \&quot;is   breaching\&quot; (or a &#x60;metadata&#x60; JSON string) column; an optional   &#x60;interval_name&#x60; column overrides &#x60;default_value&#x60; per interval.   &#x60;default_value&#x60; names the interval otherwise. - &#x60;create_run_interval&#x60;: line id, bucket timestamp, boolean column; starts and   ends runs. - &#x60;create_custom_interval_bulk&#x60;: named columns &#x60;line_id&#x60;, &#x60;start&#x60;, &#x60;end&#x60;,   &#x60;interval_name&#x60;, and optionally &#x60;metadata&#x60;; writes many intervals per   execution.  &#x60;schedule&#x60; is a Go duration such as &#x60;10s&#x60;, &#x60;1m&#x60; or &#x60;1h&#x60;. &#x60;variables&#x60; are static &#x60;$name&#x60; substitutions applied before execution. The OQL is not validated here; lines it reads are authorized when it runs.  The interval type must belong to your organization (the built-in &#x60;RUN&#x60; type is allowed, and only with &#x60;create_run_interval&#x60;). A macro must be your organization&#39;s own or a global one. Requires an organization admin token. 
     * @param scheduledQuery  (required)
     * @return ScheduledQuery
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The scheduled query after set. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ScheduledQuery setScheduledQuery(@javax.annotation.Nonnull ScheduledQuery scheduledQuery) throws ApiException {
        ApiResponse<ScheduledQuery> localVarResp = setScheduledQueryWithHttpInfo(scheduledQuery);
        return localVarResp.getData();
    }

    /**
     * Create or update a scheduled OQL query
     * **Create** (no &#x60;id&#x60;): &#x60;label&#x60;, &#x60;task_type&#x60;, and exactly one of &#x60;query&#x60; or &#x60;macro_id&#x60; are required. &#x60;interval_type&#x60; is required unless &#x60;task_type&#x60; is &#x60;create_run_interval&#x60;, where it defaults to the built-in &#x60;RUN&#x60; type. &#x60;schedule&#x60; defaults to &#x60;60s&#x60;, &#x60;enabled&#x60; to &#x60;true&#x60;. Create is not idempotent: sending the same body twice creates two scheduled queries, so search by &#x60;label&#x60; first when retrying.  **Update** (with &#x60;id&#x60;): fields you omit keep their current value. Sending &#x60;query&#x60; switches the scheduled query to that inline OQL and clears its macro; sending &#x60;macro_id&#x60; does the reverse. &#x60;variables&#x60;, when sent, replaces the whole map (&#x60;{}&#x60; clears it).  **Task types and the columns the OQL must return:** - &#x60;create_custom_interval&#x60;: line id, bucket timestamp, then a boolean \&quot;is   breaching\&quot; (or a &#x60;metadata&#x60; JSON string) column; an optional   &#x60;interval_name&#x60; column overrides &#x60;default_value&#x60; per interval.   &#x60;default_value&#x60; names the interval otherwise. - &#x60;create_run_interval&#x60;: line id, bucket timestamp, boolean column; starts and   ends runs. - &#x60;create_custom_interval_bulk&#x60;: named columns &#x60;line_id&#x60;, &#x60;start&#x60;, &#x60;end&#x60;,   &#x60;interval_name&#x60;, and optionally &#x60;metadata&#x60;; writes many intervals per   execution.  &#x60;schedule&#x60; is a Go duration such as &#x60;10s&#x60;, &#x60;1m&#x60; or &#x60;1h&#x60;. &#x60;variables&#x60; are static &#x60;$name&#x60; substitutions applied before execution. The OQL is not validated here; lines it reads are authorized when it runs.  The interval type must belong to your organization (the built-in &#x60;RUN&#x60; type is allowed, and only with &#x60;create_run_interval&#x60;). A macro must be your organization&#39;s own or a global one. Requires an organization admin token. 
     * @param scheduledQuery  (required)
     * @return ApiResponse&lt;ScheduledQuery&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The scheduled query after set. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<ScheduledQuery> setScheduledQueryWithHttpInfo(@javax.annotation.Nonnull ScheduledQuery scheduledQuery) throws ApiException {
        okhttp3.Call localVarCall = setScheduledQueryValidateBeforeCall(scheduledQuery, null);
        Type localVarReturnType = new TypeToken<ScheduledQuery>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Create or update a scheduled OQL query (asynchronously)
     * **Create** (no &#x60;id&#x60;): &#x60;label&#x60;, &#x60;task_type&#x60;, and exactly one of &#x60;query&#x60; or &#x60;macro_id&#x60; are required. &#x60;interval_type&#x60; is required unless &#x60;task_type&#x60; is &#x60;create_run_interval&#x60;, where it defaults to the built-in &#x60;RUN&#x60; type. &#x60;schedule&#x60; defaults to &#x60;60s&#x60;, &#x60;enabled&#x60; to &#x60;true&#x60;. Create is not idempotent: sending the same body twice creates two scheduled queries, so search by &#x60;label&#x60; first when retrying.  **Update** (with &#x60;id&#x60;): fields you omit keep their current value. Sending &#x60;query&#x60; switches the scheduled query to that inline OQL and clears its macro; sending &#x60;macro_id&#x60; does the reverse. &#x60;variables&#x60;, when sent, replaces the whole map (&#x60;{}&#x60; clears it).  **Task types and the columns the OQL must return:** - &#x60;create_custom_interval&#x60;: line id, bucket timestamp, then a boolean \&quot;is   breaching\&quot; (or a &#x60;metadata&#x60; JSON string) column; an optional   &#x60;interval_name&#x60; column overrides &#x60;default_value&#x60; per interval.   &#x60;default_value&#x60; names the interval otherwise. - &#x60;create_run_interval&#x60;: line id, bucket timestamp, boolean column; starts and   ends runs. - &#x60;create_custom_interval_bulk&#x60;: named columns &#x60;line_id&#x60;, &#x60;start&#x60;, &#x60;end&#x60;,   &#x60;interval_name&#x60;, and optionally &#x60;metadata&#x60;; writes many intervals per   execution.  &#x60;schedule&#x60; is a Go duration such as &#x60;10s&#x60;, &#x60;1m&#x60; or &#x60;1h&#x60;. &#x60;variables&#x60; are static &#x60;$name&#x60; substitutions applied before execution. The OQL is not validated here; lines it reads are authorized when it runs.  The interval type must belong to your organization (the built-in &#x60;RUN&#x60; type is allowed, and only with &#x60;create_run_interval&#x60;). A macro must be your organization&#39;s own or a global one. Requires an organization admin token. 
     * @param scheduledQuery  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The scheduled query after set. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call setScheduledQueryAsync(@javax.annotation.Nonnull ScheduledQuery scheduledQuery, final ApiCallback<ScheduledQuery> _callback) throws ApiException {

        okhttp3.Call localVarCall = setScheduledQueryValidateBeforeCall(scheduledQuery, _callback);
        Type localVarReturnType = new TypeToken<ScheduledQuery>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
}
