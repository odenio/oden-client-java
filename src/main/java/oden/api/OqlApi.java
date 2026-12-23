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
import oden.model.OQLMacro;
import oden.model.OQLMacroRevision;
import oden.model.OQLQuery;
import oden.model.RestoreOqlMacroRevisionRequest;
import oden.model.SearchLines400Response;
import oden.model.SearchLines409Response;
import oden.model.SearchLines500Response;
import oden.model.SearchOqlMacroRevisionsRequest;
import oden.model.SearchOqlMacrosRequest;
import oden.model.SearchUnmappedTagsRequestDevicesInner;
import oden.model.SetOqlMacroRequest;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OqlApi {
    private ApiClient localVarApiClient;
    private int localHostIndex;
    private String localCustomBaseUrl;

    public OqlApi() {
        this(Configuration.getDefaultApiClient());
    }

    public OqlApi(ApiClient apiClient) {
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
     * Build call for deleteOqlMacro
     * @param searchUnmappedTagsRequestDevicesInner  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The macro as it was before deletion. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 412 </td><td> The request is valid, but cannot be carried out in the current state: the data it needs is not available yet, or the entity is still in use.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call deleteOqlMacroCall(@javax.annotation.Nonnull SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner, final ApiCallback _callback) throws ApiException {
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
        String localVarPath = "/v2/oql_macro/delete";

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
    private okhttp3.Call deleteOqlMacroValidateBeforeCall(@javax.annotation.Nonnull SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'searchUnmappedTagsRequestDevicesInner' is set
        if (searchUnmappedTagsRequestDevicesInner == null) {
            throw new ApiException("Missing the required parameter 'searchUnmappedTagsRequestDevicesInner' when calling deleteOqlMacro(Async)");
        }

        return deleteOqlMacroCall(searchUnmappedTagsRequestDevicesInner, _callback);

    }

    /**
     * Delete an OQL macro
     * Deletes a macro by &#x60;id&#x60; (required) and returns it as it was before deletion. A macro that is still in use, for example by a page, an app, a scheduled query or an OQL-generated metric, is not deleted: the call returns a 412 that says what uses it. Remove those uses first. The revision history is kept, and &#x60;search_oql_macro_revisions&#x60; still lists it. Deleting an already deleted macro, or another organization&#39;s macro, is a 404.  Requires an organization admin token; global macros can be deleted only by Oden admins. 
     * @param searchUnmappedTagsRequestDevicesInner  (required)
     * @return OQLMacro
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The macro as it was before deletion. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 412 </td><td> The request is valid, but cannot be carried out in the current state: the data it needs is not available yet, or the entity is still in use.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public OQLMacro deleteOqlMacro(@javax.annotation.Nonnull SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner) throws ApiException {
        ApiResponse<OQLMacro> localVarResp = deleteOqlMacroWithHttpInfo(searchUnmappedTagsRequestDevicesInner);
        return localVarResp.getData();
    }

    /**
     * Delete an OQL macro
     * Deletes a macro by &#x60;id&#x60; (required) and returns it as it was before deletion. A macro that is still in use, for example by a page, an app, a scheduled query or an OQL-generated metric, is not deleted: the call returns a 412 that says what uses it. Remove those uses first. The revision history is kept, and &#x60;search_oql_macro_revisions&#x60; still lists it. Deleting an already deleted macro, or another organization&#39;s macro, is a 404.  Requires an organization admin token; global macros can be deleted only by Oden admins. 
     * @param searchUnmappedTagsRequestDevicesInner  (required)
     * @return ApiResponse&lt;OQLMacro&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The macro as it was before deletion. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 412 </td><td> The request is valid, but cannot be carried out in the current state: the data it needs is not available yet, or the entity is still in use.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<OQLMacro> deleteOqlMacroWithHttpInfo(@javax.annotation.Nonnull SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner) throws ApiException {
        okhttp3.Call localVarCall = deleteOqlMacroValidateBeforeCall(searchUnmappedTagsRequestDevicesInner, null);
        Type localVarReturnType = new TypeToken<OQLMacro>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Delete an OQL macro (asynchronously)
     * Deletes a macro by &#x60;id&#x60; (required) and returns it as it was before deletion. A macro that is still in use, for example by a page, an app, a scheduled query or an OQL-generated metric, is not deleted: the call returns a 412 that says what uses it. Remove those uses first. The revision history is kept, and &#x60;search_oql_macro_revisions&#x60; still lists it. Deleting an already deleted macro, or another organization&#39;s macro, is a 404.  Requires an organization admin token; global macros can be deleted only by Oden admins. 
     * @param searchUnmappedTagsRequestDevicesInner  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The macro as it was before deletion. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 412 </td><td> The request is valid, but cannot be carried out in the current state: the data it needs is not available yet, or the entity is still in use.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call deleteOqlMacroAsync(@javax.annotation.Nonnull SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner, final ApiCallback<OQLMacro> _callback) throws ApiException {

        okhttp3.Call localVarCall = deleteOqlMacroValidateBeforeCall(searchUnmappedTagsRequestDevicesInner, _callback);
        Type localVarReturnType = new TypeToken<OQLMacro>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for restoreOqlMacroRevision
     * @param restoreOqlMacroRevisionRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The macro after the restore. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call restoreOqlMacroRevisionCall(@javax.annotation.Nonnull RestoreOqlMacroRevisionRequest restoreOqlMacroRevisionRequest, final ApiCallback _callback) throws ApiException {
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

        Object localVarPostBody = restoreOqlMacroRevisionRequest;

        // create path and map variables
        String localVarPath = "/v2/oql_macro_revision/restore";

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
    private okhttp3.Call restoreOqlMacroRevisionValidateBeforeCall(@javax.annotation.Nonnull RestoreOqlMacroRevisionRequest restoreOqlMacroRevisionRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'restoreOqlMacroRevisionRequest' is set
        if (restoreOqlMacroRevisionRequest == null) {
            throw new ApiException("Missing the required parameter 'restoreOqlMacroRevisionRequest' when calling restoreOqlMacroRevision(Async)");
        }

        return restoreOqlMacroRevisionCall(restoreOqlMacroRevisionRequest, _callback);

    }

    /**
     * Restore an OQL macro to an earlier revision
     * Writes the &#x60;name&#x60;, &#x60;expansion&#x60;, &#x60;description&#x60;, &#x60;variables&#x60;, &#x60;returns&#x60; and &#x60;update_frequency&#x60; of revision &#x60;revision&#x60; of macro &#x60;id&#x60; as a new revision, and returns the macro after the restore. Earlier revisions are untouched, so a restore can itself be undone. &#x60;forge_enabled&#x60; keeps its current value. Both &#x60;id&#x60; and &#x60;revision&#x60; are required.  A deleted macro cannot be restored (400); create a new one with &#x60;set_oql_macro&#x60; from the revision&#39;s content instead. If the restored &#x60;name&#x60; is now used by another macro of your organization, the restore is a 409.  Requires an organization admin token; global macros can be restored only by Oden admins. Another organization&#39;s macro, or a revision that does not exist, is a 404. 
     * @param restoreOqlMacroRevisionRequest  (required)
     * @return OQLMacro
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The macro after the restore. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public OQLMacro restoreOqlMacroRevision(@javax.annotation.Nonnull RestoreOqlMacroRevisionRequest restoreOqlMacroRevisionRequest) throws ApiException {
        ApiResponse<OQLMacro> localVarResp = restoreOqlMacroRevisionWithHttpInfo(restoreOqlMacroRevisionRequest);
        return localVarResp.getData();
    }

    /**
     * Restore an OQL macro to an earlier revision
     * Writes the &#x60;name&#x60;, &#x60;expansion&#x60;, &#x60;description&#x60;, &#x60;variables&#x60;, &#x60;returns&#x60; and &#x60;update_frequency&#x60; of revision &#x60;revision&#x60; of macro &#x60;id&#x60; as a new revision, and returns the macro after the restore. Earlier revisions are untouched, so a restore can itself be undone. &#x60;forge_enabled&#x60; keeps its current value. Both &#x60;id&#x60; and &#x60;revision&#x60; are required.  A deleted macro cannot be restored (400); create a new one with &#x60;set_oql_macro&#x60; from the revision&#39;s content instead. If the restored &#x60;name&#x60; is now used by another macro of your organization, the restore is a 409.  Requires an organization admin token; global macros can be restored only by Oden admins. Another organization&#39;s macro, or a revision that does not exist, is a 404. 
     * @param restoreOqlMacroRevisionRequest  (required)
     * @return ApiResponse&lt;OQLMacro&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The macro after the restore. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<OQLMacro> restoreOqlMacroRevisionWithHttpInfo(@javax.annotation.Nonnull RestoreOqlMacroRevisionRequest restoreOqlMacroRevisionRequest) throws ApiException {
        okhttp3.Call localVarCall = restoreOqlMacroRevisionValidateBeforeCall(restoreOqlMacroRevisionRequest, null);
        Type localVarReturnType = new TypeToken<OQLMacro>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Restore an OQL macro to an earlier revision (asynchronously)
     * Writes the &#x60;name&#x60;, &#x60;expansion&#x60;, &#x60;description&#x60;, &#x60;variables&#x60;, &#x60;returns&#x60; and &#x60;update_frequency&#x60; of revision &#x60;revision&#x60; of macro &#x60;id&#x60; as a new revision, and returns the macro after the restore. Earlier revisions are untouched, so a restore can itself be undone. &#x60;forge_enabled&#x60; keeps its current value. Both &#x60;id&#x60; and &#x60;revision&#x60; are required.  A deleted macro cannot be restored (400); create a new one with &#x60;set_oql_macro&#x60; from the revision&#39;s content instead. If the restored &#x60;name&#x60; is now used by another macro of your organization, the restore is a 409.  Requires an organization admin token; global macros can be restored only by Oden admins. Another organization&#39;s macro, or a revision that does not exist, is a 404. 
     * @param restoreOqlMacroRevisionRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The macro after the restore. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call restoreOqlMacroRevisionAsync(@javax.annotation.Nonnull RestoreOqlMacroRevisionRequest restoreOqlMacroRevisionRequest, final ApiCallback<OQLMacro> _callback) throws ApiException {

        okhttp3.Call localVarCall = restoreOqlMacroRevisionValidateBeforeCall(restoreOqlMacroRevisionRequest, _callback);
        Type localVarReturnType = new TypeToken<OQLMacro>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for runOqlQuery
     * @param oqLQuery  (required)
     * @param format Format of the response. Can be &#x60;json&#x60;, &#x60;jsonextended&#x60; or &#x60;csv&#x60;. If unspecified, defaults to &#x60;jsonextended&#x60;.  (optional, default to json)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Successful response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  </td><td>  -  </td></tr>
        <tr><td> 412 </td><td> The request is valid, but cannot be carried out in the current state: the data it needs is not available yet, or the entity is still in use.  </td><td>  -  </td></tr>
        <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call runOqlQueryCall(@javax.annotation.Nonnull OQLQuery oqLQuery, @javax.annotation.Nullable String format, final ApiCallback _callback) throws ApiException {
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

        Object localVarPostBody = oqLQuery;

        // create path and map variables
        String localVarPath = "/v2/oql/query";

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        if (format != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("format", format));
        }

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
    private okhttp3.Call runOqlQueryValidateBeforeCall(@javax.annotation.Nonnull OQLQuery oqLQuery, @javax.annotation.Nullable String format, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'oqLQuery' is set
        if (oqLQuery == null) {
            throw new ApiException("Missing the required parameter 'oqLQuery' when calling runOqlQuery(Async)");
        }

        return runOqlQueryCall(oqLQuery, format, _callback);

    }

    /**
     * Run an OQL query
     * Run an OQL (Oden Query Language) query.  For reference on writing OQL queries, see:  [https://platform.oden.app/knowledge/how-do-i-write-queries-in-oden-query-language-oql](https://platform.oden.app/knowledge/how-do-i-write-queries-in-oden-query-language-oql) 
     * @param oqLQuery  (required)
     * @param format Format of the response. Can be &#x60;json&#x60;, &#x60;jsonextended&#x60; or &#x60;csv&#x60;. If unspecified, defaults to &#x60;jsonextended&#x60;.  (optional, default to json)
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Successful response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  </td><td>  -  </td></tr>
        <tr><td> 412 </td><td> The request is valid, but cannot be carried out in the current state: the data it needs is not available yet, or the entity is still in use.  </td><td>  -  </td></tr>
        <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public void runOqlQuery(@javax.annotation.Nonnull OQLQuery oqLQuery, @javax.annotation.Nullable String format) throws ApiException {
        runOqlQueryWithHttpInfo(oqLQuery, format);
    }

    /**
     * Run an OQL query
     * Run an OQL (Oden Query Language) query.  For reference on writing OQL queries, see:  [https://platform.oden.app/knowledge/how-do-i-write-queries-in-oden-query-language-oql](https://platform.oden.app/knowledge/how-do-i-write-queries-in-oden-query-language-oql) 
     * @param oqLQuery  (required)
     * @param format Format of the response. Can be &#x60;json&#x60;, &#x60;jsonextended&#x60; or &#x60;csv&#x60;. If unspecified, defaults to &#x60;jsonextended&#x60;.  (optional, default to json)
     * @return ApiResponse&lt;Void&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Successful response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  </td><td>  -  </td></tr>
        <tr><td> 412 </td><td> The request is valid, but cannot be carried out in the current state: the data it needs is not available yet, or the entity is still in use.  </td><td>  -  </td></tr>
        <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<Void> runOqlQueryWithHttpInfo(@javax.annotation.Nonnull OQLQuery oqLQuery, @javax.annotation.Nullable String format) throws ApiException {
        okhttp3.Call localVarCall = runOqlQueryValidateBeforeCall(oqLQuery, format, null);
        return localVarApiClient.execute(localVarCall);
    }

    /**
     * Run an OQL query (asynchronously)
     * Run an OQL (Oden Query Language) query.  For reference on writing OQL queries, see:  [https://platform.oden.app/knowledge/how-do-i-write-queries-in-oden-query-language-oql](https://platform.oden.app/knowledge/how-do-i-write-queries-in-oden-query-language-oql) 
     * @param oqLQuery  (required)
     * @param format Format of the response. Can be &#x60;json&#x60;, &#x60;jsonextended&#x60; or &#x60;csv&#x60;. If unspecified, defaults to &#x60;jsonextended&#x60;.  (optional, default to json)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> Successful response </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  </td><td>  -  </td></tr>
        <tr><td> 412 </td><td> The request is valid, but cannot be carried out in the current state: the data it needs is not available yet, or the entity is still in use.  </td><td>  -  </td></tr>
        <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call runOqlQueryAsync(@javax.annotation.Nonnull OQLQuery oqLQuery, @javax.annotation.Nullable String format, final ApiCallback<Void> _callback) throws ApiException {

        okhttp3.Call localVarCall = runOqlQueryValidateBeforeCall(oqLQuery, format, _callback);
        localVarApiClient.executeAsync(localVarCall, _callback);
        return localVarCall;
    }
    /**
     * Build call for searchOqlMacroRevisions
     * @param searchOqlMacroRevisionsRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The macro&#39;s revisions, newest first. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call searchOqlMacroRevisionsCall(@javax.annotation.Nonnull SearchOqlMacroRevisionsRequest searchOqlMacroRevisionsRequest, final ApiCallback _callback) throws ApiException {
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
        String localVarPath = "/v2/oql_macro_revision/search";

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
    private okhttp3.Call searchOqlMacroRevisionsValidateBeforeCall(@javax.annotation.Nonnull SearchOqlMacroRevisionsRequest searchOqlMacroRevisionsRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'searchOqlMacroRevisionsRequest' is set
        if (searchOqlMacroRevisionsRequest == null) {
            throw new ApiException("Missing the required parameter 'searchOqlMacroRevisionsRequest' when calling searchOqlMacroRevisions(Async)");
        }

        return searchOqlMacroRevisionsCall(searchOqlMacroRevisionsRequest, _callback);

    }

    /**
     * List an OQL macro&#39;s revisions
     * Returns the revision history of one macro (&#x60;id&#x60; required), newest first, including deleted macros. Each revision carries the full macro content at that point, when it was in effect (&#x60;valid_from&#x60;/&#x60;valid_to&#x60;; &#x60;valid_to&#x60; is absent on the current revision) and who wrote it. The final revision of a deleted macro has &#x60;deleted: true&#x60;. &#x60;limit&#x60; caps how many are returned (default 20, maximum 200).  Use a &#x60;revision&#x60; number with &#x60;restore_oql_macro_revision&#x60; to roll back.  Any user of the organization may list revisions of its own and global macros; another organization&#39;s macro is a 404. 
     * @param searchOqlMacroRevisionsRequest  (required)
     * @return List&lt;OQLMacroRevision&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The macro&#39;s revisions, newest first. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public List<OQLMacroRevision> searchOqlMacroRevisions(@javax.annotation.Nonnull SearchOqlMacroRevisionsRequest searchOqlMacroRevisionsRequest) throws ApiException {
        ApiResponse<List<OQLMacroRevision>> localVarResp = searchOqlMacroRevisionsWithHttpInfo(searchOqlMacroRevisionsRequest);
        return localVarResp.getData();
    }

    /**
     * List an OQL macro&#39;s revisions
     * Returns the revision history of one macro (&#x60;id&#x60; required), newest first, including deleted macros. Each revision carries the full macro content at that point, when it was in effect (&#x60;valid_from&#x60;/&#x60;valid_to&#x60;; &#x60;valid_to&#x60; is absent on the current revision) and who wrote it. The final revision of a deleted macro has &#x60;deleted: true&#x60;. &#x60;limit&#x60; caps how many are returned (default 20, maximum 200).  Use a &#x60;revision&#x60; number with &#x60;restore_oql_macro_revision&#x60; to roll back.  Any user of the organization may list revisions of its own and global macros; another organization&#39;s macro is a 404. 
     * @param searchOqlMacroRevisionsRequest  (required)
     * @return ApiResponse&lt;List&lt;OQLMacroRevision&gt;&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The macro&#39;s revisions, newest first. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<List<OQLMacroRevision>> searchOqlMacroRevisionsWithHttpInfo(@javax.annotation.Nonnull SearchOqlMacroRevisionsRequest searchOqlMacroRevisionsRequest) throws ApiException {
        okhttp3.Call localVarCall = searchOqlMacroRevisionsValidateBeforeCall(searchOqlMacroRevisionsRequest, null);
        Type localVarReturnType = new TypeToken<List<OQLMacroRevision>>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * List an OQL macro&#39;s revisions (asynchronously)
     * Returns the revision history of one macro (&#x60;id&#x60; required), newest first, including deleted macros. Each revision carries the full macro content at that point, when it was in effect (&#x60;valid_from&#x60;/&#x60;valid_to&#x60;; &#x60;valid_to&#x60; is absent on the current revision) and who wrote it. The final revision of a deleted macro has &#x60;deleted: true&#x60;. &#x60;limit&#x60; caps how many are returned (default 20, maximum 200).  Use a &#x60;revision&#x60; number with &#x60;restore_oql_macro_revision&#x60; to roll back.  Any user of the organization may list revisions of its own and global macros; another organization&#39;s macro is a 404. 
     * @param searchOqlMacroRevisionsRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The macro&#39;s revisions, newest first. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call searchOqlMacroRevisionsAsync(@javax.annotation.Nonnull SearchOqlMacroRevisionsRequest searchOqlMacroRevisionsRequest, final ApiCallback<List<OQLMacroRevision>> _callback) throws ApiException {

        okhttp3.Call localVarCall = searchOqlMacroRevisionsValidateBeforeCall(searchOqlMacroRevisionsRequest, _callback);
        Type localVarReturnType = new TypeToken<List<OQLMacroRevision>>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for searchOqlMacros
     * @param searchOqlMacrosRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The matching macros. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call searchOqlMacrosCall(@javax.annotation.Nonnull SearchOqlMacrosRequest searchOqlMacrosRequest, final ApiCallback _callback) throws ApiException {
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

        Object localVarPostBody = searchOqlMacrosRequest;

        // create path and map variables
        String localVarPath = "/v2/oql_macro/search";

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
    private okhttp3.Call searchOqlMacrosValidateBeforeCall(@javax.annotation.Nonnull SearchOqlMacrosRequest searchOqlMacrosRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'searchOqlMacrosRequest' is set
        if (searchOqlMacrosRequest == null) {
            throw new ApiException("Missing the required parameter 'searchOqlMacrosRequest' when calling searchOqlMacros(Async)");
        }

        return searchOqlMacrosCall(searchOqlMacrosRequest, _callback);

    }

    /**
     * Search OQL macros
     * Lists the OQL macros your organization can use: its own macros plus Oden&#39;s global macros (&#x60;global: true&#x60;). Filter by exact &#x60;id&#x60;, exact &#x60;name&#x60;, or a case-insensitive &#x60;name_contains&#x60; substring; omit all filters to list every macro. Filters combine with AND. No match returns an empty list.  A macro&#39;s &#x60;id&#x60; is the &#x60;datasetId&#x60; Page Builder components reference, and the &#x60;macro_id&#x60; of turbine scheduled queries. Macros with a &#x60;returns&#x60; schema (&#x60;is_dataset: true&#x60;) are usable as Page Builder datasets.  Any user of the organization may search. 
     * @param searchOqlMacrosRequest  (required)
     * @return List&lt;OQLMacro&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The matching macros. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public List<OQLMacro> searchOqlMacros(@javax.annotation.Nonnull SearchOqlMacrosRequest searchOqlMacrosRequest) throws ApiException {
        ApiResponse<List<OQLMacro>> localVarResp = searchOqlMacrosWithHttpInfo(searchOqlMacrosRequest);
        return localVarResp.getData();
    }

    /**
     * Search OQL macros
     * Lists the OQL macros your organization can use: its own macros plus Oden&#39;s global macros (&#x60;global: true&#x60;). Filter by exact &#x60;id&#x60;, exact &#x60;name&#x60;, or a case-insensitive &#x60;name_contains&#x60; substring; omit all filters to list every macro. Filters combine with AND. No match returns an empty list.  A macro&#39;s &#x60;id&#x60; is the &#x60;datasetId&#x60; Page Builder components reference, and the &#x60;macro_id&#x60; of turbine scheduled queries. Macros with a &#x60;returns&#x60; schema (&#x60;is_dataset: true&#x60;) are usable as Page Builder datasets.  Any user of the organization may search. 
     * @param searchOqlMacrosRequest  (required)
     * @return ApiResponse&lt;List&lt;OQLMacro&gt;&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The matching macros. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<List<OQLMacro>> searchOqlMacrosWithHttpInfo(@javax.annotation.Nonnull SearchOqlMacrosRequest searchOqlMacrosRequest) throws ApiException {
        okhttp3.Call localVarCall = searchOqlMacrosValidateBeforeCall(searchOqlMacrosRequest, null);
        Type localVarReturnType = new TypeToken<List<OQLMacro>>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Search OQL macros (asynchronously)
     * Lists the OQL macros your organization can use: its own macros plus Oden&#39;s global macros (&#x60;global: true&#x60;). Filter by exact &#x60;id&#x60;, exact &#x60;name&#x60;, or a case-insensitive &#x60;name_contains&#x60; substring; omit all filters to list every macro. Filters combine with AND. No match returns an empty list.  A macro&#39;s &#x60;id&#x60; is the &#x60;datasetId&#x60; Page Builder components reference, and the &#x60;macro_id&#x60; of turbine scheduled queries. Macros with a &#x60;returns&#x60; schema (&#x60;is_dataset: true&#x60;) are usable as Page Builder datasets.  Any user of the organization may search. 
     * @param searchOqlMacrosRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The matching macros. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call searchOqlMacrosAsync(@javax.annotation.Nonnull SearchOqlMacrosRequest searchOqlMacrosRequest, final ApiCallback<List<OQLMacro>> _callback) throws ApiException {

        okhttp3.Call localVarCall = searchOqlMacrosValidateBeforeCall(searchOqlMacrosRequest, _callback);
        Type localVarReturnType = new TypeToken<List<OQLMacro>>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for setOqlMacro
     * @param setOqlMacroRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The macro after set. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call setOqlMacroCall(@javax.annotation.Nonnull SetOqlMacroRequest setOqlMacroRequest, final ApiCallback _callback) throws ApiException {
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

        Object localVarPostBody = setOqlMacroRequest;

        // create path and map variables
        String localVarPath = "/v2/oql_macro/set";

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
    private okhttp3.Call setOqlMacroValidateBeforeCall(@javax.annotation.Nonnull SetOqlMacroRequest setOqlMacroRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'setOqlMacroRequest' is set
        if (setOqlMacroRequest == null) {
            throw new ApiException("Missing the required parameter 'setOqlMacroRequest' when calling setOqlMacro(Async)");
        }

        return setOqlMacroCall(setOqlMacroRequest, _callback);

    }

    /**
     * Create or update an OQL macro
     * **Create** (no &#x60;id&#x60;): &#x60;name&#x60; and &#x60;expansion&#x60; are required. The macro is created in your organization. A name already used by another active macro of your organization is a 409; update that macro by &#x60;id&#x60; instead. Create is not idempotent: repeating it after a success returns 409.  **Update** (with &#x60;id&#x60;): fields you omit keep their current value; send &#x60;description: \&quot;\&quot;&#x60; to clear the description, and &#x60;null&#x60; for &#x60;variables&#x60;, &#x60;returns&#x60; or &#x60;update_frequency&#x60; to clear them. Every update writes a new revision (see &#x60;search_oql_macro_revisions&#x60;). Another organization&#39;s macro is reported as not found. Updating a deleted macro is a 404.  &#x60;name&#x60; is the macro&#39;s call signature, e.g. &#x60;line_oee($line_id, $start, $end)&#x60;, and &#x60;expansion&#x60; is the OQL body, with &#x60;$variable&#x60; placeholders for the parameters. The body is not executed or validated here; run it with &#x60;run_oql_query&#x60; first. When a dashboard, page or scheduled query uses the macro, it runs with the permissions of the user viewing or running it.  Requires an organization admin token. Global macros (&#x60;global: true&#x60;) can be created, updated or deleted only by Oden admins, and only Oden admins can set &#x60;forge_enabled&#x60;. 
     * @param setOqlMacroRequest  (required)
     * @return OQLMacro
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The macro after set. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public OQLMacro setOqlMacro(@javax.annotation.Nonnull SetOqlMacroRequest setOqlMacroRequest) throws ApiException {
        ApiResponse<OQLMacro> localVarResp = setOqlMacroWithHttpInfo(setOqlMacroRequest);
        return localVarResp.getData();
    }

    /**
     * Create or update an OQL macro
     * **Create** (no &#x60;id&#x60;): &#x60;name&#x60; and &#x60;expansion&#x60; are required. The macro is created in your organization. A name already used by another active macro of your organization is a 409; update that macro by &#x60;id&#x60; instead. Create is not idempotent: repeating it after a success returns 409.  **Update** (with &#x60;id&#x60;): fields you omit keep their current value; send &#x60;description: \&quot;\&quot;&#x60; to clear the description, and &#x60;null&#x60; for &#x60;variables&#x60;, &#x60;returns&#x60; or &#x60;update_frequency&#x60; to clear them. Every update writes a new revision (see &#x60;search_oql_macro_revisions&#x60;). Another organization&#39;s macro is reported as not found. Updating a deleted macro is a 404.  &#x60;name&#x60; is the macro&#39;s call signature, e.g. &#x60;line_oee($line_id, $start, $end)&#x60;, and &#x60;expansion&#x60; is the OQL body, with &#x60;$variable&#x60; placeholders for the parameters. The body is not executed or validated here; run it with &#x60;run_oql_query&#x60; first. When a dashboard, page or scheduled query uses the macro, it runs with the permissions of the user viewing or running it.  Requires an organization admin token. Global macros (&#x60;global: true&#x60;) can be created, updated or deleted only by Oden admins, and only Oden admins can set &#x60;forge_enabled&#x60;. 
     * @param setOqlMacroRequest  (required)
     * @return ApiResponse&lt;OQLMacro&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The macro after set. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<OQLMacro> setOqlMacroWithHttpInfo(@javax.annotation.Nonnull SetOqlMacroRequest setOqlMacroRequest) throws ApiException {
        okhttp3.Call localVarCall = setOqlMacroValidateBeforeCall(setOqlMacroRequest, null);
        Type localVarReturnType = new TypeToken<OQLMacro>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Create or update an OQL macro (asynchronously)
     * **Create** (no &#x60;id&#x60;): &#x60;name&#x60; and &#x60;expansion&#x60; are required. The macro is created in your organization. A name already used by another active macro of your organization is a 409; update that macro by &#x60;id&#x60; instead. Create is not idempotent: repeating it after a success returns 409.  **Update** (with &#x60;id&#x60;): fields you omit keep their current value; send &#x60;description: \&quot;\&quot;&#x60; to clear the description, and &#x60;null&#x60; for &#x60;variables&#x60;, &#x60;returns&#x60; or &#x60;update_frequency&#x60; to clear them. Every update writes a new revision (see &#x60;search_oql_macro_revisions&#x60;). Another organization&#39;s macro is reported as not found. Updating a deleted macro is a 404.  &#x60;name&#x60; is the macro&#39;s call signature, e.g. &#x60;line_oee($line_id, $start, $end)&#x60;, and &#x60;expansion&#x60; is the OQL body, with &#x60;$variable&#x60; placeholders for the parameters. The body is not executed or validated here; run it with &#x60;run_oql_query&#x60; first. When a dashboard, page or scheduled query uses the macro, it runs with the permissions of the user viewing or running it.  Requires an organization admin token. Global macros (&#x60;global: true&#x60;) can be created, updated or deleted only by Oden admins, and only Oden admins can set &#x60;forge_enabled&#x60;. 
     * @param setOqlMacroRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The macro after set. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call setOqlMacroAsync(@javax.annotation.Nonnull SetOqlMacroRequest setOqlMacroRequest, final ApiCallback<OQLMacro> _callback) throws ApiException {

        okhttp3.Call localVarCall = setOqlMacroValidateBeforeCall(setOqlMacroRequest, _callback);
        Type localVarReturnType = new TypeToken<OQLMacro>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
}
