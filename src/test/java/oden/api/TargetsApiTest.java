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

import oden.ApiException;
import oden.model.BulkSetTargetsRequest;
import oden.model.GenericError;
import oden.model.SearchLines400Response;
import oden.model.SearchLines409Response;
import oden.model.SearchLines500Response;
import oden.model.SetPerformanceTargetRequest;
import oden.model.Target;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * API tests for TargetsApi
 */
@Disabled
public class TargetsApiTest {

    private final TargetsApi api = new TargetsApi();

    /**
     * Create or update many metric targets at once
     *
     * Create or update up to 500 Targets in one request. Each item in &#x60;targets&#x60; takes the same fields as &#x60;target/set&#x60; (&#x60;line&#x60;, &#x60;metric_group&#x60;, &#x60;product&#x60;, &#x60;target_value&#x60;, &#x60;lsl&#x60;, &#x60;usl&#x60;, all required), and an existing target for the same line, metric group, and product is updated in place.  The request is **all-or-nothing**: every item is resolved and checked before anything is written, and the writes run in one transaction. If any item is invalid, refers to something that does not exist, or is on a line the caller cannot write, the request fails with that item&#39;s error, the error message names the item&#39;s index, and no target is changed.  Unlike &#x60;target/set&#x60;, this endpoint never creates products: every &#x60;product&#x60; must already exist. A product that is not yet mapped to the item&#39;s line is mapped to it as a side effect of setting the target.  Requires an organization admin with write access to every line in the request. Each item&#39;s metric group and product must belong to the same organization as its line.  The response lists the resulting targets in request order. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void bulkSetTargetsTest() throws ApiException {
        BulkSetTargetsRequest bulkSetTargetsRequest = null;
        List<Target> response = api.bulkSetTargets(bulkSetTargetsRequest);
        // TODO: test validations
    }

    /**
     * Delete a metric target
     *
     * Delete the Target for one &#x60;line&#x60;, &#x60;metric_group&#x60;, and &#x60;product&#x60;. All three are required, and each may be identified the same way as in &#x60;target/set&#x60; (any unique identifier from its &#x60;search&#x60; endpoint). &#x60;target_value&#x60;, &#x60;lsl&#x60;, &#x60;usl&#x60;, and &#x60;match&#x60; are ignored.  - The product, its mapping to the line, and the metric group are not changed. - Fails with 404 if any of the three does not exist in the line&#39;s organization, or if no target is set   for that combination. Deleting an already-deleted target therefore returns 404.  Requires an organization admin with write access to the line. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void deleteTargetTest() throws ApiException {
        Target target = null;
        Target response = api.deleteTarget(target);
        // TODO: test validations
    }

    /**
     * Search metric targets
     *
     * Search for a Target by &#x60;line&#x60;, &#x60;metric_group&#x60;, and &#x60;product&#x60;. For each of these inputs, any of their unique indentifiers (as described in their &#x60;search&#x60; endpoint) may be used. See examples. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void searchTargetsTest() throws ApiException {
        Target target = null;
        List<Target> response = api.searchTargets(target);
        // TODO: test validations
    }

    /**
     * Create or update a line&#39;s performance (rate) target for a product
     *
     * Create or update the Target for a product on the metric group a line uses for performance (its rate metric, the metric group labelled &#x60;performance&#x60; with the highest priority on that line). Use this when you know the target rate but not which metric group the line uses for it; otherwise use &#x60;target/set&#x60;.  - &#x60;line&#x60;, &#x60;product&#x60;, and &#x60;target_value&#x60; are required. - &#x60;lsl&#x60; defaults to 90% of &#x60;target_value&#x60; and &#x60;usl&#x60; to 110% of it. After defaults are applied,   &#x60;lsl &lt;&#x3D; target_value &lt;&#x3D; usl&#x60; must hold (so a negative &#x60;target_value&#x60; needs explicit limits). - The product must already exist. A product that is not yet mapped to the line is mapped to it as a   side effect. - Fails with 404 if the line has no performance metric group. - Setting the same values again changes nothing.  Requires an organization admin with write access to the line. The product must belong to the line&#39;s organization. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void setPerformanceTargetTest() throws ApiException {
        SetPerformanceTargetRequest setPerformanceTargetRequest = null;
        Target response = api.setPerformanceTarget(setPerformanceTargetRequest);
        // TODO: test validations
    }

    /**
     * Create or update a metric target
     *
     * Create or update a Target.  First the endpoint will search for a Target by &#x60;metric_group&#x60;, &#x60;product&#x60;, and &#x60;line&#x60;: - If the target does not exist a new target is created. - If the product or its mapping to the given line does not exist, they will be created. - If a target exists but with different parameters, it will be updated. - If the target exists with all the same parameters nothing is done.  &#x60;line&#x60;, &#x60;metric_group&#x60;, &#x60;product&#x60;, &#x60;target_value&#x60;, &#x60;lsl&#x60;, and &#x60;usl&#x60; are all required.  Requires an organization admin with write access to the line. The line, metric group, and product must all belong to the line&#39;s organization (the caller&#39;s organization unless the caller is an Oden admin). The product and mapping that may be created are created in that organization, on that line only. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void setTargetTest() throws ApiException {
        Target target = null;
        Target response = api.setTarget(target);
        // TODO: test validations
    }

}
