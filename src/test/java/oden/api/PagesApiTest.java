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
import oden.model.GetPageRequest;
import oden.model.Page;
import oden.model.PageComponentTemplate;
import oden.model.PageRevision;
import oden.model.PageTemplate;
import oden.model.PublishPageRequest;
import oden.model.RestorePageRevisionRequest;
import oden.model.SearchLines400Response;
import oden.model.SearchLines500Response;
import oden.model.SearchPageRevisionsRequest;
import oden.model.SearchPagesRequest;
import oden.model.SearchUnmappedTagsRequestDevicesInner;
import oden.model.SetCalculatedMetricRequestMachine;
import oden.model.SetPageRequest;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * API tests for PagesApi
 */
@Disabled
public class PagesApiTest {

    private final PagesApi api = new PagesApi();

    /**
     * Delete a page
     *
     * Deletes a page and its components. The history is kept but the page no longer appears in searches and cannot be read or restored through the API. Deleting a page that does not exist (or was already deleted) is a 404.  Requires an organization admin token. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void deletePageTest() throws ApiException {
        SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner = null;
        SearchUnmappedTagsRequestDevicesInner response = api.deletePage(searchUnmappedTagsRequestDevicesInner);
        // TODO: test validations
    }

    /**
     * Delete a page component template
     *
     * Deletes one of your organization&#39;s component templates. Pages that copied its components keep them; a &#x60;templateLink&#x60; to it no longer resolves. Global templates can only be deleted by Oden admins.  Requires an organization admin token. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void deletePageComponentTemplateTest() throws ApiException {
        SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner = null;
        SearchUnmappedTagsRequestDevicesInner response = api.deletePageComponentTemplate(searchUnmappedTagsRequestDevicesInner);
        // TODO: test validations
    }

    /**
     * Get a page&#39;s full configuration
     *
     * Returns one page with its component tree, variables and config. Identify the page by &#x60;id&#x60; or by &#x60;url_slug&#x60;.  Which revision is returned: - default: the active (published) revision, which is what users see. - &#x60;draft: true&#x60;: the most recently written revision. This is an   unpublished draft when one has been saved since the last publish,   otherwise it is the active revision. Check &#x60;status&#x60;. - &#x60;revision: N&#x60;: that revision from the page&#39;s history (see   &#x60;search_page_revisions&#x60;).  &#x60;revision&#x60; and &#x60;draft&#x60; cannot be combined. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void getPageTest() throws ApiException {
        GetPageRequest getPageRequest = null;
        Page response = api.getPage(getPageRequest);
        // TODO: test validations
    }

    /**
     * Publish a page revision
     *
     * Makes a revision the active one users see. Omit &#x60;revision&#x60; to publish the latest revision (normally the draft saved with &#x60;set_page&#x60; &#x60;as_draft: true&#x60;). Publishing the revision that is already active is a no-op that returns the page.  To bring back an older, superseded revision use &#x60;restore_page_revision&#x60; instead, which copies it into a new revision.  Requires an organization admin token. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void publishPageTest() throws ApiException {
        PublishPageRequest publishPageRequest = null;
        Page response = api.publishPage(publishPageRequest);
        // TODO: test validations
    }

    /**
     * Restore an earlier page revision
     *
     * Copies revision &#x60;revision&#x60; (metadata and component tree) into a new revision of the page. History is kept: the restored content gets the next revision number. Published immediately unless &#x60;as_draft: true&#x60;. The same dataset and template checks as &#x60;set_page&#x60; apply.  &#x60;expected_revision&#x60; works as in &#x60;set_page&#x60;.  Requires an organization admin token. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void restorePageRevisionTest() throws ApiException {
        RestorePageRevisionRequest restorePageRevisionRequest = null;
        Page response = api.restorePageRevision(restorePageRevisionRequest);
        // TODO: test validations
    }

    /**
     * Search page component templates
     *
     * Lists the reusable component subtrees available to your organization: its own and Oden&#39;s global ones (&#x60;global: true&#x60;). Filter by &#x60;id&#x60; or by &#x60;name&#x60; (case-insensitive substring).  A template&#39;s &#x60;config&#x60; is normally &#x60;{\&quot;root_id\&quot;: \&quot;...\&quot;, \&quot;components\&quot;: [{\&quot;id\&quot;, \&quot;parent_id\&quot;, \&quot;type\&quot;, \&quot;parameters\&quot;}]}&#x60;. To use one, copy its components into a page with &#x60;set_page&#x60; (new ids are fine) and optionally set &#x60;templateLink: {\&quot;templateId\&quot;: \&quot;&lt;id&gt;\&quot;}&#x60; in the root component&#39;s &#x60;parameters&#x60;. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void searchPageComponentTemplatesTest() throws ApiException {
        SetCalculatedMetricRequestMachine setCalculatedMetricRequestMachine = null;
        List<PageComponentTemplate> response = api.searchPageComponentTemplates(setCalculatedMetricRequestMachine);
        // TODO: test validations
    }

    /**
     * List a page&#39;s revisions
     *
     * Lists a page&#39;s revisions, newest first, without their components. Use &#x60;get_page&#x60; with &#x60;revision&#x60; to read one in full.  &#x60;status&#x60; is &#x60;active&#x60; for the published revision, &#x60;draft&#x60; for a revision saved as a draft and never published, and &#x60;inactive&#x60; for a revision that was active earlier and has been superseded. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void searchPageRevisionsTest() throws ApiException {
        SearchPageRevisionsRequest searchPageRevisionsRequest = null;
        List<PageRevision> response = api.searchPageRevisions(searchPageRevisionsRequest);
        // TODO: test validations
    }

    /**
     * Search page templates
     *
     * Lists the whole-page templates available to your organization: its own and Oden&#39;s global ones (&#x60;global: true&#x60;). Filter by &#x60;id&#x60; or by &#x60;name&#x60; (case-insensitive substring). Read-only. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void searchPageTemplatesTest() throws ApiException {
        SetCalculatedMetricRequestMachine setCalculatedMetricRequestMachine = null;
        List<PageTemplate> response = api.searchPageTemplates(setCalculatedMetricRequestMachine);
        // TODO: test validations
    }

    /**
     * Search Page Builder pages
     *
     * Lists your organization&#39;s Page Builder pages (the successor to dashboards). Returns metadata only; use &#x60;get_page&#x60; for a page&#39;s components, variables and config.  Every filter is optional and they combine with AND: &#x60;id&#x60; and &#x60;url_slug&#x60; match exactly, &#x60;name&#x60; is a case-insensitive substring match, &#x60;label&#x60; matches any label value. Results are sorted by name.  Any user of the organization can read its pages. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void searchPagesTest() throws ApiException {
        SearchPagesRequest searchPagesRequest = null;
        List<Page> response = api.searchPages(searchPagesRequest);
        // TODO: test validations
    }

    /**
     * Create a page, or save a new revision of one
     *
     * **Create** (no &#x60;id&#x60;): &#x60;name&#x60; and &#x60;url_slug&#x60; are required. The page is created in your organization and published immediately; &#x60;as_draft&#x60; and &#x60;expected_revision&#x60; are not accepted on create.  **Update** (with &#x60;id&#x60;): writes a new revision. Fields you omit keep their current value. With &#x60;as_draft: true&#x60; the revision is saved as a draft that users do not see until &#x60;publish_page&#x60;; drafts are based on the latest revision. Without it the revision is published immediately and is based on the active revision (an unpublished draft is left in history, not merged).  &#x60;components&#x60;, when sent, is the **whole** component tree and replaces the previous one; omit it to keep the current tree. To change one component, read the page with &#x60;get_page&#x60;, edit the tree, and send it back. An empty list is rejected.  Component ids: keep the &#x60;id&#x60; of components already on the page. For new components use a placeholder such as &#x60;\&quot;new:tile-1\&quot;&#x60; and refer to it from &#x60;parent_id&#x60; or from inside other components&#39; &#x60;parameters&#x60; (e.g. &#x60;childOrder&#x60;, layout entries); the server replaces it with a new UUID everywhere it appears as a whole string or object key, so pick a placeholder that is not otherwise used in &#x60;parameters&#x60;. Any id that is not already on this page is treated as a placeholder. The response carries the final ids. Every &#x60;parent_id&#x60; must name another component in the request.  Datasets: every &#x60;datasetId&#x60; inside component &#x60;parameters&#x60; must be the id of an OQL macro of the page&#39;s organization or a global macro, and every &#x60;templateLink.templateId&#x60; must be a component template of the page&#39;s organization or a global one.  &#x60;expected_revision&#x60; enables optimistic concurrency: the write is refused with 409 when the page&#39;s latest revision is not that number. The check runs just before the write and is not atomic with it.  Requires an organization admin token. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void setPageTest() throws ApiException {
        SetPageRequest setPageRequest = null;
        Page response = api.setPage(setPageRequest);
        // TODO: test validations
    }

    /**
     * Create or update a page component template
     *
     * **Create** (no &#x60;id&#x60;): &#x60;name&#x60; and &#x60;config&#x60; are required. The template belongs to your organization, or is global when &#x60;global: true&#x60;.  **Update** (with &#x60;id&#x60;): fields you omit keep their current value. A template cannot move between your organization and global.  Every &#x60;datasetId&#x60; inside &#x60;config&#x60; must be an OQL macro of the template&#39;s organization or a global macro (global templates may only reference global macros).  Requires an organization admin token; global templates can only be written by Oden admins. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void setPageComponentTemplateTest() throws ApiException {
        PageComponentTemplate pageComponentTemplate = null;
        PageComponentTemplate response = api.setPageComponentTemplate(pageComponentTemplate);
        // TODO: test validations
    }

}
