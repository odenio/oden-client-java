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
import oden.model.DeleteMetricGroupRequest;
import oden.model.GenericError;
import oden.model.MetricGroup;
import oden.model.MetricGroupMapping;
import oden.model.SearchLines400Response;
import oden.model.SearchLines409Response;
import oden.model.SearchLines500Response;
import oden.model.SetMetricGroupLabelsRequest;
import oden.model.SetMetricGroupMappingsRequest;
import oden.model.SetMetricGroupRequest;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * API tests for MetricGroupsApi
 */
@Disabled
public class MetricGroupsApiTest {

    private final MetricGroupsApi api = new MetricGroupsApi();

    /**
     * Delete a metric group
     *
     * Deletes one of your organization&#39;s metric groups, identified by &#x60;id&#x60; or by &#x60;name&#x60;. Deleting also removes every metric&#39;s mapping into the group, the group&#39;s labels, and the targets defined on it. History is kept, but there is no undelete endpoint.  Returns the group as it was before deletion. A group that does not exist (or was already deleted) is a 404.  Requires an organization admin token. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void deleteMetricGroupTest() throws ApiException {
        DeleteMetricGroupRequest deleteMetricGroupRequest = null;
        MetricGroup response = api.deleteMetricGroup(deleteMetricGroupRequest);
        // TODO: test validations
    }

    /**
     * Unmap metrics from metric groups
     *
     * Removes each &#x60;metric_id&#x60; from its &#x60;metric_group&#x60; (by &#x60;id&#x60; or &#x60;name&#x60;). The metric and the group themselves are not deleted. A metric that is not in the group is reported with &#x60;changed: false&#x60;, so calling this again is a no-op.  The same checks as &#x60;set_metric_group_mappings&#x60; apply (metric on a writable line of the group&#39;s organization), and the request is applied in one transaction. At most 500 mappings per request.  Requires an organization admin token. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void deleteMetricGroupMappingsTest() throws ApiException {
        SetMetricGroupMappingsRequest setMetricGroupMappingsRequest = null;
        List<MetricGroupMapping> response = api.deleteMetricGroupMappings(setMetricGroupMappingsRequest);
        // TODO: test validations
    }

    /**
     * Search metric groups
     *
     * Search for a specific Metric Group:  - &#x60;name&#x60; - &#x60;match: unique&#x60; or omit  OR  - &#x60;id&#x60; - &#x60;match: unique&#x60; or omit  Search for all Metric Groups: - &#x60;match: all&#x60;  Each result includes the group&#39;s current &#x60;labels&#x60;. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void searchMetricGroupsTest() throws ApiException {
        MetricGroup metricGroup = null;
        List<MetricGroup> response = api.searchMetricGroups(metricGroup);
        // TODO: test validations
    }

    /**
     * Create or update a metric group
     *
     * A metric group is your organization&#39;s name for one kind of measurement (for example \&quot;Line Speed\&quot; or \&quot;Melt Temperature\&quot;) that metrics on many lines are mapped into. Its &#x60;unit_kind_of_quantity&#x60; says what the measurement is (&#x60;VELOCITY&#x60;, &#x60;TEMPERATURE&#x60;, ...); a metric can only be mapped into a group whose kind matches the metric&#39;s unit.  **Create** (no &#x60;id&#x60;): &#x60;name&#x60; and &#x60;unit_kind_of_quantity&#x60; are required. The group is created in your organization. If your organization already has a group with exactly this &#x60;name&#x60;, it is not duplicated: with the same &#x60;unit_kind_of_quantity&#x60; it is returned (with &#x60;description&#x60; applied when you sent one), and with a different &#x60;unit_kind_of_quantity&#x60; the request is a 409. Calling create again is therefore safe.  **Update** (with &#x60;id&#x60;): fields you omit keep their current value. A group cannot be moved to another organization. Renaming onto the name of another of the organization&#39;s groups is a 409. Changing &#x60;unit_kind_of_quantity&#x60; clears the unit of every metric mapped into the group, because those units no longer match.  Labels are not changed here; use &#x60;set_metric_group_labels&#x60;. The response includes the group&#39;s current labels.  Requires an organization admin token. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void setMetricGroupTest() throws ApiException {
        SetMetricGroupRequest setMetricGroupRequest = null;
        MetricGroup response = api.setMetricGroup(setMetricGroupRequest);
        // TODO: test validations
    }

    /**
     * Replace a metric group&#39;s labels
     *
     * Labels tell the platform what a metric group means for a line, for example which group is a line&#39;s &#x60;PERFORMANCE&#x60; (speed), &#x60;PRODUCTION&#x60; (output count) or &#x60;QUALITY&#x60; measure.  **This replaces the group&#39;s whole label set.** Labels you leave out are removed, and &#x60;labels: []&#x60; clears them all. To add one label, read the current labels with &#x60;search_metric_groups&#x60; and send them back together with the new one.  &#x60;priority&#x60; is required (an integer of 1 or more) for &#x60;COST&#x60;, &#x60;COST_TARGET&#x60;, &#x60;CYCLE_TIME&#x60;, &#x60;MATERIAL&#x60;, &#x60;PERFORMANCE&#x60;, &#x60;PRODUCTION&#x60; and &#x60;QUALITY&#x60;, and optional for the others. When a line has metrics in several groups with the same label, the group with the lowest priority number wins. Within an organization each (label, priority) pair can be held by only one group; taking a pair another group holds is a 409 that names that group.  Requires an organization admin token. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void setMetricGroupLabelsTest() throws ApiException {
        SetMetricGroupLabelsRequest setMetricGroupLabelsRequest = null;
        MetricGroup response = api.setMetricGroupLabels(setMetricGroupLabelsRequest);
        // TODO: test validations
    }

    /**
     * Map metrics into metric groups
     *
     * Maps each &#x60;metric_id&#x60; into its &#x60;metric_group&#x60; (by &#x60;id&#x60; or &#x60;name&#x60;). A metric may belong to several groups; existing mappings are kept and reported with &#x60;changed: false&#x60;, so calling this again is a no-op.  Every metric must be an active metric on a line of the group&#39;s organization that you can write to, and a metric that has a unit must have one whose kind matches the group&#39;s &#x60;unit_kind_of_quantity&#x60;. The whole request is checked before anything is written, then applied in one transaction: either every mapping is made or none is. At most 500 mappings per request.  Requires an organization admin token. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void setMetricGroupMappingsTest() throws ApiException {
        SetMetricGroupMappingsRequest setMetricGroupMappingsRequest = null;
        List<MetricGroupMapping> response = api.setMetricGroupMappings(setMetricGroupMappingsRequest);
        // TODO: test validations
    }

}
