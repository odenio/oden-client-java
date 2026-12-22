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
import oden.model.ScrapCode;
import oden.model.ScrapYieldSchema;
import oden.model.SearchLines400Response;
import oden.model.SearchLines409Response;
import oden.model.SearchLines500Response;
import oden.model.SearchScrapCodesRequest;
import oden.model.SearchScrapYieldRequest;
import oden.model.SetScrapCodesRequest;
import oden.model.SetScrapYieldRequest;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * API tests for ScrapYieldDataApi
 */
@Disabled
public class ScrapYieldDataApiTest {

    private final ScrapYieldDataApi api = new ScrapYieldDataApi();

    /**
     * Delete a scrap/yield record
     *
     * Deletes Scrap Yield record by ID and line 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void deleteScrapYieldTest() throws ApiException {
        SearchScrapYieldRequest searchScrapYieldRequest = null;
        api.deleteScrapYield(searchScrapYieldRequest);
        // TODO: test validations
    }

    /**
     * Delete a factory&#39;s scrap/yield schema
     *
     * Deletes the factory&#39;s scrap/yield schema, identified by &#x60;factory&#x60; or by schema &#x60;id&#x60;. Scrap/yield records already sent are kept, but the factory has no schema to read new ones until another is set. Returns the deleted schema; deleting a factory with no schema is a 404.  Requires an organization admin token and write access to the factory. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void deleteScrapYieldSchemaTest() throws ApiException {
        ScrapYieldSchema scrapYieldSchema = null;
        ScrapYieldSchema response = api.deleteScrapYieldSchema(scrapYieldSchema);
        // TODO: test validations
    }

    /**
     * Search a factory&#39;s scrap codes
     *
     * Lists the scrap codes (scrap reasons) defined for a factory, sorted by &#x60;code&#x60;. &#x60;factory&#x60; is required; optionally filter by exact &#x60;code&#x60; or &#x60;display_name&#x60;. Returns an empty list when nothing matches.  Requires read access to the factory. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void searchScrapCodesTest() throws ApiException {
        SearchScrapCodesRequest searchScrapCodesRequest = null;
        List<ScrapCode> response = api.searchScrapCodes(searchScrapCodesRequest);
        // TODO: test validations
    }

    /**
     * Search scrap/yield records
     *
     * Searches for scrap/yield records for a given Interval 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void searchScrapYieldTest() throws ApiException {
        SearchScrapYieldRequest searchScrapYieldRequest = null;
        api.searchScrapYield(searchScrapYieldRequest);
        // TODO: test validations
    }

    /**
     * Get a factory&#39;s scrap/yield schema
     *
     * Returns the scrap/yield schema that tells Oden how to read the &#x60;raw_data&#x60; of scrap/yield records sent to &#x60;set_scrap_yield&#x60;. A factory has at most one active schema.  Identify it by &#x60;factory&#x60; (by &#x60;id&#x60; or &#x60;name&#x60;) or by the schema &#x60;id&#x60;. Searching by factory returns an empty list when the factory has no schema; an unknown schema &#x60;id&#x60; is a 404.  Requires read access to the factory. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void searchScrapYieldSchemasTest() throws ApiException {
        ScrapYieldSchema scrapYieldSchema = null;
        List<ScrapYieldSchema> response = api.searchScrapYieldSchemas(scrapYieldSchema);
        // TODO: test validations
    }

    /**
     * Create scrap codes for a factory
     *
     * Ensures each listed scrap code exists in the factory, creating the missing ones. Idempotent: a code that already exists is returned as it is, and its &#x60;display_name&#x60; is NOT changed (renaming existing codes is not supported). Codes not in the list are left alone.  &#x60;factory&#x60; and at least one entry in &#x60;scrap_codes&#x60; are required; each entry needs a non-empty &#x60;code&#x60;, unique within the request (at most 500 per call). The scrap code values in scrap/yield &#x60;raw_data&#x60; (see &#x60;scrap_code_json_path&#x60; on the factory&#39;s scrap/yield schema) refer to &#x60;code&#x60;.  Requires an organization admin token and write access to the factory. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void setScrapCodesTest() throws ApiException {
        SetScrapCodesRequest setScrapCodesRequest = null;
        List<ScrapCode> response = api.setScrapCodes(setScrapCodesRequest);
        // TODO: test validations
    }

    /**
     * Create or update a scrap/yield record
     *
     * Uploads scrap or yield raw data.  Notes:  - If &#x60;id&#x60; is provided the existing Scrap/Yield record will be updated.  - If &#x60;id&#x60; is omitted a new Scrap/Yield record will be created.  - The scrap yield for an interval is an aggregate of all scrap yield raw data records associated with that interval     - Therefore, multiple scrap yield records can exist for a single interval, each contributing to the \&quot;aggregate\&quot; (i.e. sum total) scrap/yield of that interval  - Changing an aggregate can be done by either adding another record with an offset, or updating an existing record.     - Example: If you have 3 scrap records in an interval: 50 50 50 &#x3D; 150 and want to make the aggregate 100 for a given interval, either update one of the existing scrap records from 50 -&gt; 0, or add a new one with value -50  - Duplicate keys should be avoided, see Schema docs above for details. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void setScrapYieldTest() throws ApiException {
        SetScrapYieldRequest setScrapYieldRequest = null;
        String pattern = null;
        api.setScrapYield(setScrapYieldRequest, pattern);
        // TODO: test validations
    }

    /**
     * Create or update a factory&#39;s scrap/yield schema
     *
     * Configures how scrap/yield &#x60;raw_data&#x60; is read for a factory. A factory has at most one schema, so this is an upsert keyed on the factory.  - &#x60;scrap_json_path&#x60; / &#x60;yield_json_path&#x60;: the top-level key in   &#x60;raw_data&#x60; holding the scrap / yield amount, e.g. &#x60;scrap&#x60; for   &#x60;{\&quot;scrap\&quot;: 12.5, \&quot;yield\&quot;: 300}&#x60;. This is a plain key name, not a   JSONPath expression (no &#x60;$.&#x60;), and nested keys are not supported. - &#x60;scrap_code_json_path&#x60;: optional top-level key holding the scrap code   (reason); send an empty string to clear it. - &#x60;scrap_conversion_factor&#x60; / &#x60;yield_conversion_factor&#x60;: multipliers   (greater than 0) applied to the raw amounts. - &#x60;scrap_unit&#x60; / &#x60;yield_unit&#x60;: the unit of the converted amounts, by   &#x60;id&#x60;. Unit ids are not validated against the unit catalog.  **Create** (the factory has no schema yet): &#x60;factory&#x60; and every field above except &#x60;scrap_code_json_path&#x60; are required.  **Update** (the factory already has a schema, or &#x60;id&#x60; is given): fields you omit keep their current value. A schema cannot be moved to another factory. Sending the current values again is a no-op.  Requires an organization admin token and write access to the factory. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void setScrapYieldSchemaTest() throws ApiException {
        ScrapYieldSchema scrapYieldSchema = null;
        ScrapYieldSchema response = api.setScrapYieldSchema(scrapYieldSchema);
        // TODO: test validations
    }

}
