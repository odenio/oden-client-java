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
import oden.model.Device;
import oden.model.Factory;
import oden.model.GenericError;
import oden.model.Line;
import oden.model.Machine;
import oden.model.SearchDevicesRequest;
import oden.model.SearchLines400Response;
import oden.model.SearchLines409Response;
import oden.model.SearchLines500Response;
import oden.model.SearchMachinesRequest;
import oden.model.SetDeviceRequest;
import oden.model.SetFactoryRequest;
import oden.model.SetLineRequest;
import oden.model.SetMachineRequest;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * API tests for MachineGroupsApi
 */
@Disabled
public class MachineGroupsApiTest {

    private final MachineGroupsApi api = new MachineGroupsApi();

    /**
     * Search devices
     *
     * Returns devices (the data sources machines read tags from) in your organization. Filter by &#x60;id&#x60;, by &#x60;factory&#x60; (by &#x60;id&#x60; or &#x60;name&#x60;), or by &#x60;display_name&#x60;; omit all to list every device you can read. Devices in factories you cannot read are left out of an unfiltered listing. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void searchDevicesTest() throws ApiException {
        SearchDevicesRequest searchDevicesRequest = null;
        List<Device> response = api.searchDevices(searchDevicesRequest);
        // TODO: test validations
    }

    /**
     * Search factories
     *
     * Search for a specific Factory by a unique indentifier: - &#x60;name&#x60; - &#x60;match: unique&#x60; or omit  OR  - &#x60;id&#x60; - &#x60;match: unique&#x60; or omit  Search for all factories: - &#x60;match: all&#x60; 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void searchFactoriesTest() throws ApiException {
        Factory factory = null;
        List<Factory> response = api.searchFactories(factory);
        // TODO: test validations
    }

    /**
     * Search production lines
     *
     * Search for specific Line by any Line identifier. Either: - &#x60;id&#x60; - &#x60;match: unique&#x60; or omit  OR - &#x60;factory&#x60;   - &#x60;name&#x60; or &#x60;id&#x60; - line &#x60;name&#x60; - &#x60;match: unique&#x60; or omit  Search for all Lines for a given Factory: - &#x60;factory&#x60;   - &#x60;name&#x60; or &#x60;id&#x60; - &#x60;match: all&#x60; 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void searchLinesTest() throws ApiException {
        Line line = null;
        List<Line> response = api.searchLines(line);
        // TODO: test validations
    }

    /**
     * List the machines on a line
     *
     * Returns the machines on &#x60;line&#x60; (required; by &#x60;id&#x60;, or by &#x60;name&#x60; and &#x60;factory&#x60;), each with the device it reads from. Filter by machine &#x60;id&#x60; or &#x60;name&#x60;; omit both to list all. Requires read access to the line. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void searchMachinesTest() throws ApiException {
        SearchMachinesRequest searchMachinesRequest = null;
        List<Machine> response = api.searchMachines(searchMachinesRequest);
        // TODO: test validations
    }

    /**
     * Create or update a device
     *
     * Requires an Oden admin token. Writes the device record and its configuration file; it does not provision cloud resources.  **Create** (no &#x60;id&#x60;): &#x60;factory&#x60; (by &#x60;id&#x60; or &#x60;name&#x60;) and &#x60;display_name&#x60; are required. &#x60;customer_slug&#x60; and &#x60;site_slug&#x60; default to the organization and factory names. A device with the same &#x60;display_name&#x60; already in the factory is a 409 naming the existing id.  **Update** (with &#x60;id&#x60;): omitted, empty or zero fields keep their current value, so &#x60;edge_address&#x60;, &#x60;port&#x60; and &#x60;batch_size&#x60; cannot be cleared. A device never changes factory (&#x60;factory&#x60;, if sent, must be its current factory) and its slugs cannot be changed. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void setDeviceTest() throws ApiException {
        SetDeviceRequest setDeviceRequest = null;
        Device response = api.setDevice(setDeviceRequest);
        // TODO: test validations
    }

    /**
     * Create or update a factory
     *
     * **Create** (no &#x60;id&#x60;): requires an Oden admin token. &#x60;name&#x60; and &#x60;timezone&#x60; (an IANA zone such as &#x60;America/New_York&#x60;) are required; &#x60;visible&#x60; defaults to true. The factory is created in your organization, or in &#x60;organization_id&#x60; when given. A factory with the same &#x60;name&#x60; already in that organization is a 409 naming the existing id, so a retried create never makes a duplicate.  **Update** (with &#x60;id&#x60;): requires an organization admin of the factory&#39;s organization (or an Oden admin) with write access to the factory. Fields you omit keep their current value; send &#x60;secondary_name: \&quot;\&quot;&#x60; to clear it. A factory never changes organization: &#x60;organization_id&#x60;, if sent on update, must equal the factory&#39;s current organization.  Set &#x60;visible: false&#x60; to hide a factory instead of deleting it. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void setFactoryTest() throws ApiException {
        SetFactoryRequest setFactoryRequest = null;
        Factory response = api.setFactory(setFactoryRequest);
        // TODO: test validations
    }

    /**
     * Create or update a production line
     *
     * Requires an organization admin token (or an Oden admin).  **Create** (no &#x60;id&#x60;): &#x60;name&#x60; and &#x60;factory&#x60; (by &#x60;id&#x60;, or by &#x60;name&#x60; within your organization) are required. The factory must belong to your organization and you need write access to it. &#x60;visible&#x60; defaults to true and each workflow (&#x60;workflow_runs&#x60;, &#x60;workflow_batches&#x60;, &#x60;workflow_states&#x60;) defaults to &#x60;off&#x60;. A line with the same &#x60;name&#x60; already in that factory is a 409 naming the existing id.  **Update** (with &#x60;id&#x60;): you need write access to the line. Fields you omit keep their current value; send &#x60;secondary_name: \&quot;\&quot;&#x60; to clear it. Sending a different &#x60;factory&#x60; moves the line, which is only allowed to another factory of the same organization; a line never changes organization.  Workflows: &#x60;auto&#x60; lets Oden&#39;s workflows create the intervals, &#x60;manual&#x60; means they are entered by hand or through the API, &#x60;off&#x60; disables them. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void setLineTest() throws ApiException {
        SetLineRequest setLineRequest = null;
        Line response = api.setLine(setLineRequest);
        // TODO: test validations
    }

    /**
     * Create or update a machine on a line
     *
     * Requires an organization admin token (or an Oden admin) and write access to &#x60;line&#x60;, which is required (by &#x60;id&#x60;, or by &#x60;name&#x60; and &#x60;factory&#x60;).  &#x60;device&#x60; (by &#x60;id&#x60;, or by &#x60;display_name&#x60; within the line&#39;s factory) is the device the machine reads from; it must be in the same factory as the line.  **Create** (no &#x60;id&#x60;): &#x60;name&#x60; and &#x60;device&#x60; are required. A machine with the same &#x60;name&#x60; already on the line is a 409 naming the existing id.  **Update** (with &#x60;id&#x60;): the machine must belong to the same organization as &#x60;line&#x60;. Omitted &#x60;name&#x60; and &#x60;device&#x60; keep their current value. If &#x60;line&#x60; differs from the machine&#39;s current line the machine moves there, which also needs write access to the current line. Switching to a device with a different tag schema is refused. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void setMachineTest() throws ApiException {
        SetMachineRequest setMachineRequest = null;
        Machine response = api.setMachine(setMachineRequest);
        // TODO: test validations
    }

}
