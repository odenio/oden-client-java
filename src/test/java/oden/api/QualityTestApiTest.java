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
import oden.model.BulkDeleteQualityTestsRequest;
import oden.model.GenericError;
import oden.model.QualitySchema;
import oden.model.QualityTest;
import oden.model.SearchLines400Response;
import oden.model.SearchLines409Response;
import oden.model.SearchLines500Response;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * API tests for QualityTestApi
 */
@Disabled
public class QualityTestApiTest {

    private final QualityTestApi api = new QualityTestApi();

    /**
     * Delete multiple quality tests
     *
     * Bulk deletes quality tests, either: - All quality tests on a given &#x60;line&#x60; whose &#x60;timsetamp&#x60; is between &#x60;start_time&#x60; and &#x60;end_time&#x60; OR - All quality tests whose &#x60;id&#x60; is supplied  It will do one or the other, with a bias for &#x60;id&#x60;&#39;s if both are supplied. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void bulkDeleteQualityTestsTest() throws ApiException {
        BulkDeleteQualityTestsRequest bulkDeleteQualityTestsRequest = null;
        api.bulkDeleteQualityTests(bulkDeleteQualityTestsRequest);
        // TODO: test validations
    }

    /**
     * Delete a quality test
     *
     * Searches for uniqueQuality Test by:  - &#x60;id&#x60;  OR  - &#x60;interval&#x60; (of type &#x60;RUN&#x60; or &#x60;BATCH&#x60;)*  *This only work if there is a single quality test record for the interval. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void deleteQualityTestTest() throws ApiException {
        QualityTest qualityTest = null;
        api.deleteQualityTest(qualityTest);
        // TODO: test validations
    }

    /**
     * Search quality schemas for a factory
     *
     * Searches for Quality Schema[s] by:  - &#x60;factory&#x60; 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void searchQualitySchemasTest() throws ApiException {
        QualitySchema qualitySchema = null;
        api.searchQualitySchemas(qualitySchema);
        // TODO: test validations
    }

    /**
     * Search quality tests
     *
     * Searches for Quality Test[s] by:  - &#x60;id&#x60;  OR  - &#x60;interval&#x60; (of type &#x60;RUN&#x60; or &#x60;BATCH&#x60;) 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void searchQualityTestsTest() throws ApiException {
        QualityTest qualityTest = null;
        api.searchQualityTests(qualityTest);
        // TODO: test validations
    }

    /**
     * Create or update an offline quality schema
     *
     * Creates or updates a quality schema, which defines the fields of the offline quality (lab) test results sent to &#x60;set_quality_test&#x60;. A factory can have several schemas; tests reference one by its &#x60;id&#x60;.  &#x60;schema&#x60; is a JSON array (or a string containing one) of field definitions, each an object with: - &#x60;name&#x60; (required, unique): the key in the test results - &#x60;type&#x60; (required): one of &#x60;string&#x60;, &#x60;integer&#x60;, &#x60;float&#x60;, &#x60;bool&#x60;,   &#x60;object&#x60;, &#x60;array&#x60; - &#x60;label&#x60;: display name; &#x60;required&#x60;, &#x60;identifier&#x60;: booleans   (&#x60;identifier&#x60; fields together identify a test)  **Create** (no &#x60;id&#x60;): &#x60;factory&#x60; and &#x60;schema&#x60; are required. If the factory already has a schema with the same &#x60;schema&#x60; and &#x60;description&#x60;, that one is returned instead of creating a duplicate.  **Update** (with &#x60;id&#x60;, the stringified integer returned on create): &#x60;factory&#x60; is still required and must be the schema&#39;s factory. Fields you omit keep their current value.  Requires an organization admin token and write access to the factory. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void setQualitySchemaTest() throws ApiException {
        QualitySchema qualitySchema = null;
        QualitySchema response = api.setQualitySchema(qualitySchema);
        // TODO: test validations
    }

    /**
     * Create or update a quality test result
     *
     * Create or update a Quality Test record: - To update &#x60;id&#x60; must be supplied. Only the supplied fields will be updated, the rest will remain unchanged. - If &#x60;id&#x60; is not supplied, a new &#x60;quality_test_record&#x60; will be created. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void setQualityTestTest() throws ApiException {
        QualityTest qualityTest = null;
        api.setQualityTest(qualityTest);
        // TODO: test validations
    }

}
