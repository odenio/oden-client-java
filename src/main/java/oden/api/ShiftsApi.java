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


import oden.model.DeleteShiftGroup200Response;
import oden.model.DeleteShiftGroupRequest;
import oden.model.GenericError;
import oden.model.SearchLines400Response;
import oden.model.SearchLines409Response;
import oden.model.SearchLines500Response;
import oden.model.SearchShiftGroupsRequest;
import oden.model.ShiftGroup;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ShiftsApi {
    private ApiClient localVarApiClient;
    private int localHostIndex;
    private String localCustomBaseUrl;

    public ShiftsApi() {
        this(Configuration.getDefaultApiClient());
    }

    public ShiftsApi(ApiClient apiClient) {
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
     * Build call for deleteShiftGroup
     * @param deleteShiftGroupRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The shift group was deleted. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call deleteShiftGroupCall(@javax.annotation.Nonnull DeleteShiftGroupRequest deleteShiftGroupRequest, final ApiCallback _callback) throws ApiException {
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

        Object localVarPostBody = deleteShiftGroupRequest;

        // create path and map variables
        String localVarPath = "/v2/shift_group/delete";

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
    private okhttp3.Call deleteShiftGroupValidateBeforeCall(@javax.annotation.Nonnull DeleteShiftGroupRequest deleteShiftGroupRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'deleteShiftGroupRequest' is set
        if (deleteShiftGroupRequest == null) {
            throw new ApiException("Missing the required parameter 'deleteShiftGroupRequest' when calling deleteShiftGroup(Async)");
        }

        return deleteShiftGroupCall(deleteShiftGroupRequest, _callback);

    }

    /**
     * Delete a shift group and its shifts
     * Permanently deletes the shift group with &#x60;id&#x60;, together with its shifts. Its lines no longer have those shifts. Not reversible; find the id with &#x60;search_shift_groups&#x60;.  Requires an organization admin token and write access to the group&#39;s factory and lines. 
     * @param deleteShiftGroupRequest  (required)
     * @return DeleteShiftGroup200Response
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The shift group was deleted. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public DeleteShiftGroup200Response deleteShiftGroup(@javax.annotation.Nonnull DeleteShiftGroupRequest deleteShiftGroupRequest) throws ApiException {
        ApiResponse<DeleteShiftGroup200Response> localVarResp = deleteShiftGroupWithHttpInfo(deleteShiftGroupRequest);
        return localVarResp.getData();
    }

    /**
     * Delete a shift group and its shifts
     * Permanently deletes the shift group with &#x60;id&#x60;, together with its shifts. Its lines no longer have those shifts. Not reversible; find the id with &#x60;search_shift_groups&#x60;.  Requires an organization admin token and write access to the group&#39;s factory and lines. 
     * @param deleteShiftGroupRequest  (required)
     * @return ApiResponse&lt;DeleteShiftGroup200Response&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The shift group was deleted. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<DeleteShiftGroup200Response> deleteShiftGroupWithHttpInfo(@javax.annotation.Nonnull DeleteShiftGroupRequest deleteShiftGroupRequest) throws ApiException {
        okhttp3.Call localVarCall = deleteShiftGroupValidateBeforeCall(deleteShiftGroupRequest, null);
        Type localVarReturnType = new TypeToken<DeleteShiftGroup200Response>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Delete a shift group and its shifts (asynchronously)
     * Permanently deletes the shift group with &#x60;id&#x60;, together with its shifts. Its lines no longer have those shifts. Not reversible; find the id with &#x60;search_shift_groups&#x60;.  Requires an organization admin token and write access to the group&#39;s factory and lines. 
     * @param deleteShiftGroupRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The shift group was deleted. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call deleteShiftGroupAsync(@javax.annotation.Nonnull DeleteShiftGroupRequest deleteShiftGroupRequest, final ApiCallback<DeleteShiftGroup200Response> _callback) throws ApiException {

        okhttp3.Call localVarCall = deleteShiftGroupValidateBeforeCall(deleteShiftGroupRequest, _callback);
        Type localVarReturnType = new TypeToken<DeleteShiftGroup200Response>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for searchShiftGroups
     * @param searchShiftGroupsRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The matching shift groups, ordered by id. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call searchShiftGroupsCall(@javax.annotation.Nonnull SearchShiftGroupsRequest searchShiftGroupsRequest, final ApiCallback _callback) throws ApiException {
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

        Object localVarPostBody = searchShiftGroupsRequest;

        // create path and map variables
        String localVarPath = "/v2/shift_group/search";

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
    private okhttp3.Call searchShiftGroupsValidateBeforeCall(@javax.annotation.Nonnull SearchShiftGroupsRequest searchShiftGroupsRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'searchShiftGroupsRequest' is set
        if (searchShiftGroupsRequest == null) {
            throw new ApiException("Missing the required parameter 'searchShiftGroupsRequest' when calling searchShiftGroups(Async)");
        }

        return searchShiftGroupsCall(searchShiftGroupsRequest, _callback);

    }

    /**
     * Search shift groups by id, line, or factory
     * Returns shift groups with their lines and shifts. A shift group belongs to a factory, lists the lines it applies to and the ISO weekdays it covers (1 &#x3D; Monday through 7 &#x3D; Sunday), and contains shifts: named blocks of time with a start hour and minute and a length in minutes, in the factory&#39;s &#x60;timezone&#x60;.  Supply one of: - &#x60;id&#x60;: one shift group. - &#x60;line&#x60; (by &#x60;id&#x60;, or by &#x60;name&#x60; plus &#x60;factory&#x60;): the groups assigned   to that line. - &#x60;factory&#x60; (by &#x60;id&#x60; or &#x60;name&#x60;): every group in the factory, including   groups assigned to no lines.  &#x60;name&#x60; narrows the result to an exact group name. Returns an empty list when nothing matches (an unknown &#x60;id&#x60; is a 404).  Requires read access to the line, or to the factory. 
     * @param searchShiftGroupsRequest  (required)
     * @return List&lt;ShiftGroup&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The matching shift groups, ordered by id. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public List<ShiftGroup> searchShiftGroups(@javax.annotation.Nonnull SearchShiftGroupsRequest searchShiftGroupsRequest) throws ApiException {
        ApiResponse<List<ShiftGroup>> localVarResp = searchShiftGroupsWithHttpInfo(searchShiftGroupsRequest);
        return localVarResp.getData();
    }

    /**
     * Search shift groups by id, line, or factory
     * Returns shift groups with their lines and shifts. A shift group belongs to a factory, lists the lines it applies to and the ISO weekdays it covers (1 &#x3D; Monday through 7 &#x3D; Sunday), and contains shifts: named blocks of time with a start hour and minute and a length in minutes, in the factory&#39;s &#x60;timezone&#x60;.  Supply one of: - &#x60;id&#x60;: one shift group. - &#x60;line&#x60; (by &#x60;id&#x60;, or by &#x60;name&#x60; plus &#x60;factory&#x60;): the groups assigned   to that line. - &#x60;factory&#x60; (by &#x60;id&#x60; or &#x60;name&#x60;): every group in the factory, including   groups assigned to no lines.  &#x60;name&#x60; narrows the result to an exact group name. Returns an empty list when nothing matches (an unknown &#x60;id&#x60; is a 404).  Requires read access to the line, or to the factory. 
     * @param searchShiftGroupsRequest  (required)
     * @return ApiResponse&lt;List&lt;ShiftGroup&gt;&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The matching shift groups, ordered by id. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<List<ShiftGroup>> searchShiftGroupsWithHttpInfo(@javax.annotation.Nonnull SearchShiftGroupsRequest searchShiftGroupsRequest) throws ApiException {
        okhttp3.Call localVarCall = searchShiftGroupsValidateBeforeCall(searchShiftGroupsRequest, null);
        Type localVarReturnType = new TypeToken<List<ShiftGroup>>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Search shift groups by id, line, or factory (asynchronously)
     * Returns shift groups with their lines and shifts. A shift group belongs to a factory, lists the lines it applies to and the ISO weekdays it covers (1 &#x3D; Monday through 7 &#x3D; Sunday), and contains shifts: named blocks of time with a start hour and minute and a length in minutes, in the factory&#39;s &#x60;timezone&#x60;.  Supply one of: - &#x60;id&#x60;: one shift group. - &#x60;line&#x60; (by &#x60;id&#x60;, or by &#x60;name&#x60; plus &#x60;factory&#x60;): the groups assigned   to that line. - &#x60;factory&#x60; (by &#x60;id&#x60; or &#x60;name&#x60;): every group in the factory, including   groups assigned to no lines.  &#x60;name&#x60; narrows the result to an exact group name. Returns an empty list when nothing matches (an unknown &#x60;id&#x60; is a 404).  Requires read access to the line, or to the factory. 
     * @param searchShiftGroupsRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The matching shift groups, ordered by id. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call searchShiftGroupsAsync(@javax.annotation.Nonnull SearchShiftGroupsRequest searchShiftGroupsRequest, final ApiCallback<List<ShiftGroup>> _callback) throws ApiException {

        okhttp3.Call localVarCall = searchShiftGroupsValidateBeforeCall(searchShiftGroupsRequest, _callback);
        Type localVarReturnType = new TypeToken<List<ShiftGroup>>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for setShiftGroup
     * @param shiftGroup  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The shift group after set. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call setShiftGroupCall(@javax.annotation.Nonnull ShiftGroup shiftGroup, final ApiCallback _callback) throws ApiException {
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

        Object localVarPostBody = shiftGroup;

        // create path and map variables
        String localVarPath = "/v2/shift_group/set";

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
    private okhttp3.Call setShiftGroupValidateBeforeCall(@javax.annotation.Nonnull ShiftGroup shiftGroup, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'shiftGroup' is set
        if (shiftGroup == null) {
            throw new ApiException("Missing the required parameter 'shiftGroup' when calling setShiftGroup(Async)");
        }

        return setShiftGroupCall(shiftGroup, _callback);

    }

    /**
     * Create or update a shift group, its lines, and its shifts
     * Creates or updates a shift group in a factory, including the lines it applies to and the shifts it contains. Omitted fields keep their current value.  **Which group**: with &#x60;id&#x60;, that group is updated; &#x60;factory&#x60; may be omitted, and if given must be the group&#39;s factory (a group cannot be moved). Without &#x60;id&#x60;, &#x60;factory&#x60; is required and the group is found by &#x60;name&#x60; in that factory: if one exists it is updated, otherwise a new group is created, which needs &#x60;name&#x60; and &#x60;days&#x60;. Repeating a create is therefore safe.  **lines**: when given, replaces the group&#39;s lines (an empty list removes them all). Each entry is a line of the group&#39;s factory, by &#x60;id&#x60; or &#x60;name&#x60;; other line fields are ignored.  **shifts**: when given, is the group&#39;s complete list of shifts. An entry with &#x60;id&#x60;, or with the &#x60;name&#x60; of an existing shift of the group, updates that shift (its omitted fields are kept); any other entry creates a shift and needs &#x60;name&#x60;, &#x60;start_hour&#x60; and &#x60;length_minutes&#x60;. Existing shifts not in the list are deleted, so &#x60;[]&#x60; removes them all. Shift names must be unique within the group and at most one shift may be &#x60;first_shift&#x60;.  &#x60;days&#x60; are ISO weekdays, 1 &#x3D; Monday through 7 &#x3D; Sunday. A line can belong to at most one &#x60;primary&#x60; group, so a primary group cannot take a line that is already in another primary group (400).  Renaming a group onto the name of another group in the same factory is a 409.  Requires an organization admin token and write access to the factory and to every line the group applies to before or after the change. 
     * @param shiftGroup  (required)
     * @return ShiftGroup
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The shift group after set. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ShiftGroup setShiftGroup(@javax.annotation.Nonnull ShiftGroup shiftGroup) throws ApiException {
        ApiResponse<ShiftGroup> localVarResp = setShiftGroupWithHttpInfo(shiftGroup);
        return localVarResp.getData();
    }

    /**
     * Create or update a shift group, its lines, and its shifts
     * Creates or updates a shift group in a factory, including the lines it applies to and the shifts it contains. Omitted fields keep their current value.  **Which group**: with &#x60;id&#x60;, that group is updated; &#x60;factory&#x60; may be omitted, and if given must be the group&#39;s factory (a group cannot be moved). Without &#x60;id&#x60;, &#x60;factory&#x60; is required and the group is found by &#x60;name&#x60; in that factory: if one exists it is updated, otherwise a new group is created, which needs &#x60;name&#x60; and &#x60;days&#x60;. Repeating a create is therefore safe.  **lines**: when given, replaces the group&#39;s lines (an empty list removes them all). Each entry is a line of the group&#39;s factory, by &#x60;id&#x60; or &#x60;name&#x60;; other line fields are ignored.  **shifts**: when given, is the group&#39;s complete list of shifts. An entry with &#x60;id&#x60;, or with the &#x60;name&#x60; of an existing shift of the group, updates that shift (its omitted fields are kept); any other entry creates a shift and needs &#x60;name&#x60;, &#x60;start_hour&#x60; and &#x60;length_minutes&#x60;. Existing shifts not in the list are deleted, so &#x60;[]&#x60; removes them all. Shift names must be unique within the group and at most one shift may be &#x60;first_shift&#x60;.  &#x60;days&#x60; are ISO weekdays, 1 &#x3D; Monday through 7 &#x3D; Sunday. A line can belong to at most one &#x60;primary&#x60; group, so a primary group cannot take a line that is already in another primary group (400).  Renaming a group onto the name of another group in the same factory is a 409.  Requires an organization admin token and write access to the factory and to every line the group applies to before or after the change. 
     * @param shiftGroup  (required)
     * @return ApiResponse&lt;ShiftGroup&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The shift group after set. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<ShiftGroup> setShiftGroupWithHttpInfo(@javax.annotation.Nonnull ShiftGroup shiftGroup) throws ApiException {
        okhttp3.Call localVarCall = setShiftGroupValidateBeforeCall(shiftGroup, null);
        Type localVarReturnType = new TypeToken<ShiftGroup>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Create or update a shift group, its lines, and its shifts (asynchronously)
     * Creates or updates a shift group in a factory, including the lines it applies to and the shifts it contains. Omitted fields keep their current value.  **Which group**: with &#x60;id&#x60;, that group is updated; &#x60;factory&#x60; may be omitted, and if given must be the group&#39;s factory (a group cannot be moved). Without &#x60;id&#x60;, &#x60;factory&#x60; is required and the group is found by &#x60;name&#x60; in that factory: if one exists it is updated, otherwise a new group is created, which needs &#x60;name&#x60; and &#x60;days&#x60;. Repeating a create is therefore safe.  **lines**: when given, replaces the group&#39;s lines (an empty list removes them all). Each entry is a line of the group&#39;s factory, by &#x60;id&#x60; or &#x60;name&#x60;; other line fields are ignored.  **shifts**: when given, is the group&#39;s complete list of shifts. An entry with &#x60;id&#x60;, or with the &#x60;name&#x60; of an existing shift of the group, updates that shift (its omitted fields are kept); any other entry creates a shift and needs &#x60;name&#x60;, &#x60;start_hour&#x60; and &#x60;length_minutes&#x60;. Existing shifts not in the list are deleted, so &#x60;[]&#x60; removes them all. Shift names must be unique within the group and at most one shift may be &#x60;first_shift&#x60;.  &#x60;days&#x60; are ISO weekdays, 1 &#x3D; Monday through 7 &#x3D; Sunday. A line can belong to at most one &#x60;primary&#x60; group, so a primary group cannot take a line that is already in another primary group (400).  Renaming a group onto the name of another group in the same factory is a 409.  Requires an organization admin token and write access to the factory and to every line the group applies to before or after the change. 
     * @param shiftGroup  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The shift group after set. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call setShiftGroupAsync(@javax.annotation.Nonnull ShiftGroup shiftGroup, final ApiCallback<ShiftGroup> _callback) throws ApiException {

        okhttp3.Call localVarCall = setShiftGroupValidateBeforeCall(shiftGroup, _callback);
        Type localVarReturnType = new TypeToken<ShiftGroup>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
}
