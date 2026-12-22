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


import oden.model.AttributeType;
import oden.model.DeleteLineAttributesRequest;
import oden.model.GenericError;
import oden.model.Line;
import oden.model.SearchLineAttributes200ResponseInner;
import oden.model.SearchLineAttributesRequest;
import oden.model.SearchLines400Response;
import oden.model.SearchLines409Response;
import oden.model.SearchLines500Response;
import oden.model.SearchLinesByAttributeRequest;
import oden.model.SetCalculatedMetricRequestMachine;
import oden.model.SetLineAttributesRequest;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LineAttributesApi {
    private ApiClient localVarApiClient;
    private int localHostIndex;
    private String localCustomBaseUrl;

    public LineAttributesApi() {
        this(Configuration.getDefaultApiClient());
    }

    public LineAttributesApi(ApiClient apiClient) {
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
     * Build call for deleteAttributeType
     * @param attributeType  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The deleted attribute type. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call deleteAttributeTypeCall(@javax.annotation.Nonnull AttributeType attributeType, final ApiCallback _callback) throws ApiException {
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

        Object localVarPostBody = attributeType;

        // create path and map variables
        String localVarPath = "/v2/attribute_type/delete";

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
    private okhttp3.Call deleteAttributeTypeValidateBeforeCall(@javax.annotation.Nonnull AttributeType attributeType, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'attributeType' is set
        if (attributeType == null) {
            throw new ApiException("Missing the required parameter 'attributeType' when calling deleteAttributeType(Async)");
        }

        return deleteAttributeTypeCall(attributeType, _callback);

    }

    /**
     * Delete a line attribute type
     * Deletes a line attribute type identified by &#x60;id&#x60; or by &#x60;name&#x60; (&#x60;id&#x60; wins when both are sent). Its values are deleted with it, and every line tagged with one of them loses that tag. Returns the type as it was before deletion. Deleting a type that does not exist (or was already deleted) is a 404.  Requires an organization admin token. 
     * @param attributeType  (required)
     * @return AttributeType
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The deleted attribute type. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public AttributeType deleteAttributeType(@javax.annotation.Nonnull AttributeType attributeType) throws ApiException {
        ApiResponse<AttributeType> localVarResp = deleteAttributeTypeWithHttpInfo(attributeType);
        return localVarResp.getData();
    }

    /**
     * Delete a line attribute type
     * Deletes a line attribute type identified by &#x60;id&#x60; or by &#x60;name&#x60; (&#x60;id&#x60; wins when both are sent). Its values are deleted with it, and every line tagged with one of them loses that tag. Returns the type as it was before deletion. Deleting a type that does not exist (or was already deleted) is a 404.  Requires an organization admin token. 
     * @param attributeType  (required)
     * @return ApiResponse&lt;AttributeType&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The deleted attribute type. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<AttributeType> deleteAttributeTypeWithHttpInfo(@javax.annotation.Nonnull AttributeType attributeType) throws ApiException {
        okhttp3.Call localVarCall = deleteAttributeTypeValidateBeforeCall(attributeType, null);
        Type localVarReturnType = new TypeToken<AttributeType>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Delete a line attribute type (asynchronously)
     * Deletes a line attribute type identified by &#x60;id&#x60; or by &#x60;name&#x60; (&#x60;id&#x60; wins when both are sent). Its values are deleted with it, and every line tagged with one of them loses that tag. Returns the type as it was before deletion. Deleting a type that does not exist (or was already deleted) is a 404.  Requires an organization admin token. 
     * @param attributeType  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The deleted attribute type. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call deleteAttributeTypeAsync(@javax.annotation.Nonnull AttributeType attributeType, final ApiCallback<AttributeType> _callback) throws ApiException {

        okhttp3.Call localVarCall = deleteAttributeTypeValidateBeforeCall(attributeType, _callback);
        Type localVarReturnType = new TypeToken<AttributeType>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for deleteLineAttributes
     * @param deleteLineAttributesRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The line&#39;s attributes after the change. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call deleteLineAttributesCall(@javax.annotation.Nonnull DeleteLineAttributesRequest deleteLineAttributesRequest, final ApiCallback _callback) throws ApiException {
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

        Object localVarPostBody = deleteLineAttributesRequest;

        // create path and map variables
        String localVarPath = "/v2/line_attributes/delete";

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
    private okhttp3.Call deleteLineAttributesValidateBeforeCall(@javax.annotation.Nonnull DeleteLineAttributesRequest deleteLineAttributesRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'deleteLineAttributesRequest' is set
        if (deleteLineAttributesRequest == null) {
            throw new ApiException("Missing the required parameter 'deleteLineAttributesRequest' when calling deleteLineAttributes(Async)");
        }

        return deleteLineAttributesCall(deleteLineAttributesRequest, _callback);

    }

    /**
     * Remove attribute values from a line
     * Removes the listed attribute values from one &#x60;line&#x60; (required; by &#x60;id&#x60;, or &#x60;name&#x60; plus &#x60;factory&#x60;). &#x60;attributes&#x60; is required and needs at least one entry, each an attribute type (by &#x60;id&#x60; or &#x60;name&#x60;) and a &#x60;value&#x60; that type allows. Removing a value the line does not carry is a no-op, so the call is idempotent. The attribute types and their values are not changed. Returns the line&#39;s complete attribute set after the change.  Requires an organization admin token and write permission on the line. 
     * @param deleteLineAttributesRequest  (required)
     * @return SearchLineAttributes200ResponseInner
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The line&#39;s attributes after the change. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public SearchLineAttributes200ResponseInner deleteLineAttributes(@javax.annotation.Nonnull DeleteLineAttributesRequest deleteLineAttributesRequest) throws ApiException {
        ApiResponse<SearchLineAttributes200ResponseInner> localVarResp = deleteLineAttributesWithHttpInfo(deleteLineAttributesRequest);
        return localVarResp.getData();
    }

    /**
     * Remove attribute values from a line
     * Removes the listed attribute values from one &#x60;line&#x60; (required; by &#x60;id&#x60;, or &#x60;name&#x60; plus &#x60;factory&#x60;). &#x60;attributes&#x60; is required and needs at least one entry, each an attribute type (by &#x60;id&#x60; or &#x60;name&#x60;) and a &#x60;value&#x60; that type allows. Removing a value the line does not carry is a no-op, so the call is idempotent. The attribute types and their values are not changed. Returns the line&#39;s complete attribute set after the change.  Requires an organization admin token and write permission on the line. 
     * @param deleteLineAttributesRequest  (required)
     * @return ApiResponse&lt;SearchLineAttributes200ResponseInner&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The line&#39;s attributes after the change. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<SearchLineAttributes200ResponseInner> deleteLineAttributesWithHttpInfo(@javax.annotation.Nonnull DeleteLineAttributesRequest deleteLineAttributesRequest) throws ApiException {
        okhttp3.Call localVarCall = deleteLineAttributesValidateBeforeCall(deleteLineAttributesRequest, null);
        Type localVarReturnType = new TypeToken<SearchLineAttributes200ResponseInner>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Remove attribute values from a line (asynchronously)
     * Removes the listed attribute values from one &#x60;line&#x60; (required; by &#x60;id&#x60;, or &#x60;name&#x60; plus &#x60;factory&#x60;). &#x60;attributes&#x60; is required and needs at least one entry, each an attribute type (by &#x60;id&#x60; or &#x60;name&#x60;) and a &#x60;value&#x60; that type allows. Removing a value the line does not carry is a no-op, so the call is idempotent. The attribute types and their values are not changed. Returns the line&#39;s complete attribute set after the change.  Requires an organization admin token and write permission on the line. 
     * @param deleteLineAttributesRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The line&#39;s attributes after the change. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call deleteLineAttributesAsync(@javax.annotation.Nonnull DeleteLineAttributesRequest deleteLineAttributesRequest, final ApiCallback<SearchLineAttributes200ResponseInner> _callback) throws ApiException {

        okhttp3.Call localVarCall = deleteLineAttributesValidateBeforeCall(deleteLineAttributesRequest, _callback);
        Type localVarReturnType = new TypeToken<SearchLineAttributes200ResponseInner>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for searchAttributeTypes
     * @param setCalculatedMetricRequestMachine  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The matching attribute types. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call searchAttributeTypesCall(@javax.annotation.Nonnull SetCalculatedMetricRequestMachine setCalculatedMetricRequestMachine, final ApiCallback _callback) throws ApiException {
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
        String localVarPath = "/v2/attribute_type/search";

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
    private okhttp3.Call searchAttributeTypesValidateBeforeCall(@javax.annotation.Nonnull SetCalculatedMetricRequestMachine setCalculatedMetricRequestMachine, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'setCalculatedMetricRequestMachine' is set
        if (setCalculatedMetricRequestMachine == null) {
            throw new ApiException("Missing the required parameter 'setCalculatedMetricRequestMachine' when calling searchAttributeTypes(Async)");
        }

        return searchAttributeTypesCall(setCalculatedMetricRequestMachine, _callback);

    }

    /**
     * Search line attribute types
     * Lists the line attribute types defined for your organization, each with the values it allows. A line attribute type (for example \&quot;Process Type\&quot; with values \&quot;Extrusion\&quot; and \&quot;Molding\&quot;) classifies lines; use &#x60;set_line_attributes&#x60; to tag a line with one of its values and &#x60;search_lines_by_attribute&#x60; to find lines by value.  Filter by &#x60;id&#x60; or exact &#x60;name&#x60;; send &#x60;{}&#x60; to list every type. The result is always an array, empty when nothing matches. Sorted by name.  Line attribute types are not product attributes: for those use &#x60;search_product_attributes&#x60;. 
     * @param setCalculatedMetricRequestMachine  (required)
     * @return List&lt;AttributeType&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The matching attribute types. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public List<AttributeType> searchAttributeTypes(@javax.annotation.Nonnull SetCalculatedMetricRequestMachine setCalculatedMetricRequestMachine) throws ApiException {
        ApiResponse<List<AttributeType>> localVarResp = searchAttributeTypesWithHttpInfo(setCalculatedMetricRequestMachine);
        return localVarResp.getData();
    }

    /**
     * Search line attribute types
     * Lists the line attribute types defined for your organization, each with the values it allows. A line attribute type (for example \&quot;Process Type\&quot; with values \&quot;Extrusion\&quot; and \&quot;Molding\&quot;) classifies lines; use &#x60;set_line_attributes&#x60; to tag a line with one of its values and &#x60;search_lines_by_attribute&#x60; to find lines by value.  Filter by &#x60;id&#x60; or exact &#x60;name&#x60;; send &#x60;{}&#x60; to list every type. The result is always an array, empty when nothing matches. Sorted by name.  Line attribute types are not product attributes: for those use &#x60;search_product_attributes&#x60;. 
     * @param setCalculatedMetricRequestMachine  (required)
     * @return ApiResponse&lt;List&lt;AttributeType&gt;&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The matching attribute types. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<List<AttributeType>> searchAttributeTypesWithHttpInfo(@javax.annotation.Nonnull SetCalculatedMetricRequestMachine setCalculatedMetricRequestMachine) throws ApiException {
        okhttp3.Call localVarCall = searchAttributeTypesValidateBeforeCall(setCalculatedMetricRequestMachine, null);
        Type localVarReturnType = new TypeToken<List<AttributeType>>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Search line attribute types (asynchronously)
     * Lists the line attribute types defined for your organization, each with the values it allows. A line attribute type (for example \&quot;Process Type\&quot; with values \&quot;Extrusion\&quot; and \&quot;Molding\&quot;) classifies lines; use &#x60;set_line_attributes&#x60; to tag a line with one of its values and &#x60;search_lines_by_attribute&#x60; to find lines by value.  Filter by &#x60;id&#x60; or exact &#x60;name&#x60;; send &#x60;{}&#x60; to list every type. The result is always an array, empty when nothing matches. Sorted by name.  Line attribute types are not product attributes: for those use &#x60;search_product_attributes&#x60;. 
     * @param setCalculatedMetricRequestMachine  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The matching attribute types. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call searchAttributeTypesAsync(@javax.annotation.Nonnull SetCalculatedMetricRequestMachine setCalculatedMetricRequestMachine, final ApiCallback<List<AttributeType>> _callback) throws ApiException {

        okhttp3.Call localVarCall = searchAttributeTypesValidateBeforeCall(setCalculatedMetricRequestMachine, _callback);
        Type localVarReturnType = new TypeToken<List<AttributeType>>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for searchLineAttributes
     * @param searchLineAttributesRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The attributes of each requested line. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call searchLineAttributesCall(@javax.annotation.Nonnull SearchLineAttributesRequest searchLineAttributesRequest, final ApiCallback _callback) throws ApiException {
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

        Object localVarPostBody = searchLineAttributesRequest;

        // create path and map variables
        String localVarPath = "/v2/line_attributes/search";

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
    private okhttp3.Call searchLineAttributesValidateBeforeCall(@javax.annotation.Nonnull SearchLineAttributesRequest searchLineAttributesRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'searchLineAttributesRequest' is set
        if (searchLineAttributesRequest == null) {
            throw new ApiException("Missing the required parameter 'searchLineAttributesRequest' when calling searchLineAttributes(Async)");
        }

        return searchLineAttributesCall(searchLineAttributesRequest, _callback);

    }

    /**
     * Get the attribute values set on lines
     * Returns the attribute values currently set on each of the given &#x60;lines&#x60; (required, at least one). Identify each line by &#x60;id&#x60;, or by &#x60;name&#x60; plus &#x60;factory&#x60;, as in &#x60;search_lines&#x60;; each entry must resolve to exactly one line. Returns one entry per line, in request order, with an empty &#x60;attributes&#x60; list for a line that has none. Requires read permission on every line. 
     * @param searchLineAttributesRequest  (required)
     * @return List&lt;SearchLineAttributes200ResponseInner&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The attributes of each requested line. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public List<SearchLineAttributes200ResponseInner> searchLineAttributes(@javax.annotation.Nonnull SearchLineAttributesRequest searchLineAttributesRequest) throws ApiException {
        ApiResponse<List<SearchLineAttributes200ResponseInner>> localVarResp = searchLineAttributesWithHttpInfo(searchLineAttributesRequest);
        return localVarResp.getData();
    }

    /**
     * Get the attribute values set on lines
     * Returns the attribute values currently set on each of the given &#x60;lines&#x60; (required, at least one). Identify each line by &#x60;id&#x60;, or by &#x60;name&#x60; plus &#x60;factory&#x60;, as in &#x60;search_lines&#x60;; each entry must resolve to exactly one line. Returns one entry per line, in request order, with an empty &#x60;attributes&#x60; list for a line that has none. Requires read permission on every line. 
     * @param searchLineAttributesRequest  (required)
     * @return ApiResponse&lt;List&lt;SearchLineAttributes200ResponseInner&gt;&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The attributes of each requested line. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<List<SearchLineAttributes200ResponseInner>> searchLineAttributesWithHttpInfo(@javax.annotation.Nonnull SearchLineAttributesRequest searchLineAttributesRequest) throws ApiException {
        okhttp3.Call localVarCall = searchLineAttributesValidateBeforeCall(searchLineAttributesRequest, null);
        Type localVarReturnType = new TypeToken<List<SearchLineAttributes200ResponseInner>>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Get the attribute values set on lines (asynchronously)
     * Returns the attribute values currently set on each of the given &#x60;lines&#x60; (required, at least one). Identify each line by &#x60;id&#x60;, or by &#x60;name&#x60; plus &#x60;factory&#x60;, as in &#x60;search_lines&#x60;; each entry must resolve to exactly one line. Returns one entry per line, in request order, with an empty &#x60;attributes&#x60; list for a line that has none. Requires read permission on every line. 
     * @param searchLineAttributesRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The attributes of each requested line. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call searchLineAttributesAsync(@javax.annotation.Nonnull SearchLineAttributesRequest searchLineAttributesRequest, final ApiCallback<List<SearchLineAttributes200ResponseInner>> _callback) throws ApiException {

        okhttp3.Call localVarCall = searchLineAttributesValidateBeforeCall(searchLineAttributesRequest, _callback);
        Type localVarReturnType = new TypeToken<List<SearchLineAttributes200ResponseInner>>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for searchLinesByAttribute
     * @param searchLinesByAttributeRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The matching lines. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call searchLinesByAttributeCall(@javax.annotation.Nonnull SearchLinesByAttributeRequest searchLinesByAttributeRequest, final ApiCallback _callback) throws ApiException {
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

        Object localVarPostBody = searchLinesByAttributeRequest;

        // create path and map variables
        String localVarPath = "/v2/line/search_by_attributes";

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
    private okhttp3.Call searchLinesByAttributeValidateBeforeCall(@javax.annotation.Nonnull SearchLinesByAttributeRequest searchLinesByAttributeRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'searchLinesByAttributeRequest' is set
        if (searchLinesByAttributeRequest == null) {
            throw new ApiException("Missing the required parameter 'searchLinesByAttributeRequest' when calling searchLinesByAttribute(Async)");
        }

        return searchLinesByAttributeCall(searchLinesByAttributeRequest, _callback);

    }

    /**
     * Find lines by attribute value
     * Returns the visible lines of your organization whose attribute values match &#x60;conditions&#x60; (required, at least one). Each condition names an attribute type (by &#x60;id&#x60; or &#x60;name&#x60;), a &#x60;value&#x60; that type allows, and an &#x60;operator&#x60;: &#x60;equal&#x60; (default, the line carries the value) or &#x60;not_equal&#x60; (it does not). &#x60;combiner&#x60; joins the conditions: &#x60;and&#x60; (default, every condition holds) or &#x60;or&#x60; (at least one holds).  Lines you cannot read are left out. Returns an empty array when nothing matches; an unknown attribute type is 404 and a value the type does not allow is 400. Sorted by line name. 
     * @param searchLinesByAttributeRequest  (required)
     * @return List&lt;Line&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The matching lines. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public List<Line> searchLinesByAttribute(@javax.annotation.Nonnull SearchLinesByAttributeRequest searchLinesByAttributeRequest) throws ApiException {
        ApiResponse<List<Line>> localVarResp = searchLinesByAttributeWithHttpInfo(searchLinesByAttributeRequest);
        return localVarResp.getData();
    }

    /**
     * Find lines by attribute value
     * Returns the visible lines of your organization whose attribute values match &#x60;conditions&#x60; (required, at least one). Each condition names an attribute type (by &#x60;id&#x60; or &#x60;name&#x60;), a &#x60;value&#x60; that type allows, and an &#x60;operator&#x60;: &#x60;equal&#x60; (default, the line carries the value) or &#x60;not_equal&#x60; (it does not). &#x60;combiner&#x60; joins the conditions: &#x60;and&#x60; (default, every condition holds) or &#x60;or&#x60; (at least one holds).  Lines you cannot read are left out. Returns an empty array when nothing matches; an unknown attribute type is 404 and a value the type does not allow is 400. Sorted by line name. 
     * @param searchLinesByAttributeRequest  (required)
     * @return ApiResponse&lt;List&lt;Line&gt;&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The matching lines. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<List<Line>> searchLinesByAttributeWithHttpInfo(@javax.annotation.Nonnull SearchLinesByAttributeRequest searchLinesByAttributeRequest) throws ApiException {
        okhttp3.Call localVarCall = searchLinesByAttributeValidateBeforeCall(searchLinesByAttributeRequest, null);
        Type localVarReturnType = new TypeToken<List<Line>>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Find lines by attribute value (asynchronously)
     * Returns the visible lines of your organization whose attribute values match &#x60;conditions&#x60; (required, at least one). Each condition names an attribute type (by &#x60;id&#x60; or &#x60;name&#x60;), a &#x60;value&#x60; that type allows, and an &#x60;operator&#x60;: &#x60;equal&#x60; (default, the line carries the value) or &#x60;not_equal&#x60; (it does not). &#x60;combiner&#x60; joins the conditions: &#x60;and&#x60; (default, every condition holds) or &#x60;or&#x60; (at least one holds).  Lines you cannot read are left out. Returns an empty array when nothing matches; an unknown attribute type is 404 and a value the type does not allow is 400. Sorted by line name. 
     * @param searchLinesByAttributeRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The matching lines. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call searchLinesByAttributeAsync(@javax.annotation.Nonnull SearchLinesByAttributeRequest searchLinesByAttributeRequest, final ApiCallback<List<Line>> _callback) throws ApiException {

        okhttp3.Call localVarCall = searchLinesByAttributeValidateBeforeCall(searchLinesByAttributeRequest, _callback);
        Type localVarReturnType = new TypeToken<List<Line>>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for setAttributeType
     * @param attributeType  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The attribute type after set. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call setAttributeTypeCall(@javax.annotation.Nonnull AttributeType attributeType, final ApiCallback _callback) throws ApiException {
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

        Object localVarPostBody = attributeType;

        // create path and map variables
        String localVarPath = "/v2/attribute_type/set";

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
    private okhttp3.Call setAttributeTypeValidateBeforeCall(@javax.annotation.Nonnull AttributeType attributeType, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'attributeType' is set
        if (attributeType == null) {
            throw new ApiException("Missing the required parameter 'attributeType' when calling setAttributeType(Async)");
        }

        return setAttributeTypeCall(attributeType, _callback);

    }

    /**
     * Create or update a line attribute type
     * **Create** (no &#x60;id&#x60;): &#x60;name&#x60; is required; &#x60;values&#x60; is the optional list of allowed values. Creating a type whose &#x60;name&#x60; already exists in your organization returns the existing type unchanged when &#x60;values&#x60; is omitted or lists exactly the same values (so a retry is safe), and 409 otherwise; update it by &#x60;id&#x60; instead.  **Update** (with &#x60;id&#x60;): &#x60;name&#x60; renames the type (409 if another type already has that name). &#x60;values&#x60;, when present, is the complete new list of allowed values: values not in it are removed, and every line tagged with a removed value loses that tag. Omit &#x60;values&#x60; to keep them unchanged. &#x60;values: []&#x60; is rejected; delete the type instead. Values are case-sensitive and must be unique and non-empty.  Requires an organization admin token. 
     * @param attributeType  (required)
     * @return AttributeType
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The attribute type after set. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public AttributeType setAttributeType(@javax.annotation.Nonnull AttributeType attributeType) throws ApiException {
        ApiResponse<AttributeType> localVarResp = setAttributeTypeWithHttpInfo(attributeType);
        return localVarResp.getData();
    }

    /**
     * Create or update a line attribute type
     * **Create** (no &#x60;id&#x60;): &#x60;name&#x60; is required; &#x60;values&#x60; is the optional list of allowed values. Creating a type whose &#x60;name&#x60; already exists in your organization returns the existing type unchanged when &#x60;values&#x60; is omitted or lists exactly the same values (so a retry is safe), and 409 otherwise; update it by &#x60;id&#x60; instead.  **Update** (with &#x60;id&#x60;): &#x60;name&#x60; renames the type (409 if another type already has that name). &#x60;values&#x60;, when present, is the complete new list of allowed values: values not in it are removed, and every line tagged with a removed value loses that tag. Omit &#x60;values&#x60; to keep them unchanged. &#x60;values: []&#x60; is rejected; delete the type instead. Values are case-sensitive and must be unique and non-empty.  Requires an organization admin token. 
     * @param attributeType  (required)
     * @return ApiResponse&lt;AttributeType&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The attribute type after set. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<AttributeType> setAttributeTypeWithHttpInfo(@javax.annotation.Nonnull AttributeType attributeType) throws ApiException {
        okhttp3.Call localVarCall = setAttributeTypeValidateBeforeCall(attributeType, null);
        Type localVarReturnType = new TypeToken<AttributeType>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Create or update a line attribute type (asynchronously)
     * **Create** (no &#x60;id&#x60;): &#x60;name&#x60; is required; &#x60;values&#x60; is the optional list of allowed values. Creating a type whose &#x60;name&#x60; already exists in your organization returns the existing type unchanged when &#x60;values&#x60; is omitted or lists exactly the same values (so a retry is safe), and 409 otherwise; update it by &#x60;id&#x60; instead.  **Update** (with &#x60;id&#x60;): &#x60;name&#x60; renames the type (409 if another type already has that name). &#x60;values&#x60;, when present, is the complete new list of allowed values: values not in it are removed, and every line tagged with a removed value loses that tag. Omit &#x60;values&#x60; to keep them unchanged. &#x60;values: []&#x60; is rejected; delete the type instead. Values are case-sensitive and must be unique and non-empty.  Requires an organization admin token. 
     * @param attributeType  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The attribute type after set. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> The entity already exists in a shape that conflicts with the request, or a concurrent request created it and the conflict did not resolve on retry. The message says which.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call setAttributeTypeAsync(@javax.annotation.Nonnull AttributeType attributeType, final ApiCallback<AttributeType> _callback) throws ApiException {

        okhttp3.Call localVarCall = setAttributeTypeValidateBeforeCall(attributeType, _callback);
        Type localVarReturnType = new TypeToken<AttributeType>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for setLineAttributes
     * @param setLineAttributesRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The line&#39;s attributes after the change. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call setLineAttributesCall(@javax.annotation.Nonnull SetLineAttributesRequest setLineAttributesRequest, final ApiCallback _callback) throws ApiException {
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

        Object localVarPostBody = setLineAttributesRequest;

        // create path and map variables
        String localVarPath = "/v2/line_attributes/set";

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
    private okhttp3.Call setLineAttributesValidateBeforeCall(@javax.annotation.Nonnull SetLineAttributesRequest setLineAttributesRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'setLineAttributesRequest' is set
        if (setLineAttributesRequest == null) {
            throw new ApiException("Missing the required parameter 'setLineAttributesRequest' when calling setLineAttributes(Async)");
        }

        return setLineAttributesCall(setLineAttributesRequest, _callback);

    }

    /**
     * Set attribute values on a line
     * Sets attribute values on one &#x60;line&#x60; (required; by &#x60;id&#x60;, or &#x60;name&#x60; plus &#x60;factory&#x60;). Each entry of &#x60;attributes&#x60; names an attribute type (by &#x60;id&#x60; or &#x60;name&#x60;) of the line&#39;s organization and one of that type&#39;s allowed &#x60;values&#x60;; the type and value must already exist (create them with &#x60;set_attribute_type&#x60;). A line may carry several values of the same type.  &#x60;mode&#x60; decides what happens to values already on the line: - &#x60;replace_types&#x60; (default): for each attribute type mentioned in   &#x60;attributes&#x60;, the line&#39;s values of that type become exactly the ones sent;   values of types not mentioned are kept. Setting \&quot;Process Type\&quot; does not drop   an existing \&quot;Region\&quot;. - &#x60;replace_all&#x60;: &#x60;attributes&#x60; is the line&#39;s complete new set; every current   value not in it is removed. &#x60;attributes: []&#x60; clears the line. - &#x60;add&#x60;: the values are added; nothing is removed.  Every mode is idempotent. Unknown or other-organization attribute types are 404, values a type does not allow are 400 (the error lists the allowed values), and nothing is written in either case. Returns the line&#39;s complete attribute set after the change.  Requires an organization admin token and write permission on the line. 
     * @param setLineAttributesRequest  (required)
     * @return SearchLineAttributes200ResponseInner
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The line&#39;s attributes after the change. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public SearchLineAttributes200ResponseInner setLineAttributes(@javax.annotation.Nonnull SetLineAttributesRequest setLineAttributesRequest) throws ApiException {
        ApiResponse<SearchLineAttributes200ResponseInner> localVarResp = setLineAttributesWithHttpInfo(setLineAttributesRequest);
        return localVarResp.getData();
    }

    /**
     * Set attribute values on a line
     * Sets attribute values on one &#x60;line&#x60; (required; by &#x60;id&#x60;, or &#x60;name&#x60; plus &#x60;factory&#x60;). Each entry of &#x60;attributes&#x60; names an attribute type (by &#x60;id&#x60; or &#x60;name&#x60;) of the line&#39;s organization and one of that type&#39;s allowed &#x60;values&#x60;; the type and value must already exist (create them with &#x60;set_attribute_type&#x60;). A line may carry several values of the same type.  &#x60;mode&#x60; decides what happens to values already on the line: - &#x60;replace_types&#x60; (default): for each attribute type mentioned in   &#x60;attributes&#x60;, the line&#39;s values of that type become exactly the ones sent;   values of types not mentioned are kept. Setting \&quot;Process Type\&quot; does not drop   an existing \&quot;Region\&quot;. - &#x60;replace_all&#x60;: &#x60;attributes&#x60; is the line&#39;s complete new set; every current   value not in it is removed. &#x60;attributes: []&#x60; clears the line. - &#x60;add&#x60;: the values are added; nothing is removed.  Every mode is idempotent. Unknown or other-organization attribute types are 404, values a type does not allow are 400 (the error lists the allowed values), and nothing is written in either case. Returns the line&#39;s complete attribute set after the change.  Requires an organization admin token and write permission on the line. 
     * @param setLineAttributesRequest  (required)
     * @return ApiResponse&lt;SearchLineAttributes200ResponseInner&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The line&#39;s attributes after the change. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<SearchLineAttributes200ResponseInner> setLineAttributesWithHttpInfo(@javax.annotation.Nonnull SetLineAttributesRequest setLineAttributesRequest) throws ApiException {
        okhttp3.Call localVarCall = setLineAttributesValidateBeforeCall(setLineAttributesRequest, null);
        Type localVarReturnType = new TypeToken<SearchLineAttributes200ResponseInner>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Set attribute values on a line (asynchronously)
     * Sets attribute values on one &#x60;line&#x60; (required; by &#x60;id&#x60;, or &#x60;name&#x60; plus &#x60;factory&#x60;). Each entry of &#x60;attributes&#x60; names an attribute type (by &#x60;id&#x60; or &#x60;name&#x60;) of the line&#39;s organization and one of that type&#39;s allowed &#x60;values&#x60;; the type and value must already exist (create them with &#x60;set_attribute_type&#x60;). A line may carry several values of the same type.  &#x60;mode&#x60; decides what happens to values already on the line: - &#x60;replace_types&#x60; (default): for each attribute type mentioned in   &#x60;attributes&#x60;, the line&#39;s values of that type become exactly the ones sent;   values of types not mentioned are kept. Setting \&quot;Process Type\&quot; does not drop   an existing \&quot;Region\&quot;. - &#x60;replace_all&#x60;: &#x60;attributes&#x60; is the line&#39;s complete new set; every current   value not in it is removed. &#x60;attributes: []&#x60; clears the line. - &#x60;add&#x60;: the values are added; nothing is removed.  Every mode is idempotent. Unknown or other-organization attribute types are 404, values a type does not allow are 400 (the error lists the allowed values), and nothing is written in either case. Returns the line&#39;s complete attribute set after the change.  Requires an organization admin token and write permission on the line. 
     * @param setLineAttributesRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> The line&#39;s attributes after the change. </td><td>  -  </td></tr>
        <tr><td> 400 </td><td> The request is malformed. Either one of the input parameters is invalid (ParameterError body), or this endpoint does not support the combination of inputs supplied (GenericError body, error message prefixed \&quot;Unimplemented:\&quot;).  </td><td>  -  </td></tr>
        <tr><td> 401 </td><td> User has provided either no credentials or invalid credentials </td><td>  -  </td></tr>
        <tr><td> 403 </td><td> User has provided valid credentials but is not authorized to access the entity  </td><td>  -  </td></tr>
        <tr><td> 404 </td><td> Entity not found </td><td>  -  </td></tr>
        <tr><td> 409 </td><td> A {match: \&quot;unique\&quot;} was requested, but multiple entities matched the search parameters.  </td><td>  -  </td></tr>
        <tr><td> 500 </td><td> An internal server error has occurred. If reporting the error to Oden, include the ID returned in this response to aid in debugging.  </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call setLineAttributesAsync(@javax.annotation.Nonnull SetLineAttributesRequest setLineAttributesRequest, final ApiCallback<SearchLineAttributes200ResponseInner> _callback) throws ApiException {

        okhttp3.Call localVarCall = setLineAttributesValidateBeforeCall(setLineAttributesRequest, _callback);
        Type localVarReturnType = new TypeToken<SearchLineAttributes200ResponseInner>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
}
