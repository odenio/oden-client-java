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
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * API tests for OqlApi
 */
@Disabled
public class OqlApiTest {

    private final OqlApi api = new OqlApi();

    /**
     * Delete an OQL macro
     *
     * Deletes a macro by &#x60;id&#x60; (required) and returns it as it was before deletion. A macro that is still in use, for example by a page, an app, a scheduled query or an OQL-generated metric, is not deleted: the call returns a 412 that says what uses it. Remove those uses first. The revision history is kept, and &#x60;search_oql_macro_revisions&#x60; still lists it. Deleting an already deleted macro, or another organization&#39;s macro, is a 404.  Requires an organization admin token; global macros can be deleted only by Oden admins. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void deleteOqlMacroTest() throws ApiException {
        SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner = null;
        OQLMacro response = api.deleteOqlMacro(searchUnmappedTagsRequestDevicesInner);
        // TODO: test validations
    }

    /**
     * Restore an OQL macro to an earlier revision
     *
     * Writes the &#x60;name&#x60;, &#x60;expansion&#x60;, &#x60;description&#x60;, &#x60;variables&#x60;, &#x60;returns&#x60; and &#x60;update_frequency&#x60; of revision &#x60;revision&#x60; of macro &#x60;id&#x60; as a new revision, and returns the macro after the restore. Earlier revisions are untouched, so a restore can itself be undone. &#x60;forge_enabled&#x60; keeps its current value. Both &#x60;id&#x60; and &#x60;revision&#x60; are required.  A deleted macro cannot be restored (400); create a new one with &#x60;set_oql_macro&#x60; from the revision&#39;s content instead. If the restored &#x60;name&#x60; is now used by another macro of your organization, the restore is a 409.  Requires an organization admin token; global macros can be restored only by Oden admins. Another organization&#39;s macro, or a revision that does not exist, is a 404. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void restoreOqlMacroRevisionTest() throws ApiException {
        RestoreOqlMacroRevisionRequest restoreOqlMacroRevisionRequest = null;
        OQLMacro response = api.restoreOqlMacroRevision(restoreOqlMacroRevisionRequest);
        // TODO: test validations
    }

    /**
     * Run an OQL query
     *
     * Run an OQL (Oden Query Language) query.  For reference on writing OQL queries, see:  [https://platform.oden.app/knowledge/how-do-i-write-queries-in-oden-query-language-oql](https://platform.oden.app/knowledge/how-do-i-write-queries-in-oden-query-language-oql) 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void runOqlQueryTest() throws ApiException {
        OQLQuery oqLQuery = null;
        String format = null;
        api.runOqlQuery(oqLQuery, format);
        // TODO: test validations
    }

    /**
     * List an OQL macro&#39;s revisions
     *
     * Returns the revision history of one macro (&#x60;id&#x60; required), newest first, including deleted macros. Each revision carries the full macro content at that point, when it was in effect (&#x60;valid_from&#x60;/&#x60;valid_to&#x60;; &#x60;valid_to&#x60; is absent on the current revision) and who wrote it. The final revision of a deleted macro has &#x60;deleted: true&#x60;. &#x60;limit&#x60; caps how many are returned (default 20, maximum 200).  Use a &#x60;revision&#x60; number with &#x60;restore_oql_macro_revision&#x60; to roll back.  Any user of the organization may list revisions of its own and global macros; another organization&#39;s macro is a 404. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void searchOqlMacroRevisionsTest() throws ApiException {
        SearchOqlMacroRevisionsRequest searchOqlMacroRevisionsRequest = null;
        List<OQLMacroRevision> response = api.searchOqlMacroRevisions(searchOqlMacroRevisionsRequest);
        // TODO: test validations
    }

    /**
     * Search OQL macros
     *
     * Lists the OQL macros your organization can use: its own macros plus Oden&#39;s global macros (&#x60;global: true&#x60;). Filter by exact &#x60;id&#x60;, exact &#x60;name&#x60;, or a case-insensitive &#x60;name_contains&#x60; substring; omit all filters to list every macro. Filters combine with AND. No match returns an empty list.  A macro&#39;s &#x60;id&#x60; is the &#x60;datasetId&#x60; Page Builder components reference, and the &#x60;macro_id&#x60; of turbine scheduled queries. Macros with a &#x60;returns&#x60; schema (&#x60;is_dataset: true&#x60;) are usable as Page Builder datasets.  Any user of the organization may search. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void searchOqlMacrosTest() throws ApiException {
        SearchOqlMacrosRequest searchOqlMacrosRequest = null;
        List<OQLMacro> response = api.searchOqlMacros(searchOqlMacrosRequest);
        // TODO: test validations
    }

    /**
     * Create or update an OQL macro
     *
     * **Create** (no &#x60;id&#x60;): &#x60;name&#x60; and &#x60;expansion&#x60; are required. The macro is created in your organization. A name already used by another active macro of your organization is a 409; update that macro by &#x60;id&#x60; instead. Create is not idempotent: repeating it after a success returns 409.  **Update** (with &#x60;id&#x60;): fields you omit keep their current value; send &#x60;description: \&quot;\&quot;&#x60; to clear the description, and &#x60;null&#x60; for &#x60;variables&#x60;, &#x60;returns&#x60; or &#x60;update_frequency&#x60; to clear them. Every update writes a new revision (see &#x60;search_oql_macro_revisions&#x60;). Another organization&#39;s macro is reported as not found. Updating a deleted macro is a 404.  &#x60;name&#x60; is the macro&#39;s call signature, e.g. &#x60;line_oee($line_id, $start, $end)&#x60;, and &#x60;expansion&#x60; is the OQL body, with &#x60;$variable&#x60; placeholders for the parameters. The body is not executed or validated here; run it with &#x60;run_oql_query&#x60; first. When a dashboard, page or scheduled query uses the macro, it runs with the permissions of the user viewing or running it.  Requires an organization admin token. Global macros (&#x60;global: true&#x60;) can be created, updated or deleted only by Oden admins, and only Oden admins can set &#x60;forge_enabled&#x60;. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void setOqlMacroTest() throws ApiException {
        SetOqlMacroRequest setOqlMacroRequest = null;
        OQLMacro response = api.setOqlMacro(setOqlMacroRequest);
        // TODO: test validations
    }

}
