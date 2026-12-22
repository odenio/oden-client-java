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
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * API tests for DashboardsApi
 */
@Disabled
public class DashboardsApiTest {

    private final DashboardsApi api = new DashboardsApi();

    /**
     * Archive a dashboard
     *
     * Archives (deletes) a dashboard by &#x60;id&#x60; together with all its modules, and returns the dashboard as it was. Its history is kept. Archiving a dashboard that is already archived is reported as not found.  Requires an organization admin token. You can only archive a private dashboard if you created it. A dashboard of another organization is reported as not found. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void archiveDashboardTest() throws ApiException {
        SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner = null;
        Dashboard response = api.archiveDashboard(searchUnmappedTagsRequestDevicesInner);
        // TODO: test validations
    }

    /**
     * Clone a dashboard into your organization
     *
     * Creates a new dashboard in your organization that copies every module (OQL and legacy) of &#x60;source_dashboard_id&#x60;. The source must be a dashboard you can read with &#x60;get_dashboard&#x60;. The copy always belongs to your organization and you are its creator. Each call creates a new dashboard; it is not idempotent.  Required: &#x60;source_dashboard_id&#x60;, &#x60;name&#x60;. Optional: - &#x60;num_columns&#x60; (1-3), &#x60;description&#x60;, &#x60;variables&#x60;: copied from the   source when omitted. - &#x60;private&#x60; (default false). - &#x60;usergroup_ids&#x60;: teams that can see the copy; each must be a user   group of your organization. - &#x60;module_name_replacements&#x60;: renames copied modules, keyed by the   exact source module name. Module OQL is copied unchanged.  Requires an organization admin token. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void cloneDashboardTest() throws ApiException {
        CloneDashboardRequest cloneDashboardRequest = null;
        Dashboard response = api.cloneDashboard(cloneDashboardRequest);
        // TODO: test validations
    }

    /**
     * Create an empty dashboard
     *
     * Creates a new dashboard with no modules in your organization, with you as its creator. Add modules with &#x60;create_dashboard_module&#x60;; to copy an existing dashboard use &#x60;clone_dashboard&#x60;. Each call creates a new dashboard; it is not idempotent.  Required: &#x60;name&#x60;. Optional: &#x60;description&#x60;, &#x60;private&#x60; (default false), &#x60;num_columns&#x60; (1-3, default 2), &#x60;variables&#x60;, and &#x60;usergroup_ids&#x60; (teams that can see it; each must be a user group of your organization).  Requires an organization admin token. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void createDashboardTest() throws ApiException {
        CreateDashboardRequest createDashboardRequest = null;
        Dashboard response = api.createDashboard(createDashboardRequest);
        // TODO: test validations
    }

    /**
     * Add an OQL module to a dashboard
     *
     * Adds a new OQL (v2) module to an existing dashboard. Each call creates a new module; it is not idempotent. Validate the OQL with &#x60;run_oql_query&#x60; first.  Required: &#x60;dashboard_id&#x60;, &#x60;name&#x60;, &#x60;statement&#x60;, &#x60;visualization&#x60;. Layout: &#x60;row&#x60; (default 0), &#x60;col&#x60; (0-based, default 0) and &#x60;num_columns&#x60; (default 1) must fit the dashboard&#39;s column count: &#x60;col &lt; dashboard.num_columns&#x60; and &#x60;col + num_columns &lt;&#x3D; dashboard.num_columns&#x60;. &#x60;options&#x60; is the visualization&#39;s options, as a JSON object or a JSON-encoded string.  Requires an organization admin token. You can only change a private dashboard if you created it. &#x60;question&#x60; and &#x60;interpretation&#x60; can only be set by Oden admins. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void createDashboardModuleTest() throws ApiException {
        CreateDashboardModuleRequest createDashboardModuleRequest = null;
        DashboardModule response = api.createDashboardModule(createDashboardModuleRequest);
        // TODO: test validations
    }

    /**
     * Delete an OQL dashboard module
     *
     * Removes an OQL (v2) module from its dashboard by &#x60;id&#x60; and returns the module as it was. The module&#39;s history is kept. Deleting a module that is already deleted, or a legacy (v1) module, is reported as not found.  Requires an organization admin token. You can only change a private dashboard if you created it. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void deleteDashboardModuleTest() throws ApiException {
        SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner = null;
        DashboardModule response = api.deleteDashboardModule(searchUnmappedTagsRequestDevicesInner);
        // TODO: test validations
    }

    /**
     * Execute a dashboard
     *
     * Execute every module in a dashboard with shared time-range and filter overrides, returning the columns and rows produced by each module.  Modules execute in parallel and are reported in the dashboard&#39;s stored module order. Per-module failures (parse, dispatch) land in the &#x60;error&#x60; field of that module&#39;s result; siblings continue to run.  Known v1 limitations: - Template variables (&#x60;{var_name}&#x60; in stored OQL) are not substituted   server-side. Modules containing unsubstituted placeholders will   fail at parse time. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void executeDashboardTest() throws ApiException {
        DashboardExecuteRequest dashboardExecuteRequest = null;
        List<DashboardExecuteResult> response = api.executeDashboard(dashboardExecuteRequest);
        // TODO: test validations
    }

    /**
     * Get a dashboard and its modules
     *
     * Returns one dashboard&#39;s metadata (name, description, column count, privacy, variables, creator) and its OQL (v2) modules with their full statement, visualization, options and grid layout. Modules are ordered top-to-bottom, left-to-right. Legacy (v1, non-OQL) modules are not included.  &#x60;dashboard.id&#x60; is required. Find it with &#x60;search_dashboards&#x60;, or in the dashboard&#39;s URL in the Oden app.  Requires an organization admin token. A dashboard of another organization is reported as not found. &#x60;question&#x60; and &#x60;interpretation&#x60; on modules are only returned to Oden admins. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void getDashboardTest() throws ApiException {
        GetDashboardRequest getDashboardRequest = null;
        Dashboard response = api.getDashboard(getDashboardRequest);
        // TODO: test validations
    }

    /**
     * List the dashboards you can see
     *
     * Lists the active dashboards of your organization that you can see, without their modules (use &#x60;get_dashboard&#x60; for those). Filter with &#x60;name_contains&#x60; (case-insensitive); omit it to list all. Results are ordered by creation time.  Visibility follows the Oden app&#39;s dashboard list: - Private dashboards are only listed for their creator. - Organization admins and Oden admins see every other dashboard. - Other users see a non-private dashboard only when it has no teams   (&#x60;usergroups&#x60;) or they belong to one of its teams.  Any user of the organization can search; reading a dashboard&#39;s modules with &#x60;get_dashboard&#x60; still requires an organization admin. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void searchDashboardsTest() throws ApiException {
        SearchDashboardsRequest searchDashboardsRequest = null;
        List<Dashboard> response = api.searchDashboards(searchDashboardsRequest);
        // TODO: test validations
    }

    /**
     * Update a dashboard&#39;s settings
     *
     * Updates a dashboard&#39;s &#x60;name&#x60;, &#x60;description&#x60;, &#x60;private&#x60;, &#x60;num_columns&#x60;, &#x60;variables&#x60; and teams (&#x60;usergroup_ids&#x60;) by &#x60;id&#x60;. Fields you omit keep their current value; &#x60;description: \&quot;\&quot;&#x60; clears the description, &#x60;usergroup_ids: []&#x60; detaches every team. Modules are not changed; use the &#x60;*_dashboard_module&#x60; endpoints for those.  &#x60;num_columns&#x60; (1-3) cannot be smaller than the columns the dashboard&#39;s modules already use (400). &#x60;usergroup_ids&#x60; must be user groups of the dashboard&#39;s organization.  Requires an organization admin token. You can only change a private dashboard if you created it. A dashboard of another organization is reported as not found. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void updateDashboardTest() throws ApiException {
        UpdateDashboardRequest updateDashboardRequest = null;
        Dashboard response = api.updateDashboard(updateDashboardRequest);
        // TODO: test validations
    }

    /**
     * Update an OQL dashboard module
     *
     * Updates an OQL (v2) module by &#x60;id&#x60;. Fields you omit keep their current value; send &#x60;description: \&quot;\&quot;&#x60; to clear the description. Legacy (v1) modules cannot be updated here and are reported as not found.  The resulting &#x60;col&#x60; / &#x60;num_columns&#x60; must fit the dashboard&#39;s column count (see &#x60;create_dashboard_module&#x60;).  Requires an organization admin token. You can only change a private dashboard if you created it. &#x60;question&#x60; and &#x60;interpretation&#x60; can only be set by Oden admins. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void updateDashboardModuleTest() throws ApiException {
        UpdateDashboardModuleRequest updateDashboardModuleRequest = null;
        DashboardModule response = api.updateDashboardModule(updateDashboardModuleRequest);
        // TODO: test validations
    }

}
