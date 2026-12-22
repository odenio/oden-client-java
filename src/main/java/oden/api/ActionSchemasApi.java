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


import oden.model.ActionSchema;
import oden.model.ActionSchemaRevision;
import oden.model.GenericError;
import oden.model.RestoreActionSchemaRevisionRequest;
import oden.model.SearchLines400Response;
import oden.model.SearchLines500Response;
import oden.model.SearchOqlMacroRevisionsRequest;
import oden.model.SearchUnmappedTagsRequestDevicesInner;
import oden.model.SetActionSchemaRequest;
import oden.model.SetCalculatedMetricRequestMachine;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ActionSchemasApi {
    private ApiClient localVarApiClient;
    private int localHostIndex;
    private String localCustomBaseUrl;

    public ActionSchemasApi() {
        this(Configuration.getDefaultApiClient());
    }

    public ActionSchemasApi(ApiClient apiClient) {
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
     * Build call for deleteActionSchema
     * @param searchUnmappedTagsRequestDevicesInner  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The action schema as it was before deletion. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call deleteActionSchemaCall(@javax.annotation.Nonnull SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner, final ApiCallback _callback) throws ApiException {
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
        String localVarPath = "/v2/action_schema/delete";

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
    private okhttp3.Call deleteActionSchemaValidateBeforeCall(@javax.annotation.Nonnull SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'searchUnmappedTagsRequestDevicesInner' is set
        if (searchUnmappedTagsRequestDevicesInner == null) {
            throw new ApiException("Missing the required parameter 'searchUnmappedTagsRequestDevicesInner' when calling deleteActionSchema(Async)");
        }

        return deleteActionSchemaCall(searchUnmappedTagsRequestDevicesInner, _callback);

    }

    /**
     * Delete an action schema
     * Deletes an action schema by &#x60;id&#x60; (required) and returns it as it was before deletion. Page Builder buttons that reference it stop working; nothing checks for them first. The revision history is kept and &#x60;search_action_schema_revisions&#x60; still lists it. Deleting an already deleted schema, or another organization&#39;s schema, is a 404.  Requires an organization admin token. 
     * @param searchUnmappedTagsRequestDevicesInner  (required)
     * @return ActionSchema
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The action schema as it was before deletion. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ActionSchema deleteActionSchema(@javax.annotation.Nonnull SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner) throws ApiException {
        ApiResponse<ActionSchema> localVarResp = deleteActionSchemaWithHttpInfo(searchUnmappedTagsRequestDevicesInner);
        return localVarResp.getData();
    }

    /**
     * Delete an action schema
     * Deletes an action schema by &#x60;id&#x60; (required) and returns it as it was before deletion. Page Builder buttons that reference it stop working; nothing checks for them first. The revision history is kept and &#x60;search_action_schema_revisions&#x60; still lists it. Deleting an already deleted schema, or another organization&#39;s schema, is a 404.  Requires an organization admin token. 
     * @param searchUnmappedTagsRequestDevicesInner  (required)
     * @return ApiResponse&lt;ActionSchema&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The action schema as it was before deletion. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<ActionSchema> deleteActionSchemaWithHttpInfo(@javax.annotation.Nonnull SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner) throws ApiException {
        okhttp3.Call localVarCall = deleteActionSchemaValidateBeforeCall(searchUnmappedTagsRequestDevicesInner, null);
        Type localVarReturnType = new TypeToken<ActionSchema>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Delete an action schema (asynchronously)
     * Deletes an action schema by &#x60;id&#x60; (required) and returns it as it was before deletion. Page Builder buttons that reference it stop working; nothing checks for them first. The revision history is kept and &#x60;search_action_schema_revisions&#x60; still lists it. Deleting an already deleted schema, or another organization&#39;s schema, is a 404.  Requires an organization admin token. 
     * @param searchUnmappedTagsRequestDevicesInner  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The action schema as it was before deletion. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call deleteActionSchemaAsync(@javax.annotation.Nonnull SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner, final ApiCallback<ActionSchema> _callback) throws ApiException {

        okhttp3.Call localVarCall = deleteActionSchemaValidateBeforeCall(searchUnmappedTagsRequestDevicesInner, _callback);
        Type localVarReturnType = new TypeToken<ActionSchema>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for restoreActionSchemaRevision
     * @param restoreActionSchemaRevisionRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The action schema after the restore. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call restoreActionSchemaRevisionCall(@javax.annotation.Nonnull RestoreActionSchemaRevisionRequest restoreActionSchemaRevisionRequest, final ApiCallback _callback) throws ApiException {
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

        Object localVarPostBody = restoreActionSchemaRevisionRequest;

        // create path and map variables
        String localVarPath = "/v2/action_schema_revision/restore";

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
    private okhttp3.Call restoreActionSchemaRevisionValidateBeforeCall(@javax.annotation.Nonnull RestoreActionSchemaRevisionRequest restoreActionSchemaRevisionRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'restoreActionSchemaRevisionRequest' is set
        if (restoreActionSchemaRevisionRequest == null) {
            throw new ApiException("Missing the required parameter 'restoreActionSchemaRevisionRequest' when calling restoreActionSchemaRevision(Async)");
        }

        return restoreActionSchemaRevisionCall(restoreActionSchemaRevisionRequest, _callback);

    }

    /**
     * Restore an action schema to an earlier revision
     * Writes the &#x60;name&#x60;, &#x60;inputs&#x60;, &#x60;form_schema&#x60;, &#x60;ui_schema&#x60; and &#x60;write_template&#x60; of revision &#x60;revision&#x60; of schema &#x60;id&#x60; as a new revision, and returns the schema after the restore. Earlier revisions are untouched, so a restore can itself be undone. Both &#x60;id&#x60; and &#x60;revision&#x60; are required.  A deleted schema cannot be restored (400); create a new one with &#x60;set_action_schema&#x60; from the revision&#39;s content instead. If the restored &#x60;name&#x60; is now used by another schema of your organization, the restore is a 409.  Requires an organization admin token. Another organization&#39;s schema, or a revision that does not exist, is a 404. 
     * @param restoreActionSchemaRevisionRequest  (required)
     * @return ActionSchema
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The action schema after the restore. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ActionSchema restoreActionSchemaRevision(@javax.annotation.Nonnull RestoreActionSchemaRevisionRequest restoreActionSchemaRevisionRequest) throws ApiException {
        ApiResponse<ActionSchema> localVarResp = restoreActionSchemaRevisionWithHttpInfo(restoreActionSchemaRevisionRequest);
        return localVarResp.getData();
    }

    /**
     * Restore an action schema to an earlier revision
     * Writes the &#x60;name&#x60;, &#x60;inputs&#x60;, &#x60;form_schema&#x60;, &#x60;ui_schema&#x60; and &#x60;write_template&#x60; of revision &#x60;revision&#x60; of schema &#x60;id&#x60; as a new revision, and returns the schema after the restore. Earlier revisions are untouched, so a restore can itself be undone. Both &#x60;id&#x60; and &#x60;revision&#x60; are required.  A deleted schema cannot be restored (400); create a new one with &#x60;set_action_schema&#x60; from the revision&#39;s content instead. If the restored &#x60;name&#x60; is now used by another schema of your organization, the restore is a 409.  Requires an organization admin token. Another organization&#39;s schema, or a revision that does not exist, is a 404. 
     * @param restoreActionSchemaRevisionRequest  (required)
     * @return ApiResponse&lt;ActionSchema&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The action schema after the restore. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<ActionSchema> restoreActionSchemaRevisionWithHttpInfo(@javax.annotation.Nonnull RestoreActionSchemaRevisionRequest restoreActionSchemaRevisionRequest) throws ApiException {
        okhttp3.Call localVarCall = restoreActionSchemaRevisionValidateBeforeCall(restoreActionSchemaRevisionRequest, null);
        Type localVarReturnType = new TypeToken<ActionSchema>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Restore an action schema to an earlier revision (asynchronously)
     * Writes the &#x60;name&#x60;, &#x60;inputs&#x60;, &#x60;form_schema&#x60;, &#x60;ui_schema&#x60; and &#x60;write_template&#x60; of revision &#x60;revision&#x60; of schema &#x60;id&#x60; as a new revision, and returns the schema after the restore. Earlier revisions are untouched, so a restore can itself be undone. Both &#x60;id&#x60; and &#x60;revision&#x60; are required.  A deleted schema cannot be restored (400); create a new one with &#x60;set_action_schema&#x60; from the revision&#39;s content instead. If the restored &#x60;name&#x60; is now used by another schema of your organization, the restore is a 409.  Requires an organization admin token. Another organization&#39;s schema, or a revision that does not exist, is a 404. 
     * @param restoreActionSchemaRevisionRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The action schema after the restore. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call restoreActionSchemaRevisionAsync(@javax.annotation.Nonnull RestoreActionSchemaRevisionRequest restoreActionSchemaRevisionRequest, final ApiCallback<ActionSchema> _callback) throws ApiException {

        okhttp3.Call localVarCall = restoreActionSchemaRevisionValidateBeforeCall(restoreActionSchemaRevisionRequest, _callback);
        Type localVarReturnType = new TypeToken<ActionSchema>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for searchActionSchemaRevisions
     * @param searchOqlMacroRevisionsRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The schema&#39;s revisions, newest first. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call searchActionSchemaRevisionsCall(@javax.annotation.Nonnull SearchOqlMacroRevisionsRequest searchOqlMacroRevisionsRequest, final ApiCallback _callback) throws ApiException {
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

        Object localVarPostBody = searchOqlMacroRevisionsRequest;

        // create path and map variables
        String localVarPath = "/v2/action_schema_revision/search";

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
    private okhttp3.Call searchActionSchemaRevisionsValidateBeforeCall(@javax.annotation.Nonnull SearchOqlMacroRevisionsRequest searchOqlMacroRevisionsRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'searchOqlMacroRevisionsRequest' is set
        if (searchOqlMacroRevisionsRequest == null) {
            throw new ApiException("Missing the required parameter 'searchOqlMacroRevisionsRequest' when calling searchActionSchemaRevisions(Async)");
        }

        return searchActionSchemaRevisionsCall(searchOqlMacroRevisionsRequest, _callback);

    }

    /**
     * List an action schema&#39;s revisions
     * Returns the revision history of one action schema (&#x60;id&#x60; required), newest first, including deleted schemas. Each revision carries the schema&#39;s full content at that point, when it was in effect (&#x60;valid_from&#x60;/&#x60;valid_to&#x60;; &#x60;valid_to&#x60; is absent on the current revision) and who wrote it. When the newest revision has a &#x60;valid_to&#x60;, the schema has been deleted. Revisions are numbered from 0. &#x60;limit&#x60; caps how many are returned (default 20, maximum 200).  Use a &#x60;revision&#x60; number with &#x60;restore_action_schema_revision&#x60; to roll back.  Any user of the organization may list revisions; another organization&#39;s schema is a 404. 
     * @param searchOqlMacroRevisionsRequest  (required)
     * @return List&lt;ActionSchemaRevision&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The schema&#39;s revisions, newest first. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public List<ActionSchemaRevision> searchActionSchemaRevisions(@javax.annotation.Nonnull SearchOqlMacroRevisionsRequest searchOqlMacroRevisionsRequest) throws ApiException {
        ApiResponse<List<ActionSchemaRevision>> localVarResp = searchActionSchemaRevisionsWithHttpInfo(searchOqlMacroRevisionsRequest);
        return localVarResp.getData();
    }

    /**
     * List an action schema&#39;s revisions
     * Returns the revision history of one action schema (&#x60;id&#x60; required), newest first, including deleted schemas. Each revision carries the schema&#39;s full content at that point, when it was in effect (&#x60;valid_from&#x60;/&#x60;valid_to&#x60;; &#x60;valid_to&#x60; is absent on the current revision) and who wrote it. When the newest revision has a &#x60;valid_to&#x60;, the schema has been deleted. Revisions are numbered from 0. &#x60;limit&#x60; caps how many are returned (default 20, maximum 200).  Use a &#x60;revision&#x60; number with &#x60;restore_action_schema_revision&#x60; to roll back.  Any user of the organization may list revisions; another organization&#39;s schema is a 404. 
     * @param searchOqlMacroRevisionsRequest  (required)
     * @return ApiResponse&lt;List&lt;ActionSchemaRevision&gt;&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The schema&#39;s revisions, newest first. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<List<ActionSchemaRevision>> searchActionSchemaRevisionsWithHttpInfo(@javax.annotation.Nonnull SearchOqlMacroRevisionsRequest searchOqlMacroRevisionsRequest) throws ApiException {
        okhttp3.Call localVarCall = searchActionSchemaRevisionsValidateBeforeCall(searchOqlMacroRevisionsRequest, null);
        Type localVarReturnType = new TypeToken<List<ActionSchemaRevision>>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * List an action schema&#39;s revisions (asynchronously)
     * Returns the revision history of one action schema (&#x60;id&#x60; required), newest first, including deleted schemas. Each revision carries the schema&#39;s full content at that point, when it was in effect (&#x60;valid_from&#x60;/&#x60;valid_to&#x60;; &#x60;valid_to&#x60; is absent on the current revision) and who wrote it. When the newest revision has a &#x60;valid_to&#x60;, the schema has been deleted. Revisions are numbered from 0. &#x60;limit&#x60; caps how many are returned (default 20, maximum 200).  Use a &#x60;revision&#x60; number with &#x60;restore_action_schema_revision&#x60; to roll back.  Any user of the organization may list revisions; another organization&#39;s schema is a 404. 
     * @param searchOqlMacroRevisionsRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The schema&#39;s revisions, newest first. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call searchActionSchemaRevisionsAsync(@javax.annotation.Nonnull SearchOqlMacroRevisionsRequest searchOqlMacroRevisionsRequest, final ApiCallback<List<ActionSchemaRevision>> _callback) throws ApiException {

        okhttp3.Call localVarCall = searchActionSchemaRevisionsValidateBeforeCall(searchOqlMacroRevisionsRequest, _callback);
        Type localVarReturnType = new TypeToken<List<ActionSchemaRevision>>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for searchActionSchemas
     * @param setCalculatedMetricRequestMachine  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The matching action schemas. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call searchActionSchemasCall(@javax.annotation.Nonnull SetCalculatedMetricRequestMachine setCalculatedMetricRequestMachine, final ApiCallback _callback) throws ApiException {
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

        Object localVarPostBody = setCalculatedMetricRequestMachine;

        // create path and map variables
        String localVarPath = "/v2/action_schema/search";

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
    private okhttp3.Call searchActionSchemasValidateBeforeCall(@javax.annotation.Nonnull SetCalculatedMetricRequestMachine setCalculatedMetricRequestMachine, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'setCalculatedMetricRequestMachine' is set
        if (setCalculatedMetricRequestMachine == null) {
            throw new ApiException("Missing the required parameter 'setCalculatedMetricRequestMachine' when calling searchActionSchemas(Async)");
        }

        return searchActionSchemasCall(setCalculatedMetricRequestMachine, _callback);

    }

    /**
     * Search action schemas
     * Lists your organization&#39;s action schemas. Filter by exact &#x60;id&#x60; or exact &#x60;name&#x60;; omit both to list every schema. Filters combine with AND. No match returns an empty list. Results are sorted by name.  An action schema defines the form an operator fills in from a Page Builder &#x60;button&#x60; component (which references it as &#x60;actionSchemaId&#x60;) and what the submission writes: - &#x60;inputs&#x60;: runtime context the schema needs, an object mapping a key to   &#x60;{\&quot;type\&quot;: \&quot;string\&quot; | \&quot;number\&quot; | \&quot;options\&quot;, \&quot;required\&quot;: &lt;bool&gt;}&#x60;. - &#x60;form_schema&#x60;: a JSON Schema (draft-07) for the form fields. A field can   take its choices from an input with &#x60;\&quot;x-options\&quot;: \&quot;{{inputs.&lt;key&gt;}}\&quot;&#x60;. - &#x60;ui_schema&#x60;: a react-jsonschema-form UI schema for those fields. - &#x60;write_template&#x60;: what a submission writes, with &#x60;{{formData.&lt;field&gt;}}&#x60;   and &#x60;{{now}}&#x60; expressions. &#x60;{}&#x60; is \&quot;spread mode\&quot;: all form data is   written under the schema&#39;s &#x60;name&#x60; with a &#x60;Responded At&#x60; timestamp.  Any user of the organization may search. 
     * @param setCalculatedMetricRequestMachine  (required)
     * @return List&lt;ActionSchema&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The matching action schemas. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public List<ActionSchema> searchActionSchemas(@javax.annotation.Nonnull SetCalculatedMetricRequestMachine setCalculatedMetricRequestMachine) throws ApiException {
        ApiResponse<List<ActionSchema>> localVarResp = searchActionSchemasWithHttpInfo(setCalculatedMetricRequestMachine);
        return localVarResp.getData();
    }

    /**
     * Search action schemas
     * Lists your organization&#39;s action schemas. Filter by exact &#x60;id&#x60; or exact &#x60;name&#x60;; omit both to list every schema. Filters combine with AND. No match returns an empty list. Results are sorted by name.  An action schema defines the form an operator fills in from a Page Builder &#x60;button&#x60; component (which references it as &#x60;actionSchemaId&#x60;) and what the submission writes: - &#x60;inputs&#x60;: runtime context the schema needs, an object mapping a key to   &#x60;{\&quot;type\&quot;: \&quot;string\&quot; | \&quot;number\&quot; | \&quot;options\&quot;, \&quot;required\&quot;: &lt;bool&gt;}&#x60;. - &#x60;form_schema&#x60;: a JSON Schema (draft-07) for the form fields. A field can   take its choices from an input with &#x60;\&quot;x-options\&quot;: \&quot;{{inputs.&lt;key&gt;}}\&quot;&#x60;. - &#x60;ui_schema&#x60;: a react-jsonschema-form UI schema for those fields. - &#x60;write_template&#x60;: what a submission writes, with &#x60;{{formData.&lt;field&gt;}}&#x60;   and &#x60;{{now}}&#x60; expressions. &#x60;{}&#x60; is \&quot;spread mode\&quot;: all form data is   written under the schema&#39;s &#x60;name&#x60; with a &#x60;Responded At&#x60; timestamp.  Any user of the organization may search. 
     * @param setCalculatedMetricRequestMachine  (required)
     * @return ApiResponse&lt;List&lt;ActionSchema&gt;&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The matching action schemas. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<List<ActionSchema>> searchActionSchemasWithHttpInfo(@javax.annotation.Nonnull SetCalculatedMetricRequestMachine setCalculatedMetricRequestMachine) throws ApiException {
        okhttp3.Call localVarCall = searchActionSchemasValidateBeforeCall(setCalculatedMetricRequestMachine, null);
        Type localVarReturnType = new TypeToken<List<ActionSchema>>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Search action schemas (asynchronously)
     * Lists your organization&#39;s action schemas. Filter by exact &#x60;id&#x60; or exact &#x60;name&#x60;; omit both to list every schema. Filters combine with AND. No match returns an empty list. Results are sorted by name.  An action schema defines the form an operator fills in from a Page Builder &#x60;button&#x60; component (which references it as &#x60;actionSchemaId&#x60;) and what the submission writes: - &#x60;inputs&#x60;: runtime context the schema needs, an object mapping a key to   &#x60;{\&quot;type\&quot;: \&quot;string\&quot; | \&quot;number\&quot; | \&quot;options\&quot;, \&quot;required\&quot;: &lt;bool&gt;}&#x60;. - &#x60;form_schema&#x60;: a JSON Schema (draft-07) for the form fields. A field can   take its choices from an input with &#x60;\&quot;x-options\&quot;: \&quot;{{inputs.&lt;key&gt;}}\&quot;&#x60;. - &#x60;ui_schema&#x60;: a react-jsonschema-form UI schema for those fields. - &#x60;write_template&#x60;: what a submission writes, with &#x60;{{formData.&lt;field&gt;}}&#x60;   and &#x60;{{now}}&#x60; expressions. &#x60;{}&#x60; is \&quot;spread mode\&quot;: all form data is   written under the schema&#39;s &#x60;name&#x60; with a &#x60;Responded At&#x60; timestamp.  Any user of the organization may search. 
     * @param setCalculatedMetricRequestMachine  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The matching action schemas. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call searchActionSchemasAsync(@javax.annotation.Nonnull SetCalculatedMetricRequestMachine setCalculatedMetricRequestMachine, final ApiCallback<List<ActionSchema>> _callback) throws ApiException {

        okhttp3.Call localVarCall = searchActionSchemasValidateBeforeCall(setCalculatedMetricRequestMachine, _callback);
        Type localVarReturnType = new TypeToken<List<ActionSchema>>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for setActionSchema
     * @param setActionSchemaRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The action schema after set. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call setActionSchemaCall(@javax.annotation.Nonnull SetActionSchemaRequest setActionSchemaRequest, final ApiCallback _callback) throws ApiException {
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

        Object localVarPostBody = setActionSchemaRequest;

        // create path and map variables
        String localVarPath = "/v2/action_schema/set";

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
    private okhttp3.Call setActionSchemaValidateBeforeCall(@javax.annotation.Nonnull SetActionSchemaRequest setActionSchemaRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'setActionSchemaRequest' is set
        if (setActionSchemaRequest == null) {
            throw new ApiException("Missing the required parameter 'setActionSchemaRequest' when calling setActionSchema(Async)");
        }

        return setActionSchemaCall(setActionSchemaRequest, _callback);

    }

    /**
     * Create or update an action schema
     * **Create** (no &#x60;id&#x60;): &#x60;name&#x60; is required; &#x60;inputs&#x60;, &#x60;form_schema&#x60;, &#x60;ui_schema&#x60; and &#x60;write_template&#x60; default to &#x60;{}&#x60;. The schema is created in your organization. A name already used by another of your organization&#39;s schemas is a 409; update that schema by &#x60;id&#x60; instead. Create is not idempotent: repeating it after a success returns 409.  **Update** (with &#x60;id&#x60;): fields you omit (or send as &#x60;null&#x60;) keep their current value; send &#x60;{}&#x60; to clear one. Every update writes a new revision (see &#x60;search_action_schema_revisions&#x60;). Pass &#x60;expected_revision&#x60; (the &#x60;revision&#x60; from &#x60;search_action_schemas&#x60;) to fail with a 409 instead of overwriting a change someone else made since you read it. Another organization&#39;s schema, and a deleted one, is a 404.  &#x60;inputs&#x60;, &#x60;form_schema&#x60;, &#x60;ui_schema&#x60; and &#x60;write_template&#x60; must each be a JSON object (a string holding a JSON object is also accepted). Each value of &#x60;inputs&#x60; must be &#x60;{\&quot;type\&quot;: \&quot;string\&quot; | \&quot;number\&quot; | \&quot;options\&quot;, \&quot;required\&quot;: true | false}&#x60;. Template expressions are not checked. See &#x60;search_action_schemas&#x60; for what each field means.  Requires an organization admin token. 
     * @param setActionSchemaRequest  (required)
     * @return ActionSchema
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The action schema after set. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ActionSchema setActionSchema(@javax.annotation.Nonnull SetActionSchemaRequest setActionSchemaRequest) throws ApiException {
        ApiResponse<ActionSchema> localVarResp = setActionSchemaWithHttpInfo(setActionSchemaRequest);
        return localVarResp.getData();
    }

    /**
     * Create or update an action schema
     * **Create** (no &#x60;id&#x60;): &#x60;name&#x60; is required; &#x60;inputs&#x60;, &#x60;form_schema&#x60;, &#x60;ui_schema&#x60; and &#x60;write_template&#x60; default to &#x60;{}&#x60;. The schema is created in your organization. A name already used by another of your organization&#39;s schemas is a 409; update that schema by &#x60;id&#x60; instead. Create is not idempotent: repeating it after a success returns 409.  **Update** (with &#x60;id&#x60;): fields you omit (or send as &#x60;null&#x60;) keep their current value; send &#x60;{}&#x60; to clear one. Every update writes a new revision (see &#x60;search_action_schema_revisions&#x60;). Pass &#x60;expected_revision&#x60; (the &#x60;revision&#x60; from &#x60;search_action_schemas&#x60;) to fail with a 409 instead of overwriting a change someone else made since you read it. Another organization&#39;s schema, and a deleted one, is a 404.  &#x60;inputs&#x60;, &#x60;form_schema&#x60;, &#x60;ui_schema&#x60; and &#x60;write_template&#x60; must each be a JSON object (a string holding a JSON object is also accepted). Each value of &#x60;inputs&#x60; must be &#x60;{\&quot;type\&quot;: \&quot;string\&quot; | \&quot;number\&quot; | \&quot;options\&quot;, \&quot;required\&quot;: true | false}&#x60;. Template expressions are not checked. See &#x60;search_action_schemas&#x60; for what each field means.  Requires an organization admin token. 
     * @param setActionSchemaRequest  (required)
     * @return ApiResponse&lt;ActionSchema&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The action schema after set. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<ActionSchema> setActionSchemaWithHttpInfo(@javax.annotation.Nonnull SetActionSchemaRequest setActionSchemaRequest) throws ApiException {
        okhttp3.Call localVarCall = setActionSchemaValidateBeforeCall(setActionSchemaRequest, null);
        Type localVarReturnType = new TypeToken<ActionSchema>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Create or update an action schema (asynchronously)
     * **Create** (no &#x60;id&#x60;): &#x60;name&#x60; is required; &#x60;inputs&#x60;, &#x60;form_schema&#x60;, &#x60;ui_schema&#x60; and &#x60;write_template&#x60; default to &#x60;{}&#x60;. The schema is created in your organization. A name already used by another of your organization&#39;s schemas is a 409; update that schema by &#x60;id&#x60; instead. Create is not idempotent: repeating it after a success returns 409.  **Update** (with &#x60;id&#x60;): fields you omit (or send as &#x60;null&#x60;) keep their current value; send &#x60;{}&#x60; to clear one. Every update writes a new revision (see &#x60;search_action_schema_revisions&#x60;). Pass &#x60;expected_revision&#x60; (the &#x60;revision&#x60; from &#x60;search_action_schemas&#x60;) to fail with a 409 instead of overwriting a change someone else made since you read it. Another organization&#39;s schema, and a deleted one, is a 404.  &#x60;inputs&#x60;, &#x60;form_schema&#x60;, &#x60;ui_schema&#x60; and &#x60;write_template&#x60; must each be a JSON object (a string holding a JSON object is also accepted). Each value of &#x60;inputs&#x60; must be &#x60;{\&quot;type\&quot;: \&quot;string\&quot; | \&quot;number\&quot; | \&quot;options\&quot;, \&quot;required\&quot;: true | false}&#x60;. Template expressions are not checked. See &#x60;search_action_schemas&#x60; for what each field means.  Requires an organization admin token. 
     * @param setActionSchemaRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The action schema after set. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call setActionSchemaAsync(@javax.annotation.Nonnull SetActionSchemaRequest setActionSchemaRequest, final ApiCallback<ActionSchema> _callback) throws ApiException {

        okhttp3.Call localVarCall = setActionSchemaValidateBeforeCall(setActionSchemaRequest, _callback);
        Type localVarReturnType = new TypeToken<ActionSchema>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
}
