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


package oden;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.bind.util.ISO8601Utils;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.google.gson.JsonElement;
import io.gsonfire.GsonFireBuilder;
import io.gsonfire.TypeSelector;

import okio.ByteString;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.HashMap;

/*
 * A JSON utility class
 *
 * NOTE: in the future, this class may be converted to static, which may break
 *       backward-compatibility
 */
public class JSON {
    private static Gson gson;
    private static boolean isLenientOnJson = false;
    private static DateTypeAdapter dateTypeAdapter = new DateTypeAdapter();
    private static SqlDateTypeAdapter sqlDateTypeAdapter = new SqlDateTypeAdapter();
    private static OffsetDateTimeTypeAdapter offsetDateTimeTypeAdapter = new OffsetDateTimeTypeAdapter();
    private static LocalDateTypeAdapter localDateTypeAdapter = new LocalDateTypeAdapter();
    private static ByteArrayAdapter byteArrayAdapter = new ByteArrayAdapter();

    @SuppressWarnings("unchecked")
    public static GsonBuilder createGson() {
        GsonFireBuilder fireBuilder = new GsonFireBuilder()
                .registerTypeSelector(oden.model.IntervalMetadata.class, new TypeSelector<oden.model.IntervalMetadata>() {
                    @Override
                    public Class<? extends oden.model.IntervalMetadata> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("batch", oden.model.BatchMetadata.class);
                        classByDiscriminatorValue.put("custom", oden.model.CustomMetadata.class);
                        classByDiscriminatorValue.put("run", oden.model.RunMetadata.class);
                        classByDiscriminatorValue.put("state", oden.model.StateMetadata.class);
                        classByDiscriminatorValue.put("Interval_metadata", oden.model.IntervalMetadata.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "metadata_type"));
                    }
          })
        ;
        GsonBuilder builder = fireBuilder.createGsonBuilder();
        return builder;
    }

    private static String getDiscriminatorValue(JsonElement readElement, String discriminatorField) {
        JsonElement element = readElement.getAsJsonObject().get(discriminatorField);
        if (null == element) {
            throw new IllegalArgumentException("missing discriminator field: <" + discriminatorField + ">");
        }
        return element.getAsString();
    }

    /**
     * Returns the Java class that implements the OpenAPI schema for the specified discriminator value.
     *
     * @param classByDiscriminatorValue The map of discriminator values to Java classes.
     * @param discriminatorValue The value of the OpenAPI discriminator in the input data.
     * @return The Java class that implements the OpenAPI schema
     */
    private static Class getClassByDiscriminator(Map classByDiscriminatorValue, String discriminatorValue) {
        Class clazz = (Class) classByDiscriminatorValue.get(discriminatorValue);
        if (null == clazz) {
            throw new IllegalArgumentException("cannot determine model class of name: <" + discriminatorValue + ">");
        }
        return clazz;
    }

    static {
        GsonBuilder gsonBuilder = createGson();
        gsonBuilder.registerTypeAdapter(Date.class, dateTypeAdapter);
        gsonBuilder.registerTypeAdapter(java.sql.Date.class, sqlDateTypeAdapter);
        gsonBuilder.registerTypeAdapter(OffsetDateTime.class, offsetDateTimeTypeAdapter);
        gsonBuilder.registerTypeAdapter(LocalDate.class, localDateTypeAdapter);
        gsonBuilder.registerTypeAdapter(byte[].class, byteArrayAdapter);
        gsonBuilder.registerTypeAdapterFactory(new oden.model.ActionSchema.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.ActionSchemaRevision.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.Alert.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.AlertSubscription.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.AttributeType.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.BatchMetadata.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.BulkDeleteIntervals200Response.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.BulkDeleteQualityTestsRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.BulkSetTargetsRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.BulkUpdateIntervals200Response.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.BulkUpdateIntervals200ResponseFailedIntervalsInner.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.CalculatedMetric.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.CloneDashboardRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.CreateDashboardModuleRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.CreateDashboardRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.CreateFactoryUserRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.CreateUserRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.CustomMetadata.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.Dashboard.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.DashboardColumnSpec.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.DashboardExecuteFilters.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.DashboardExecuteFiltersCustomIntervalsInner.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.DashboardExecuteFiltersLinesInner.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.DashboardExecuteFiltersStates.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.DashboardExecuteFiltersStatesStateCategoryAndReasonsInner.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.DashboardExecuteRange.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.DashboardExecuteRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.DashboardExecuteResult.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.DashboardExecuteResultRange.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.DashboardModule.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.DashboardUsergroupsInner.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.DashboardVariable.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.DeleteCalculatedMetricRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.DeleteLineAttributesRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.DeleteMetricGroupRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.DeleteMetricIntervalTypeMappingRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.DeleteMetricsRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.DeleteShiftGroup200Response.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.DeleteShiftGroupRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.DeleteStateReasonsRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.DeleteUser200Response.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.Device.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.DeviceTags.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.DeviceTagsDevice.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.Factory.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.GenericError.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.GetDashboardRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.GetPageRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.GetProcessAiConfigRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.Interval.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.IntervalBulkCreate.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.IntervalBulkDelete.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.IntervalBulkUpdate.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.IntervalMetadata.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.IntervalType.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.IntervalTypeLineWorkflow.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.IntervalTypeSet.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.Line.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.LineAttribute.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.Machine.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.MaintenanceWorkOrder.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.Metric.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.MetricGroup.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.MetricGroupLabel.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.MetricGroupMapping.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.MetricIntervalTypeMapping.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.OQLGeneratedMetric.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.OQLMacro.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.OQLMacroRevision.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.OQLQuery.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.Page.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.PageComponent.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.PageComponentTemplate.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.PageRevision.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.PageTemplate.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.ParameterError.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.ProcessAIConfig.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.Product.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.ProductAttribute.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.ProductMapping.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.PublishPageRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.QualitySchema.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.QualityTest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.RestoreActionSchemaRevisionRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.RestoreOqlMacroRevisionRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.RestorePageRevisionRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.RunMetadata.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.ScheduledQuery.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.ScheduledQueryTask.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.ScrapCode.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.ScrapYieldData.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.ScrapYieldSchema.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SearchAlertsRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SearchCalculatedMetricsRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SearchDashboardsRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SearchDevicesRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SearchIntervalTypeLineWorkflowsRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SearchLineAttributes200ResponseInner.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SearchLineAttributesRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SearchLines400Response.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SearchLines409Response.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SearchLines500Response.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SearchLinesByAttributeRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SearchLinesByAttributeRequestConditionsInner.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SearchMachinesRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SearchMaintenanceWorkOrdersRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SearchMetricIntervalTypeMappingsRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SearchMetricsRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SearchOqlGeneratedMetricsRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SearchOqlMacroRevisionsRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SearchOqlMacrosRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SearchPageRevisionsRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SearchPagesRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SearchProcessAiConfigRevisionsRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SearchScheduledQueriesRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SearchScheduledQueryTasksRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SearchScrapCodesRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SearchScrapYieldRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SearchShiftGroupsRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SearchUnmappedTagsRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SearchUnmappedTagsRequestDevicesInner.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SearchUsersRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SearchWindowedMetricTemplateFunctionsRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SetActionSchemaRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SetAlertRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SetAlertRequestSubscriptions.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SetCalculatedMetricRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SetCalculatedMetricRequestComponentsInner.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SetCalculatedMetricRequestMachine.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SetDeviceRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SetFactoryRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SetIntervalTypeLineWorkflowsRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SetIntervalTypeLineWorkflowsRequestWorkflowsInner.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SetLineAttributesRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SetLineRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SetMachineRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SetMetricGroupLabelsRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SetMetricGroupMappingsRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SetMetricGroupRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SetMetricIntervalTypeMappingRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SetMetricsRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SetMetricsRequestMetricsInner.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SetOqlMacroRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SetPageRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SetPageRequestComponentsInner.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SetPageRequestLabelsInner.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SetPerformanceTargetRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SetProcessAiConfigRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SetScrapCodesRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SetScrapCodesRequestScrapCodesInner.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.SetScrapYieldRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.Shift.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.ShiftGroup.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.StateCategory.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.StateCategoryDetail.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.StateCategorySearch.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.StateCategorySet.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.StateMetadata.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.StateReason.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.StateReasonDetail.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.StateReasonSearch.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.StateReasonSet.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.Target.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.Unit.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.UpdateDashboardModuleRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.UpdateDashboardRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.UpdateFactoryUserRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.UpdateStateReasonsRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.UpdateUserRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.User.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.UserTeam.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.WindowedMetric.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.WindowedMetricSourceMetricsInner.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new oden.model.WindowedMetricTemplateFunction.CustomTypeAdapterFactory());
        gson = gsonBuilder.create();
    }

    /**
     * Get Gson.
     *
     * @return Gson
     */
    public static Gson getGson() {
        return gson;
    }

    /**
     * Set Gson.
     *
     * @param gson Gson
     */
    public static void setGson(Gson gson) {
        JSON.gson = gson;
    }

    public static void setLenientOnJson(boolean lenientOnJson) {
        isLenientOnJson = lenientOnJson;
    }

    /**
     * Serialize the given Java object into JSON string.
     *
     * @param obj Object
     * @return String representation of the JSON
     */
    public static String serialize(Object obj) {
        return gson.toJson(obj);
    }

    /**
     * Deserialize the given JSON string to Java object.
     *
     * @param <T>        Type
     * @param body       The JSON string
     * @param returnType The type to deserialize into
     * @return The deserialized Java object
     */
    @SuppressWarnings("unchecked")
    public static <T> T deserialize(String body, Type returnType) {
        try {
            if (isLenientOnJson) {
                JsonReader jsonReader = new JsonReader(new StringReader(body));
                // see https://google-gson.googlecode.com/svn/trunk/gson/docs/javadocs/com/google/gson/stream/JsonReader.html#setLenient(boolean)
                jsonReader.setLenient(true);
                return gson.fromJson(jsonReader, returnType);
            } else {
                return gson.fromJson(body, returnType);
            }
        } catch (JsonParseException e) {
            // Fallback processing when failed to parse JSON form response body:
            // return the response body string directly for the String return type;
            if (returnType.equals(String.class)) {
                return (T) body;
            } else {
                throw (e);
            }
        }
    }

    /**
    * Deserialize the given JSON InputStream to a Java object.
    *
    * @param <T>         Type
    * @param inputStream The JSON InputStream
    * @param returnType  The type to deserialize into
    * @return The deserialized Java object
    */
    @SuppressWarnings("unchecked")
    public static <T> T deserialize(InputStream inputStream, Type returnType) throws IOException {
        try (InputStreamReader reader = new InputStreamReader(inputStream, StandardCharsets.UTF_8)) {
        if (isLenientOnJson) {
            // see https://google-gson.googlecode.com/svn/trunk/gson/docs/javadocs/com/google/gson/stream/JsonReader.html#setLenient(boolean)
            JsonReader jsonReader = new JsonReader(reader);
            jsonReader.setLenient(true);
            return gson.fromJson(jsonReader, returnType);
            } else {
                return gson.fromJson(reader, returnType);
            }
        }
    }

    /**
     * Gson TypeAdapter for Byte Array type
     */
    public static class ByteArrayAdapter extends TypeAdapter<byte[]> {

        @Override
        public void write(JsonWriter out, byte[] value) throws IOException {
            if (value == null) {
                out.nullValue();
            } else {
                out.value(ByteString.of(value).base64());
            }
        }

        @Override
        public byte[] read(JsonReader in) throws IOException {
            switch (in.peek()) {
                case NULL:
                    in.nextNull();
                    return null;
                default:
                    String bytesAsBase64 = in.nextString();
                    ByteString byteString = ByteString.decodeBase64(bytesAsBase64);
                    return byteString.toByteArray();
            }
        }
    }

    /**
     * Gson TypeAdapter for JSR310 OffsetDateTime type
     */
    public static class OffsetDateTimeTypeAdapter extends TypeAdapter<OffsetDateTime> {

        private DateTimeFormatter formatter;

        public OffsetDateTimeTypeAdapter() {
            this(DateTimeFormatter.ISO_OFFSET_DATE_TIME);
        }

        public OffsetDateTimeTypeAdapter(DateTimeFormatter formatter) {
            this.formatter = formatter;
        }

        public void setFormat(DateTimeFormatter dateFormat) {
            this.formatter = dateFormat;
        }

        @Override
        public void write(JsonWriter out, OffsetDateTime date) throws IOException {
            if (date == null) {
                out.nullValue();
            } else {
                out.value(formatter.format(date));
            }
        }

        @Override
        public OffsetDateTime read(JsonReader in) throws IOException {
            switch (in.peek()) {
                case NULL:
                    in.nextNull();
                    return null;
                default:
                    String date = in.nextString();
                    if (date.endsWith("+0000")) {
                        date = date.substring(0, date.length()-5) + "Z";
                    }
                    return OffsetDateTime.parse(date, formatter);
            }
        }
    }

    /**
     * Gson TypeAdapter for JSR310 LocalDate type
     */
    public static class LocalDateTypeAdapter extends TypeAdapter<LocalDate> {

        private DateTimeFormatter formatter;

        public LocalDateTypeAdapter() {
            this(DateTimeFormatter.ISO_LOCAL_DATE);
        }

        public LocalDateTypeAdapter(DateTimeFormatter formatter) {
            this.formatter = formatter;
        }

        public void setFormat(DateTimeFormatter dateFormat) {
            this.formatter = dateFormat;
        }

        @Override
        public void write(JsonWriter out, LocalDate date) throws IOException {
            if (date == null) {
                out.nullValue();
            } else {
                out.value(formatter.format(date));
            }
        }

        @Override
        public LocalDate read(JsonReader in) throws IOException {
            switch (in.peek()) {
                case NULL:
                    in.nextNull();
                    return null;
                default:
                    String date = in.nextString();
                    return LocalDate.parse(date, formatter);
            }
        }
    }

    public static void setOffsetDateTimeFormat(DateTimeFormatter dateFormat) {
        offsetDateTimeTypeAdapter.setFormat(dateFormat);
    }

    public static void setLocalDateFormat(DateTimeFormatter dateFormat) {
        localDateTypeAdapter.setFormat(dateFormat);
    }

    /**
     * Gson TypeAdapter for java.sql.Date type
     * If the dateFormat is null, a simple "yyyy-MM-dd" format will be used
     * (more efficient than SimpleDateFormat).
     */
    public static class SqlDateTypeAdapter extends TypeAdapter<java.sql.Date> {

        private DateFormat dateFormat;

        public SqlDateTypeAdapter() {}

        public SqlDateTypeAdapter(DateFormat dateFormat) {
            this.dateFormat = dateFormat;
        }

        public void setFormat(DateFormat dateFormat) {
            this.dateFormat = dateFormat;
        }

        @Override
        public void write(JsonWriter out, java.sql.Date date) throws IOException {
            if (date == null) {
                out.nullValue();
            } else {
                String value;
                if (dateFormat != null) {
                    value = dateFormat.format(date);
                } else {
                    value = date.toString();
                }
                out.value(value);
            }
        }

        @Override
        public java.sql.Date read(JsonReader in) throws IOException {
            switch (in.peek()) {
                case NULL:
                    in.nextNull();
                    return null;
                default:
                    String date = in.nextString();
                    try {
                        if (dateFormat != null) {
                            return new java.sql.Date(dateFormat.parse(date).getTime());
                        }
                        return new java.sql.Date(ISO8601Utils.parse(date, new ParsePosition(0)).getTime());
                    } catch (ParseException e) {
                        throw new JsonParseException(e);
                    }
            }
        }
    }

    /**
     * Gson TypeAdapter for java.util.Date type
     * If the dateFormat is null, ISO8601Utils will be used.
     */
    public static class DateTypeAdapter extends TypeAdapter<Date> {

        private DateFormat dateFormat;

        public DateTypeAdapter() {}

        public DateTypeAdapter(DateFormat dateFormat) {
            this.dateFormat = dateFormat;
        }

        public void setFormat(DateFormat dateFormat) {
            this.dateFormat = dateFormat;
        }

        @Override
        public void write(JsonWriter out, Date date) throws IOException {
            if (date == null) {
                out.nullValue();
            } else {
                String value;
                if (dateFormat != null) {
                    value = dateFormat.format(date);
                } else {
                    value = ISO8601Utils.format(date, true);
                }
                out.value(value);
            }
        }

        @Override
        public Date read(JsonReader in) throws IOException {
            try {
                switch (in.peek()) {
                    case NULL:
                        in.nextNull();
                        return null;
                    default:
                        String date = in.nextString();
                        try {
                            if (dateFormat != null) {
                                return dateFormat.parse(date);
                            }
                            return ISO8601Utils.parse(date, new ParsePosition(0));
                        } catch (ParseException e) {
                            throw new JsonParseException(e);
                        }
                }
            } catch (IllegalArgumentException e) {
                throw new JsonParseException(e);
            }
        }
    }

    public static void setDateFormat(DateFormat dateFormat) {
        dateTypeAdapter.setFormat(dateFormat);
    }

    public static void setSqlDateFormat(DateFormat dateFormat) {
        sqlDateTypeAdapter.setFormat(dateFormat);
    }
}
