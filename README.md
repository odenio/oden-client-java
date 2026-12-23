# openapi-java-client

Oden API
- API version: 2.0.0
  - Build date: 2026-12-23T19:07:32.365219871Z[Etc/UTC]
  - Generator version: 7.23.0

The Oden Private Partner API exposes RESTful API endpoints for clients to get, create and update data on the Oden Platform.

The API is based on the OpenAPI 3.0 specification.
### Current Version
The URL, and host, for the current version is [https://api.oden.app/v2](https://api.oden.app/v2).

### Oden's Data Model
- **Organization**: This represents the Organization registered as an Oden customer. An organization has an associated collection of users, factories, lines, etc. This is the entity a specific authentication token is associated with.
- **Asset** or **Machinegroup**: Assets, or machinegroups, are collections of machines, which may either be a **Factory** or a **Line**:
  - **Factory**: Factories are collections of lines, representing a particular manufacturing location.
    - **Line**: Lines are collections of machines, often representing a particular production line. Lines may also have **Products** mapped to them, indicating what is currently being manufactured by the specific line.
      - **Machine**: Machines are the physical machines that make up a line
- **Product**: Products capture what entities a manufacturer produces
- **Interval**: An interval is a period of time that takes place on a manufacturing line and expresses some business concern. It's Oden's way of making metrics aggregatable, traceable, and relatable to a manufacturer.
  - **Run**: A run is a production interval that labels a period of production as being work on some single product
  - **Batch**: A batch is a production interval that represents a portion of a particular run
  - **State**: A state is an interval that tracks the availability or utilization of a line
    - **State Category**: A state category describes what state a line is in - such as ex. uptime, downtime, scrapping, etc.
    - **State Reason**: A state reason describes why a line is in a particular state - such as \"maintenance\" being a reason for the category \"downtime\".
  - **Custom**: A custom interval can track any other type of interval-based data a manufacturer might want to analyze. These are created on a per-factory basis.
- **Target**: Targets specify values and upper/lower thresholds for metrics when specific products are running on specific lines
- **Scrap/Yield**: Scrap/yield output specifies amount of produced product on a line during either a run or batch interval. Oden will categorize all output as either scrap or yield - as specified by the Scrap Yield Schema for a given factory. If you have other categories, like rework/blocked/off-grade, you must choose between categorizing those amounts as either good or bad production by specifying as scrap or yield. Clients may also add scrap codes (i.e., reasons) to a given Scrap Yield Data entry.
  - **Scrap Code**: A scrap code is a code that explains the reason for a scrap/yield raw data input - such as \"Rework\"
- **Quality Test**: Quality Tests are results of quality assurance tests done on site, and uploaded to Oden. They may be attached to a single Batch or Run.
- **Metric**: Known in factories as \"tags\", metrics are the raw data that is collected by Oden from the machines and devices on the factory floor.
- **Metric Group**: Metric groups are metrics that represent the same thing across different lines. They provide common display names for tags and allow labeling groups of tags as measuring key types of data like performance or production.
- **Maintenance Work Order**: A maintenance work order can be used to track work orders maintained in MaintainX and associate them with an Oden line. 

### Best Practices
Under the current implementation, the Oden API does not rate limit requests from clients.

However, rate limiting will be introduced in the near future and it is recommended that users design their API
clients to not exceed a request rate of **one per second**.

### Schema
All v2 API access is over HTTPS and accessed from https://api.oden.app/v2
All data is sent and received as JSON.

API requests with duplicate keys will process only the data for the first key detected and ignore the rest, so it's not recommended. Batching multiple messages in this way is currently not possible.
  - Example of duplicate key in JSON: {\"raw_data\":{\"scrap\":\"10\",\"scrap\":\"100\"}}

All timestamps are returned in [ISO 8601](https://en.wikipedia.org/wiki/ISO_8601#Times) format:

  `YYYY-MM-DDTHH:MM:SSZ`

All durations are returned in [ISO 8601](https://en.wikipedia.org/wiki/ISO_8601#Times) format with the largest unit of time being the hour:

   `PT[n]H[n]M[n]S`

All timestamps sent to the API in POST requests should be in ISO 8601 format.
### HTTP Verbs
The ONLY HTTP call type (sometimes called *verb* or *method*) used within Oden's API is **POST**.
There are three actions supported via a **POST**; call, search, set, and delete, together supporting CRUD operations;
  - **search** requests are used to search for and *read* objects in the Oden Platform
      - All Oden Objects may be uniquely identified by some combination of, or a single, parameter.
        - Ex a `line` my be identified by either:
          - `id`
          - `name` AND `factory`
  - **set** requests are used to *create* or *update* objects
  - **delete** requests are used to *delete* objects. If a delete endpoint is not yet implemented for a given object, users may choose to update the values of a specific entity to null or 0 values.

### URI Components
All endpoints may be accessed with the URI pattern:
`https://api.oden.app/v2/{object}/{action}`

Where:
  - `object` is the name of the object being requested:
       - `factory`, `quality_test`, `interval`, `line`, etc...
  - `action` is the name of the action being requested
    - `search` , `set` , `delete`

e.g. `https://api.oden.app/v2/factory/search`

# Authentication
Clients can authenticate through the v2 API using a Token provided by Oden. Tokens are opaque strings similar to
[Bearer](https://swagger.io/docs/specification/authentication/bearer-authentication/) tokens that the client must
pass in the [HTTP Authorization request header](https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Authorization) in every request.
The syntax is as follows:

`Authorization: <type> <credentials>`

Where \\<type\\> is \"Token\" and \\<credentials\\> is the Token string. For example:

`Authorization: Token tokenStringProvidedByOden`

Authenticating with an invalid Token will return `401 Unauthorized Error`.

Authenticating with a Token that is not authorized to read requested data will return `403 Forbidden Error`.

Some endpoints may require requests to be broken out by machinegroup (i.e., line or factory) and the number of
requests would scale accordingly. This multiplicity should be taken into consideration when deciding on the
frequency the API client makes requests to the Oden endpoints.

To authenticate in this [UI](https://api.oden.app/v2/ui/), click the Lock icon, and copy/paste the token into the Authorize box.


  For more information, please visit [https://oden.io/contact/](https://oden.io/contact/)

*Automatically generated by the [OpenAPI Generator](https://openapi-generator.tech)*


## Requirements

Building the API client library requires:
1. Java 1.8+
2. Maven (3.8.3+)/Gradle (7.2+)

## Installation

To install the API client library to your local Maven repository, simply execute:

```shell
mvn clean install
```

To deploy it to a remote Maven repository instead, configure the settings of the repository and execute:

```shell
mvn clean deploy
```

Refer to the [OSSRH Guide](http://central.sonatype.org/pages/ossrh-guide.html) for more information.

### Maven users

Add this dependency to your project's POM:

```xml
<dependency>
  <groupId>org.openapitools</groupId>
  <artifactId>openapi-java-client</artifactId>
  <version>2.0.0</version>
  <scope>compile</scope>
</dependency>
```

### Gradle users

Add this dependency to your project's build file:

```groovy
  repositories {
    mavenCentral()     // Needed if the 'openapi-java-client' jar has been published to maven central.
    mavenLocal()       // Needed if the 'openapi-java-client' jar has been published to the local maven repo.
  }

  dependencies {
     implementation "org.openapitools:openapi-java-client:2.0.0"
  }
```

### Others

At first generate the JAR by executing:

```shell
mvn clean package
```

Then manually install the following JARs:

* `target/openapi-java-client-2.0.0.jar`
* `target/lib/*.jar`

## Getting Started

Please follow the [installation](#installation) instruction and execute the following Java code:

```java

// Import classes:
import oden.ApiClient;
import oden.ApiException;
import oden.Configuration;
import oden.auth.*;
import oden.model.*;
import oden.api.ActionSchemasApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api.oden.app");
    
    // Configure API key authorization: APIKeyAuth
    ApiKeyAuth APIKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("APIKeyAuth");
    APIKeyAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //APIKeyAuth.setApiKeyPrefix("Token");

    ActionSchemasApi apiInstance = new ActionSchemasApi(defaultClient);
    SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner = new SearchUnmappedTagsRequestDevicesInner(); // SearchUnmappedTagsRequestDevicesInner | 
    try {
      ActionSchema result = apiInstance.deleteActionSchema(searchUnmappedTagsRequestDevicesInner);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ActionSchemasApi#deleteActionSchema");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}

```

## Documentation for API Endpoints

All URIs are relative to *https://api.oden.app*

Class | Method | HTTP request | Description
------------ | ------------- | ------------- | -------------
*ActionSchemasApi* | [**deleteActionSchema**](docs/ActionSchemasApi.md#deleteActionSchema) | **POST** /v2/action_schema/delete | Delete an action schema
*ActionSchemasApi* | [**restoreActionSchemaRevision**](docs/ActionSchemasApi.md#restoreActionSchemaRevision) | **POST** /v2/action_schema_revision/restore | Restore an action schema to an earlier revision
*ActionSchemasApi* | [**searchActionSchemaRevisions**](docs/ActionSchemasApi.md#searchActionSchemaRevisions) | **POST** /v2/action_schema_revision/search | List an action schema&#39;s revisions
*ActionSchemasApi* | [**searchActionSchemas**](docs/ActionSchemasApi.md#searchActionSchemas) | **POST** /v2/action_schema/search | Search action schemas
*ActionSchemasApi* | [**setActionSchema**](docs/ActionSchemasApi.md#setActionSchema) | **POST** /v2/action_schema/set | Create or update an action schema
*AlertsApi* | [**disableAlert**](docs/AlertsApi.md#disableAlert) | **POST** /v2/alert/disable | Disable a threshold alert
*AlertsApi* | [**searchAlerts**](docs/AlertsApi.md#searchAlerts) | **POST** /v2/alert/search | Search threshold alerts
*AlertsApi* | [**setAlert**](docs/AlertsApi.md#setAlert) | **POST** /v2/alert/set | Create or update a threshold alert
*CalculatedMetricsApi* | [**deleteCalculatedMetric**](docs/CalculatedMetricsApi.md#deleteCalculatedMetric) | **POST** /v2/calculated_metric/delete | Delete a calculated metric
*CalculatedMetricsApi* | [**searchCalculatedMetrics**](docs/CalculatedMetricsApi.md#searchCalculatedMetrics) | **POST** /v2/calculated_metric/search | Search calculated metrics on a line
*CalculatedMetricsApi* | [**setCalculatedMetric**](docs/CalculatedMetricsApi.md#setCalculatedMetric) | **POST** /v2/calculated_metric/set | Create or update a calculated metric
*DashboardsApi* | [**archiveDashboard**](docs/DashboardsApi.md#archiveDashboard) | **POST** /v2/dashboard/archive | Archive a dashboard
*DashboardsApi* | [**cloneDashboard**](docs/DashboardsApi.md#cloneDashboard) | **POST** /v2/dashboard/clone | Clone a dashboard into your organization
*DashboardsApi* | [**createDashboard**](docs/DashboardsApi.md#createDashboard) | **POST** /v2/dashboard/create | Create an empty dashboard
*DashboardsApi* | [**createDashboardModule**](docs/DashboardsApi.md#createDashboardModule) | **POST** /v2/dashboard_module/create | Add an OQL module to a dashboard
*DashboardsApi* | [**deleteDashboardModule**](docs/DashboardsApi.md#deleteDashboardModule) | **POST** /v2/dashboard_module/delete | Delete an OQL dashboard module
*DashboardsApi* | [**executeDashboard**](docs/DashboardsApi.md#executeDashboard) | **POST** /v2/dashboard/execute | Execute a dashboard
*DashboardsApi* | [**getDashboard**](docs/DashboardsApi.md#getDashboard) | **POST** /v2/dashboard/get | Get a dashboard and its modules
*DashboardsApi* | [**searchDashboards**](docs/DashboardsApi.md#searchDashboards) | **POST** /v2/dashboard/search | List the dashboards you can see
*DashboardsApi* | [**updateDashboard**](docs/DashboardsApi.md#updateDashboard) | **POST** /v2/dashboard/update | Update a dashboard&#39;s settings
*DashboardsApi* | [**updateDashboardModule**](docs/DashboardsApi.md#updateDashboardModule) | **POST** /v2/dashboard_module/update | Update an OQL dashboard module
*IntervalsApi* | [**bulkDeleteIntervals**](docs/IntervalsApi.md#bulkDeleteIntervals) | **POST** /v2/intervals/delete | Delete intervals in a time range
*IntervalsApi* | [**bulkSetIntervals**](docs/IntervalsApi.md#bulkSetIntervals) | **POST** /v2/intervals/set | Create a set of intervals
*IntervalsApi* | [**bulkUpdateIntervals**](docs/IntervalsApi.md#bulkUpdateIntervals) | **POST** /v2/intervals/update | Update a set of intervals
*IntervalsApi* | [**deleteInterval**](docs/IntervalsApi.md#deleteInterval) | **POST** /v2/interval/delete | Delete an interval
*IntervalsApi* | [**deleteIntervalType**](docs/IntervalsApi.md#deleteIntervalType) | **POST** /v2/interval_type/delete | Delete a custom interval type
*IntervalsApi* | [**deleteMetricIntervalTypeMapping**](docs/IntervalsApi.md#deleteMetricIntervalTypeMapping) | **POST** /v2/metric_interval_type_mapping/delete | Unmap a metric from its custom interval type
*IntervalsApi* | [**searchIntervalTypeLineWorkflows**](docs/IntervalsApi.md#searchIntervalTypeLineWorkflows) | **POST** /v2/interval_type_line_workflows/search | Search per-line workflows of custom interval types
*IntervalsApi* | [**searchIntervalTypes**](docs/IntervalsApi.md#searchIntervalTypes) | **POST** /v2/interval_type/search | Search interval types
*IntervalsApi* | [**searchIntervals**](docs/IntervalsApi.md#searchIntervals) | **POST** /v2/interval/search | Search intervals on a line
*IntervalsApi* | [**searchMetricIntervalTypeMappings**](docs/IntervalsApi.md#searchMetricIntervalTypeMappings) | **POST** /v2/metric_interval_type_mapping/search | Search metric to custom interval type mappings
*IntervalsApi* | [**setInterval**](docs/IntervalsApi.md#setInterval) | **POST** /v2/interval/set | Create or update an interval
*IntervalsApi* | [**setIntervalType**](docs/IntervalsApi.md#setIntervalType) | **POST** /v2/interval_type/set | Create or update a custom interval type
*IntervalsApi* | [**setIntervalTypeLineWorkflows**](docs/IntervalsApi.md#setIntervalTypeLineWorkflows) | **POST** /v2/interval_type_line_workflows/set | Set per-line workflows of a custom interval type
*IntervalsApi* | [**setMetricIntervalTypeMapping**](docs/IntervalsApi.md#setMetricIntervalTypeMapping) | **POST** /v2/metric_interval_type_mapping/set | Map a metric to a custom interval type
*IntervalsApi* | [**updateInterval**](docs/IntervalsApi.md#updateInterval) | **POST** /v2/interval/update | Update an interval
*LineAttributesApi* | [**deleteAttributeType**](docs/LineAttributesApi.md#deleteAttributeType) | **POST** /v2/attribute_type/delete | Delete a line attribute type
*LineAttributesApi* | [**deleteLineAttributes**](docs/LineAttributesApi.md#deleteLineAttributes) | **POST** /v2/line_attributes/delete | Remove attribute values from a line
*LineAttributesApi* | [**searchAttributeTypes**](docs/LineAttributesApi.md#searchAttributeTypes) | **POST** /v2/attribute_type/search | Search line attribute types
*LineAttributesApi* | [**searchLineAttributes**](docs/LineAttributesApi.md#searchLineAttributes) | **POST** /v2/line_attributes/search | Get the attribute values set on lines
*LineAttributesApi* | [**searchLinesByAttribute**](docs/LineAttributesApi.md#searchLinesByAttribute) | **POST** /v2/line/search_by_attributes | Find lines by attribute value
*LineAttributesApi* | [**setAttributeType**](docs/LineAttributesApi.md#setAttributeType) | **POST** /v2/attribute_type/set | Create or update a line attribute type
*LineAttributesApi* | [**setLineAttributes**](docs/LineAttributesApi.md#setLineAttributes) | **POST** /v2/line_attributes/set | Set attribute values on a line
*MachineGroupsApi* | [**searchDevices**](docs/MachineGroupsApi.md#searchDevices) | **POST** /v2/device/search | Search devices
*MachineGroupsApi* | [**searchFactories**](docs/MachineGroupsApi.md#searchFactories) | **POST** /v2/factory/search | Search factories
*MachineGroupsApi* | [**searchLines**](docs/MachineGroupsApi.md#searchLines) | **POST** /v2/line/search | Search production lines
*MachineGroupsApi* | [**searchMachines**](docs/MachineGroupsApi.md#searchMachines) | **POST** /v2/machine/search | List the machines on a line
*MachineGroupsApi* | [**setDevice**](docs/MachineGroupsApi.md#setDevice) | **POST** /v2/device/set | Create or update a device
*MachineGroupsApi* | [**setFactory**](docs/MachineGroupsApi.md#setFactory) | **POST** /v2/factory/set | Create or update a factory
*MachineGroupsApi* | [**setLine**](docs/MachineGroupsApi.md#setLine) | **POST** /v2/line/set | Create or update a production line
*MachineGroupsApi* | [**setMachine**](docs/MachineGroupsApi.md#setMachine) | **POST** /v2/machine/set | Create or update a machine on a line
*MaintenanceWorkOrdersApi* | [**deleteMaintenanceWorkOrder**](docs/MaintenanceWorkOrdersApi.md#deleteMaintenanceWorkOrder) | **POST** /v2/maintenance_work_order/delete | Delete a maintenance work order
*MaintenanceWorkOrdersApi* | [**searchMaintenanceWorkOrders**](docs/MaintenanceWorkOrdersApi.md#searchMaintenanceWorkOrders) | **POST** /v2/maintenance_work_order/search | Search maintenance work orders
*MaintenanceWorkOrdersApi* | [**setMaintenanceWorkOrder**](docs/MaintenanceWorkOrdersApi.md#setMaintenanceWorkOrder) | **POST** /v2/maintenance_work_order/set | Create or update a maintenance work order
*MetricGroupsApi* | [**deleteMetricGroup**](docs/MetricGroupsApi.md#deleteMetricGroup) | **POST** /v2/metric_group/delete | Delete a metric group
*MetricGroupsApi* | [**deleteMetricGroupMappings**](docs/MetricGroupsApi.md#deleteMetricGroupMappings) | **POST** /v2/metric_group_mappings/delete | Unmap metrics from metric groups
*MetricGroupsApi* | [**searchMetricGroups**](docs/MetricGroupsApi.md#searchMetricGroups) | **POST** /v2/metric_group/search | Search metric groups
*MetricGroupsApi* | [**setMetricGroup**](docs/MetricGroupsApi.md#setMetricGroup) | **POST** /v2/metric_group/set | Create or update a metric group
*MetricGroupsApi* | [**setMetricGroupLabels**](docs/MetricGroupsApi.md#setMetricGroupLabels) | **POST** /v2/metric_group_labels/set | Replace a metric group&#39;s labels
*MetricGroupsApi* | [**setMetricGroupMappings**](docs/MetricGroupsApi.md#setMetricGroupMappings) | **POST** /v2/metric_group_mappings/set | Map metrics into metric groups
*MetricsApi* | [**deleteMetrics**](docs/MetricsApi.md#deleteMetrics) | **POST** /v2/metrics/delete | Delete raw metrics from a line
*MetricsApi* | [**searchMetrics**](docs/MetricsApi.md#searchMetrics) | **POST** /v2/metrics/search | Search metrics on a line
*MetricsApi* | [**searchUnmappedTags**](docs/MetricsApi.md#searchUnmappedTags) | **POST** /v2/unmapped_tag/search | Search the unmapped tags devices are streaming
*MetricsApi* | [**setMetrics**](docs/MetricsApi.md#setMetrics) | **POST** /v2/metrics/set | Create or update raw metrics on a line
*OqlApi* | [**deleteOqlMacro**](docs/OqlApi.md#deleteOqlMacro) | **POST** /v2/oql_macro/delete | Delete an OQL macro
*OqlApi* | [**restoreOqlMacroRevision**](docs/OqlApi.md#restoreOqlMacroRevision) | **POST** /v2/oql_macro_revision/restore | Restore an OQL macro to an earlier revision
*OqlApi* | [**runOqlQuery**](docs/OqlApi.md#runOqlQuery) | **POST** /v2/oql/query | Run an OQL query
*OqlApi* | [**searchOqlMacroRevisions**](docs/OqlApi.md#searchOqlMacroRevisions) | **POST** /v2/oql_macro_revision/search | List an OQL macro&#39;s revisions
*OqlApi* | [**searchOqlMacros**](docs/OqlApi.md#searchOqlMacros) | **POST** /v2/oql_macro/search | Search OQL macros
*OqlApi* | [**setOqlMacro**](docs/OqlApi.md#setOqlMacro) | **POST** /v2/oql_macro/set | Create or update an OQL macro
*PagesApi* | [**deletePage**](docs/PagesApi.md#deletePage) | **POST** /v2/page/delete | Delete a page
*PagesApi* | [**deletePageComponentTemplate**](docs/PagesApi.md#deletePageComponentTemplate) | **POST** /v2/page_component_template/delete | Delete a page component template
*PagesApi* | [**getPage**](docs/PagesApi.md#getPage) | **POST** /v2/page/get | Get a page&#39;s full configuration
*PagesApi* | [**publishPage**](docs/PagesApi.md#publishPage) | **POST** /v2/page/publish | Publish a page revision
*PagesApi* | [**restorePageRevision**](docs/PagesApi.md#restorePageRevision) | **POST** /v2/page_revision/restore | Restore an earlier page revision
*PagesApi* | [**searchPageComponentTemplates**](docs/PagesApi.md#searchPageComponentTemplates) | **POST** /v2/page_component_template/search | Search page component templates
*PagesApi* | [**searchPageRevisions**](docs/PagesApi.md#searchPageRevisions) | **POST** /v2/page_revision/search | List a page&#39;s revisions
*PagesApi* | [**searchPageTemplates**](docs/PagesApi.md#searchPageTemplates) | **POST** /v2/page_template/search | Search page templates
*PagesApi* | [**searchPages**](docs/PagesApi.md#searchPages) | **POST** /v2/page/search | Search Page Builder pages
*PagesApi* | [**setPage**](docs/PagesApi.md#setPage) | **POST** /v2/page/set | Create a page, or save a new revision of one
*PagesApi* | [**setPageComponentTemplate**](docs/PagesApi.md#setPageComponentTemplate) | **POST** /v2/page_component_template/set | Create or update a page component template
*ProcessAiApi* | [**getProcessAiConfig**](docs/ProcessAiApi.md#getProcessAiConfig) | **POST** /v2/process_ai_config/search | Get the Process AI config for a line
*ProcessAiApi* | [**searchProcessAiConfigRevisions**](docs/ProcessAiApi.md#searchProcessAiConfigRevisions) | **POST** /v2/process_ai_config_revisions/search | List revisions of a line&#39;s Process AI config
*ProcessAiApi* | [**setProcessAiConfig**](docs/ProcessAiApi.md#setProcessAiConfig) | **POST** /v2/process_ai_config/set | Save and publish a line&#39;s Process AI config
*ProductAttributesApi* | [**searchProductAttributes**](docs/ProductAttributesApi.md#searchProductAttributes) | **POST** /v2/product_attribute/search | Search product attributes
*ProductAttributesApi* | [**setProductAttribute**](docs/ProductAttributesApi.md#setProductAttribute) | **POST** /v2/product_attribute/set | Create or update a product attribute
*ProductMappingsApi* | [**deleteProductMapping**](docs/ProductMappingsApi.md#deleteProductMapping) | **POST** /v2/product_mapping/delete | Unmap a product from a line
*ProductMappingsApi* | [**searchProductMappings**](docs/ProductMappingsApi.md#searchProductMappings) | **POST** /v2/product_mapping/search | Search product-to-line mappings
*ProductMappingsApi* | [**setProductMapping**](docs/ProductMappingsApi.md#setProductMapping) | **POST** /v2/product_mapping/set | Map a product to a line
*ProductsApi* | [**deleteProduct**](docs/ProductsApi.md#deleteProduct) | **POST** /v2/product/delete | Delete a product
*ProductsApi* | [**searchProducts**](docs/ProductsApi.md#searchProducts) | **POST** /v2/product/search | Search products
*ProductsApi* | [**setProduct**](docs/ProductsApi.md#setProduct) | **POST** /v2/product/set | Create or update a product
*QualityTestApi* | [**bulkDeleteQualityTests**](docs/QualityTestApi.md#bulkDeleteQualityTests) | **POST** /v2/quality_tests/delete | Delete multiple quality tests
*QualityTestApi* | [**deleteQualityTest**](docs/QualityTestApi.md#deleteQualityTest) | **POST** /v2/quality_test/delete | Delete a quality test
*QualityTestApi* | [**searchQualitySchemas**](docs/QualityTestApi.md#searchQualitySchemas) | **POST** /v2/quality_schema/search | Search quality schemas for a factory
*QualityTestApi* | [**searchQualityTests**](docs/QualityTestApi.md#searchQualityTests) | **POST** /v2/quality_test/search | Search quality tests
*QualityTestApi* | [**setQualitySchema**](docs/QualityTestApi.md#setQualitySchema) | **POST** /v2/quality_schema/set | Create or update an offline quality schema
*QualityTestApi* | [**setQualityTest**](docs/QualityTestApi.md#setQualityTest) | **POST** /v2/quality_test/set | Create or update a quality test result
*ScrapYieldDataApi* | [**deleteScrapYield**](docs/ScrapYieldDataApi.md#deleteScrapYield) | **POST** /v2/scrap_yield/delete | Delete a scrap/yield record
*ScrapYieldDataApi* | [**deleteScrapYieldSchema**](docs/ScrapYieldDataApi.md#deleteScrapYieldSchema) | **POST** /v2/scrap_yield_schema/delete | Delete a factory&#39;s scrap/yield schema
*ScrapYieldDataApi* | [**searchScrapCodes**](docs/ScrapYieldDataApi.md#searchScrapCodes) | **POST** /v2/scrap_code/search | Search a factory&#39;s scrap codes
*ScrapYieldDataApi* | [**searchScrapYield**](docs/ScrapYieldDataApi.md#searchScrapYield) | **POST** /v2/scrap_yield/search | Search scrap/yield records
*ScrapYieldDataApi* | [**searchScrapYieldSchemas**](docs/ScrapYieldDataApi.md#searchScrapYieldSchemas) | **POST** /v2/scrap_yield_schema/search | Get a factory&#39;s scrap/yield schema
*ScrapYieldDataApi* | [**setScrapCodes**](docs/ScrapYieldDataApi.md#setScrapCodes) | **POST** /v2/scrap_codes/set | Create scrap codes for a factory
*ScrapYieldDataApi* | [**setScrapYield**](docs/ScrapYieldDataApi.md#setScrapYield) | **POST** /v2/scrap_yield/set | Create or update a scrap/yield record
*ScrapYieldDataApi* | [**setScrapYieldSchema**](docs/ScrapYieldDataApi.md#setScrapYieldSchema) | **POST** /v2/scrap_yield_schema/set | Create or update a factory&#39;s scrap/yield schema
*ShiftsApi* | [**deleteShiftGroup**](docs/ShiftsApi.md#deleteShiftGroup) | **POST** /v2/shift_group/delete | Delete a shift group and its shifts
*ShiftsApi* | [**searchShiftGroups**](docs/ShiftsApi.md#searchShiftGroups) | **POST** /v2/shift_group/search | Search shift groups by id, line, or factory
*ShiftsApi* | [**setShiftGroup**](docs/ShiftsApi.md#setShiftGroup) | **POST** /v2/shift_group/set | Create or update a shift group, its lines, and its shifts
*StatesApi* | [**deleteStateCategory**](docs/StatesApi.md#deleteStateCategory) | **POST** /v2/state_category/delete | Delete a state category
*StatesApi* | [**deleteStateReasons**](docs/StatesApi.md#deleteStateReasons) | **POST** /v2/state_reason/delete | Remove a state reason from one or more lines
*StatesApi* | [**searchStateCategories**](docs/StatesApi.md#searchStateCategories) | **POST** /v2/state_category/search | Search state categories
*StatesApi* | [**searchStateReasons**](docs/StatesApi.md#searchStateReasons) | **POST** /v2/state_reason/search | Search state reasons on one or more lines
*StatesApi* | [**setStateCategory**](docs/StatesApi.md#setStateCategory) | **POST** /v2/state_category/set | Create or update a state category
*StatesApi* | [**setStateReasons**](docs/StatesApi.md#setStateReasons) | **POST** /v2/state_reason/set | Create a state reason on one or more lines
*StatesApi* | [**updateStateReasons**](docs/StatesApi.md#updateStateReasons) | **POST** /v2/state_reason/update | Rename, activate or deactivate a state reason on one or more lines
*TargetsApi* | [**bulkSetTargets**](docs/TargetsApi.md#bulkSetTargets) | **POST** /v2/targets/set | Create or update many metric targets at once
*TargetsApi* | [**deleteTarget**](docs/TargetsApi.md#deleteTarget) | **POST** /v2/target/delete | Delete a metric target
*TargetsApi* | [**searchTargets**](docs/TargetsApi.md#searchTargets) | **POST** /v2/target/search | Search metric targets
*TargetsApi* | [**setPerformanceTarget**](docs/TargetsApi.md#setPerformanceTarget) | **POST** /v2/performance_target/set | Create or update a line&#39;s performance (rate) target for a product
*TargetsApi* | [**setTarget**](docs/TargetsApi.md#setTarget) | **POST** /v2/target/set | Create or update a metric target
*TurbineApi* | [**deleteOqlGeneratedMetric**](docs/TurbineApi.md#deleteOqlGeneratedMetric) | **POST** /v2/oql_generated_metric/delete | Delete an OQL-generated metric
*TurbineApi* | [**deleteScheduledQuery**](docs/TurbineApi.md#deleteScheduledQuery) | **POST** /v2/scheduled_query/delete | Delete a scheduled OQL query
*TurbineApi* | [**searchOqlGeneratedMetrics**](docs/TurbineApi.md#searchOqlGeneratedMetrics) | **POST** /v2/oql_generated_metric/search | Search OQL-generated metrics
*TurbineApi* | [**searchScheduledQueries**](docs/TurbineApi.md#searchScheduledQueries) | **POST** /v2/scheduled_query/search | Search scheduled OQL queries
*TurbineApi* | [**searchScheduledQueryTasks**](docs/TurbineApi.md#searchScheduledQueryTasks) | **POST** /v2/scheduled_query_task/search | Search scheduled query executions
*TurbineApi* | [**setOqlGeneratedMetric**](docs/TurbineApi.md#setOqlGeneratedMetric) | **POST** /v2/oql_generated_metric/set | Create or update an OQL-generated metric
*TurbineApi* | [**setScheduledQuery**](docs/TurbineApi.md#setScheduledQuery) | **POST** /v2/scheduled_query/set | Create or update a scheduled OQL query
*UsersApi* | [**createFactoryUser**](docs/UsersApi.md#createFactoryUser) | **POST** /v2/factory_user/create | Create an operator or monitor login for a factory
*UsersApi* | [**createUser**](docs/UsersApi.md#createUser) | **POST** /v2/user/create | Create a user and email them an invite
*UsersApi* | [**deleteUser**](docs/UsersApi.md#deleteUser) | **POST** /v2/user/delete | Delete a user
*UsersApi* | [**resendUserInvite**](docs/UsersApi.md#resendUserInvite) | **POST** /v2/user_invite/resend | Email a user a new invite
*UsersApi* | [**searchUsers**](docs/UsersApi.md#searchUsers) | **POST** /v2/user/search | Search the users of your organization
*UsersApi* | [**updateFactoryUser**](docs/UsersApi.md#updateFactoryUser) | **POST** /v2/factory_user/update | Change the username, password or factory of an operator or monitor login
*UsersApi* | [**updateUser**](docs/UsersApi.md#updateUser) | **POST** /v2/user/update | Grant or remove a user&#39;s organization admin status
*WindowedMetricsApi* | [**deleteWindowedMetric**](docs/WindowedMetricsApi.md#deleteWindowedMetric) | **POST** /v2/windowed_metric/delete | Delete a windowed metric
*WindowedMetricsApi* | [**searchWindowedMetricTemplateFunctions**](docs/WindowedMetricsApi.md#searchWindowedMetricTemplateFunctions) | **POST** /v2/windowed_metric_template_function/search | List windowed metric template functions
*WindowedMetricsApi* | [**searchWindowedMetrics**](docs/WindowedMetricsApi.md#searchWindowedMetrics) | **POST** /v2/windowed_metric/search | Search windowed metrics on a line


## Documentation for Models

 - [ActionSchema](docs/ActionSchema.md)
 - [ActionSchemaRevision](docs/ActionSchemaRevision.md)
 - [Alert](docs/Alert.md)
 - [AlertBound](docs/AlertBound.md)
 - [AlertKind](docs/AlertKind.md)
 - [AlertSubscription](docs/AlertSubscription.md)
 - [AttributeType](docs/AttributeType.md)
 - [BatchMetadata](docs/BatchMetadata.md)
 - [BulkDeleteIntervals200Response](docs/BulkDeleteIntervals200Response.md)
 - [BulkDeleteQualityTestsRequest](docs/BulkDeleteQualityTestsRequest.md)
 - [BulkSetTargetsRequest](docs/BulkSetTargetsRequest.md)
 - [BulkUpdateIntervals200Response](docs/BulkUpdateIntervals200Response.md)
 - [BulkUpdateIntervals200ResponseFailedIntervalsInner](docs/BulkUpdateIntervals200ResponseFailedIntervalsInner.md)
 - [CalculatedMetric](docs/CalculatedMetric.md)
 - [CloneDashboardRequest](docs/CloneDashboardRequest.md)
 - [CreateDashboardModuleRequest](docs/CreateDashboardModuleRequest.md)
 - [CreateDashboardRequest](docs/CreateDashboardRequest.md)
 - [CreateFactoryUserRequest](docs/CreateFactoryUserRequest.md)
 - [CreateUserRequest](docs/CreateUserRequest.md)
 - [CustomMetadata](docs/CustomMetadata.md)
 - [Dashboard](docs/Dashboard.md)
 - [DashboardColumnSpec](docs/DashboardColumnSpec.md)
 - [DashboardExecuteFilters](docs/DashboardExecuteFilters.md)
 - [DashboardExecuteFiltersCustomIntervalsInner](docs/DashboardExecuteFiltersCustomIntervalsInner.md)
 - [DashboardExecuteFiltersLinesInner](docs/DashboardExecuteFiltersLinesInner.md)
 - [DashboardExecuteFiltersStates](docs/DashboardExecuteFiltersStates.md)
 - [DashboardExecuteFiltersStatesStateCategoryAndReasonsInner](docs/DashboardExecuteFiltersStatesStateCategoryAndReasonsInner.md)
 - [DashboardExecuteRange](docs/DashboardExecuteRange.md)
 - [DashboardExecuteRequest](docs/DashboardExecuteRequest.md)
 - [DashboardExecuteResult](docs/DashboardExecuteResult.md)
 - [DashboardExecuteResultRange](docs/DashboardExecuteResultRange.md)
 - [DashboardModule](docs/DashboardModule.md)
 - [DashboardUsergroupsInner](docs/DashboardUsergroupsInner.md)
 - [DashboardVariable](docs/DashboardVariable.md)
 - [DeleteCalculatedMetricRequest](docs/DeleteCalculatedMetricRequest.md)
 - [DeleteLineAttributesRequest](docs/DeleteLineAttributesRequest.md)
 - [DeleteMetricGroupRequest](docs/DeleteMetricGroupRequest.md)
 - [DeleteMetricIntervalTypeMappingRequest](docs/DeleteMetricIntervalTypeMappingRequest.md)
 - [DeleteMetricsRequest](docs/DeleteMetricsRequest.md)
 - [DeleteShiftGroup200Response](docs/DeleteShiftGroup200Response.md)
 - [DeleteShiftGroupRequest](docs/DeleteShiftGroupRequest.md)
 - [DeleteStateReasonsRequest](docs/DeleteStateReasonsRequest.md)
 - [DeleteUser200Response](docs/DeleteUser200Response.md)
 - [Device](docs/Device.md)
 - [DeviceTags](docs/DeviceTags.md)
 - [DeviceTagsDevice](docs/DeviceTagsDevice.md)
 - [Factory](docs/Factory.md)
 - [GenericError](docs/GenericError.md)
 - [GetDashboardRequest](docs/GetDashboardRequest.md)
 - [GetPageRequest](docs/GetPageRequest.md)
 - [GetProcessAiConfigRequest](docs/GetProcessAiConfigRequest.md)
 - [Interval](docs/Interval.md)
 - [IntervalBulkCreate](docs/IntervalBulkCreate.md)
 - [IntervalBulkDelete](docs/IntervalBulkDelete.md)
 - [IntervalBulkUpdate](docs/IntervalBulkUpdate.md)
 - [IntervalMetadata](docs/IntervalMetadata.md)
 - [IntervalType](docs/IntervalType.md)
 - [IntervalTypeLineWorkflow](docs/IntervalTypeLineWorkflow.md)
 - [IntervalTypeSet](docs/IntervalTypeSet.md)
 - [IntervalTypeWorkflowType](docs/IntervalTypeWorkflowType.md)
 - [Line](docs/Line.md)
 - [LineAttribute](docs/LineAttribute.md)
 - [Machine](docs/Machine.md)
 - [MaintenanceWorkOrder](docs/MaintenanceWorkOrder.md)
 - [Match](docs/Match.md)
 - [Metric](docs/Metric.md)
 - [MetricGroup](docs/MetricGroup.md)
 - [MetricGroupLabel](docs/MetricGroupLabel.md)
 - [MetricGroupMapping](docs/MetricGroupMapping.md)
 - [MetricIntervalTypeMapping](docs/MetricIntervalTypeMapping.md)
 - [MetricType](docs/MetricType.md)
 - [OQLGeneratedMetric](docs/OQLGeneratedMetric.md)
 - [OQLMacro](docs/OQLMacro.md)
 - [OQLMacroRevision](docs/OQLMacroRevision.md)
 - [OQLQuery](docs/OQLQuery.md)
 - [Page](docs/Page.md)
 - [PageComponent](docs/PageComponent.md)
 - [PageComponentTemplate](docs/PageComponentTemplate.md)
 - [PageRevision](docs/PageRevision.md)
 - [PageRevisionStatus](docs/PageRevisionStatus.md)
 - [PageTemplate](docs/PageTemplate.md)
 - [ParameterError](docs/ParameterError.md)
 - [ProcessAIConfig](docs/ProcessAIConfig.md)
 - [Product](docs/Product.md)
 - [ProductAttribute](docs/ProductAttribute.md)
 - [ProductMapping](docs/ProductMapping.md)
 - [PublishPageRequest](docs/PublishPageRequest.md)
 - [QualitySchema](docs/QualitySchema.md)
 - [QualityTest](docs/QualityTest.md)
 - [RestoreActionSchemaRevisionRequest](docs/RestoreActionSchemaRevisionRequest.md)
 - [RestoreOqlMacroRevisionRequest](docs/RestoreOqlMacroRevisionRequest.md)
 - [RestorePageRevisionRequest](docs/RestorePageRevisionRequest.md)
 - [RunMetadata](docs/RunMetadata.md)
 - [ScheduledQuery](docs/ScheduledQuery.md)
 - [ScheduledQueryTask](docs/ScheduledQueryTask.md)
 - [ScheduledQueryTaskStatus](docs/ScheduledQueryTaskStatus.md)
 - [ScrapCode](docs/ScrapCode.md)
 - [ScrapYieldData](docs/ScrapYieldData.md)
 - [ScrapYieldSchema](docs/ScrapYieldSchema.md)
 - [SearchAlertsRequest](docs/SearchAlertsRequest.md)
 - [SearchCalculatedMetricsRequest](docs/SearchCalculatedMetricsRequest.md)
 - [SearchDashboardsRequest](docs/SearchDashboardsRequest.md)
 - [SearchDevicesRequest](docs/SearchDevicesRequest.md)
 - [SearchIntervalTypeLineWorkflowsRequest](docs/SearchIntervalTypeLineWorkflowsRequest.md)
 - [SearchLineAttributes200ResponseInner](docs/SearchLineAttributes200ResponseInner.md)
 - [SearchLineAttributesRequest](docs/SearchLineAttributesRequest.md)
 - [SearchLines400Response](docs/SearchLines400Response.md)
 - [SearchLines409Response](docs/SearchLines409Response.md)
 - [SearchLines500Response](docs/SearchLines500Response.md)
 - [SearchLinesByAttributeRequest](docs/SearchLinesByAttributeRequest.md)
 - [SearchLinesByAttributeRequestConditionsInner](docs/SearchLinesByAttributeRequestConditionsInner.md)
 - [SearchMachinesRequest](docs/SearchMachinesRequest.md)
 - [SearchMaintenanceWorkOrdersRequest](docs/SearchMaintenanceWorkOrdersRequest.md)
 - [SearchMetricIntervalTypeMappingsRequest](docs/SearchMetricIntervalTypeMappingsRequest.md)
 - [SearchMetricsRequest](docs/SearchMetricsRequest.md)
 - [SearchOqlGeneratedMetricsRequest](docs/SearchOqlGeneratedMetricsRequest.md)
 - [SearchOqlMacroRevisionsRequest](docs/SearchOqlMacroRevisionsRequest.md)
 - [SearchOqlMacrosRequest](docs/SearchOqlMacrosRequest.md)
 - [SearchPageRevisionsRequest](docs/SearchPageRevisionsRequest.md)
 - [SearchPagesRequest](docs/SearchPagesRequest.md)
 - [SearchProcessAiConfigRevisionsRequest](docs/SearchProcessAiConfigRevisionsRequest.md)
 - [SearchScheduledQueriesRequest](docs/SearchScheduledQueriesRequest.md)
 - [SearchScheduledQueryTasksRequest](docs/SearchScheduledQueryTasksRequest.md)
 - [SearchScrapCodesRequest](docs/SearchScrapCodesRequest.md)
 - [SearchScrapYieldRequest](docs/SearchScrapYieldRequest.md)
 - [SearchShiftGroupsRequest](docs/SearchShiftGroupsRequest.md)
 - [SearchUnmappedTagsRequest](docs/SearchUnmappedTagsRequest.md)
 - [SearchUnmappedTagsRequestDevicesInner](docs/SearchUnmappedTagsRequestDevicesInner.md)
 - [SearchUsersRequest](docs/SearchUsersRequest.md)
 - [SearchWindowedMetricTemplateFunctionsRequest](docs/SearchWindowedMetricTemplateFunctionsRequest.md)
 - [SetActionSchemaRequest](docs/SetActionSchemaRequest.md)
 - [SetAlertRequest](docs/SetAlertRequest.md)
 - [SetAlertRequestSubscriptions](docs/SetAlertRequestSubscriptions.md)
 - [SetCalculatedMetricRequest](docs/SetCalculatedMetricRequest.md)
 - [SetCalculatedMetricRequestComponentsInner](docs/SetCalculatedMetricRequestComponentsInner.md)
 - [SetCalculatedMetricRequestMachine](docs/SetCalculatedMetricRequestMachine.md)
 - [SetDeviceRequest](docs/SetDeviceRequest.md)
 - [SetFactoryRequest](docs/SetFactoryRequest.md)
 - [SetIntervalTypeLineWorkflowsRequest](docs/SetIntervalTypeLineWorkflowsRequest.md)
 - [SetIntervalTypeLineWorkflowsRequestWorkflowsInner](docs/SetIntervalTypeLineWorkflowsRequestWorkflowsInner.md)
 - [SetLineAttributesRequest](docs/SetLineAttributesRequest.md)
 - [SetLineRequest](docs/SetLineRequest.md)
 - [SetMachineRequest](docs/SetMachineRequest.md)
 - [SetMetricGroupLabelsRequest](docs/SetMetricGroupLabelsRequest.md)
 - [SetMetricGroupMappingsRequest](docs/SetMetricGroupMappingsRequest.md)
 - [SetMetricGroupRequest](docs/SetMetricGroupRequest.md)
 - [SetMetricIntervalTypeMappingRequest](docs/SetMetricIntervalTypeMappingRequest.md)
 - [SetMetricsRequest](docs/SetMetricsRequest.md)
 - [SetMetricsRequestMetricsInner](docs/SetMetricsRequestMetricsInner.md)
 - [SetOqlMacroRequest](docs/SetOqlMacroRequest.md)
 - [SetPageRequest](docs/SetPageRequest.md)
 - [SetPageRequestComponentsInner](docs/SetPageRequestComponentsInner.md)
 - [SetPageRequestLabelsInner](docs/SetPageRequestLabelsInner.md)
 - [SetPerformanceTargetRequest](docs/SetPerformanceTargetRequest.md)
 - [SetProcessAiConfigRequest](docs/SetProcessAiConfigRequest.md)
 - [SetScrapCodesRequest](docs/SetScrapCodesRequest.md)
 - [SetScrapCodesRequestScrapCodesInner](docs/SetScrapCodesRequestScrapCodesInner.md)
 - [SetScrapYieldRequest](docs/SetScrapYieldRequest.md)
 - [Shift](docs/Shift.md)
 - [ShiftGroup](docs/ShiftGroup.md)
 - [StateCategory](docs/StateCategory.md)
 - [StateCategoryDetail](docs/StateCategoryDetail.md)
 - [StateCategorySearch](docs/StateCategorySearch.md)
 - [StateCategorySet](docs/StateCategorySet.md)
 - [StateCategoryType](docs/StateCategoryType.md)
 - [StateMetadata](docs/StateMetadata.md)
 - [StateReason](docs/StateReason.md)
 - [StateReasonDetail](docs/StateReasonDetail.md)
 - [StateReasonSearch](docs/StateReasonSearch.md)
 - [StateReasonSet](docs/StateReasonSet.md)
 - [Target](docs/Target.md)
 - [Unit](docs/Unit.md)
 - [UpdateDashboardModuleRequest](docs/UpdateDashboardModuleRequest.md)
 - [UpdateDashboardRequest](docs/UpdateDashboardRequest.md)
 - [UpdateFactoryUserRequest](docs/UpdateFactoryUserRequest.md)
 - [UpdateStateReasonsRequest](docs/UpdateStateReasonsRequest.md)
 - [UpdateUserRequest](docs/UpdateUserRequest.md)
 - [User](docs/User.md)
 - [UserTeam](docs/UserTeam.md)
 - [UserType](docs/UserType.md)
 - [WindowedMetric](docs/WindowedMetric.md)
 - [WindowedMetricSourceMetricsInner](docs/WindowedMetricSourceMetricsInner.md)
 - [WindowedMetricTemplateFunction](docs/WindowedMetricTemplateFunction.md)
 - [WorkflowMode](docs/WorkflowMode.md)


<a id="documentation-for-authorization"></a>
## Documentation for Authorization


Authentication schemes defined for the API:
<a id="APIKeyAuth"></a>
### APIKeyAuth

- **Type**: API key
- **API key parameter name**: Authorization
- **Location**: HTTP header


## Recommendation

It's recommended to create an instance of `ApiClient` per thread in a multithreaded environment to avoid any potential issues.

## Author

support@oden.io

