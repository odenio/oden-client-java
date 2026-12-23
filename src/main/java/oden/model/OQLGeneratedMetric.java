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


package oden.model;

import java.util.Objects;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import oden.model.Line;
import org.openapitools.jackson.nullable.JsonNullable;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import oden.JSON;

/**
 * An OQL-generated metric and its configuration. As a &#x60;set&#x60; body: omit &#x60;id&#x60; to create, include it to update (omitted fields are preserved). 
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2026-12-23T18:18:19.304523155Z[Etc/UTC]", comments = "Generator version: 7.23.0")
public class OQLGeneratedMetric {
  public static final String SERIALIZED_NAME_ID = "id";
  @SerializedName(SERIALIZED_NAME_ID)
  @javax.annotation.Nullable
  private UUID id;

  public static final String SERIALIZED_NAME_NAME = "name";
  @SerializedName(SERIALIZED_NAME_NAME)
  @javax.annotation.Nullable
  private String name;

  public static final String SERIALIZED_NAME_DISPLAY_NAME = "display_name";
  @SerializedName(SERIALIZED_NAME_DISPLAY_NAME)
  @javax.annotation.Nullable
  private String displayName;

  public static final String SERIALIZED_NAME_DESCRIPTION = "description";
  @SerializedName(SERIALIZED_NAME_DESCRIPTION)
  @javax.annotation.Nullable
  private String description;

  public static final String SERIALIZED_NAME_LABEL = "label";
  @SerializedName(SERIALIZED_NAME_LABEL)
  @javax.annotation.Nullable
  private String label;

  public static final String SERIALIZED_NAME_ENABLED = "enabled";
  @SerializedName(SERIALIZED_NAME_ENABLED)
  @javax.annotation.Nullable
  private Boolean enabled;

  public static final String SERIALIZED_NAME_LINE = "line";
  @SerializedName(SERIALIZED_NAME_LINE)
  @javax.annotation.Nullable
  private Line line;

  public static final String SERIALIZED_NAME_MACHINE_ID = "machine_id";
  @SerializedName(SERIALIZED_NAME_MACHINE_ID)
  @javax.annotation.Nullable
  private UUID machineId;

  public static final String SERIALIZED_NAME_MACRO_ID = "macro_id";
  @SerializedName(SERIALIZED_NAME_MACRO_ID)
  @javax.annotation.Nullable
  private UUID macroId;

  public static final String SERIALIZED_NAME_VARIABLES = "variables";
  @SerializedName(SERIALIZED_NAME_VARIABLES)
  @javax.annotation.Nullable
  private Map<String, String> variables = new HashMap<>();

  public static final String SERIALIZED_NAME_COLUMN_CONFIG = "column_config";
  @SerializedName(SERIALIZED_NAME_COLUMN_CONFIG)
  @javax.annotation.Nullable
  private Map<String, String> columnConfig = new HashMap<>();

  public static final String SERIALIZED_NAME_SCHEDULE = "schedule";
  @SerializedName(SERIALIZED_NAME_SCHEDULE)
  @javax.annotation.Nullable
  private String schedule;

  public static final String SERIALIZED_NAME_USE_DELTASUM = "use_deltasum";
  @SerializedName(SERIALIZED_NAME_USE_DELTASUM)
  @javax.annotation.Nullable
  private Boolean useDeltasum;

  public static final String SERIALIZED_NAME_DISPLAY_DECIMALS = "display_decimals";
  @SerializedName(SERIALIZED_NAME_DISPLAY_DECIMALS)
  @javax.annotation.Nullable
  private Integer displayDecimals;

  public static final String SERIALIZED_NAME_UNIT_ID = "unit_id";
  @SerializedName(SERIALIZED_NAME_UNIT_ID)
  @javax.annotation.Nullable
  private Integer unitId;

  public OQLGeneratedMetric() {
  }

  public OQLGeneratedMetric(
     String name, 
     Line line
  ) {
    this();
    this.name = name;
    this.line = line;
  }

  public OQLGeneratedMetric id(@javax.annotation.Nullable UUID id) {
    this.id = id;
    return this;
  }

  /**
   * Get id
   * @return id
   */
  @javax.annotation.Nullable
  public UUID getId() {
    return id;
  }

  public void setId(@javax.annotation.Nullable UUID id) {
    this.id = id;
  }


  /**
   * The published metric name, &#x60;display_name&#x60; in snake_case.
   * @return name
   */
  @javax.annotation.Nullable
  public String getName() {
    return name;
  }



  public OQLGeneratedMetric displayName(@javax.annotation.Nullable String displayName) {
    this.displayName = displayName;
    return this;
  }

  /**
   * Get displayName
   * @return displayName
   */
  @javax.annotation.Nullable
  public String getDisplayName() {
    return displayName;
  }

  public void setDisplayName(@javax.annotation.Nullable String displayName) {
    this.displayName = displayName;
  }


  public OQLGeneratedMetric description(@javax.annotation.Nullable String description) {
    this.description = description;
    return this;
  }

  /**
   * Get description
   * @return description
   */
  @javax.annotation.Nullable
  public String getDescription() {
    return description;
  }

  public void setDescription(@javax.annotation.Nullable String description) {
    this.description = description;
  }


  public OQLGeneratedMetric label(@javax.annotation.Nullable String label) {
    this.label = label;
    return this;
  }

  /**
   * Get label
   * @return label
   */
  @javax.annotation.Nullable
  public String getLabel() {
    return label;
  }

  public void setLabel(@javax.annotation.Nullable String label) {
    this.label = label;
  }


  public OQLGeneratedMetric enabled(@javax.annotation.Nullable Boolean enabled) {
    this.enabled = enabled;
    return this;
  }

  /**
   * Get enabled
   * @return enabled
   */
  @javax.annotation.Nullable
  public Boolean getEnabled() {
    return enabled;
  }

  public void setEnabled(@javax.annotation.Nullable Boolean enabled) {
    this.enabled = enabled;
  }


  /**
   * The line of &#x60;machine_id&#x60;, where the metric is published.
   * @return line
   */
  @javax.annotation.Nullable
  public Line getLine() {
    return line;
  }



  public OQLGeneratedMetric machineId(@javax.annotation.Nullable UUID machineId) {
    this.machineId = machineId;
    return this;
  }

  /**
   * Get machineId
   * @return machineId
   */
  @javax.annotation.Nullable
  public UUID getMachineId() {
    return machineId;
  }

  public void setMachineId(@javax.annotation.Nullable UUID machineId) {
    this.machineId = machineId;
  }


  public OQLGeneratedMetric macroId(@javax.annotation.Nullable UUID macroId) {
    this.macroId = macroId;
    return this;
  }

  /**
   * Get macroId
   * @return macroId
   */
  @javax.annotation.Nullable
  public UUID getMacroId() {
    return macroId;
  }

  public void setMacroId(@javax.annotation.Nullable UUID macroId) {
    this.macroId = macroId;
  }


  public OQLGeneratedMetric variables(@javax.annotation.Nullable Map<String, String> variables) {
    this.variables = variables;
    return this;
  }

  public OQLGeneratedMetric putVariablesItem(String key, String variablesItem) {
    if (this.variables == null) {
      this.variables = new HashMap<>();
    }
    this.variables.put(key, variablesItem);
    return this;
  }

  /**
   * Get variables
   * @return variables
   */
  @javax.annotation.Nullable
  public Map<String, String> getVariables() {
    return variables;
  }

  public void setVariables(@javax.annotation.Nullable Map<String, String> variables) {
    this.variables = variables;
  }


  public OQLGeneratedMetric columnConfig(@javax.annotation.Nullable Map<String, String> columnConfig) {
    this.columnConfig = columnConfig;
    return this;
  }

  public OQLGeneratedMetric putColumnConfigItem(String key, String columnConfigItem) {
    if (this.columnConfig == null) {
      this.columnConfig = new HashMap<>();
    }
    this.columnConfig.put(key, columnConfigItem);
    return this;
  }

  /**
   * Get columnConfig
   * @return columnConfig
   */
  @javax.annotation.Nullable
  public Map<String, String> getColumnConfig() {
    return columnConfig;
  }

  public void setColumnConfig(@javax.annotation.Nullable Map<String, String> columnConfig) {
    this.columnConfig = columnConfig;
  }


  public OQLGeneratedMetric schedule(@javax.annotation.Nullable String schedule) {
    this.schedule = schedule;
    return this;
  }

  /**
   * Get schedule
   * @return schedule
   */
  @javax.annotation.Nullable
  public String getSchedule() {
    return schedule;
  }

  public void setSchedule(@javax.annotation.Nullable String schedule) {
    this.schedule = schedule;
  }


  public OQLGeneratedMetric useDeltasum(@javax.annotation.Nullable Boolean useDeltasum) {
    this.useDeltasum = useDeltasum;
    return this;
  }

  /**
   * Get useDeltasum
   * @return useDeltasum
   */
  @javax.annotation.Nullable
  public Boolean getUseDeltasum() {
    return useDeltasum;
  }

  public void setUseDeltasum(@javax.annotation.Nullable Boolean useDeltasum) {
    this.useDeltasum = useDeltasum;
  }


  public OQLGeneratedMetric displayDecimals(@javax.annotation.Nullable Integer displayDecimals) {
    this.displayDecimals = displayDecimals;
    return this;
  }

  /**
   * Get displayDecimals
   * minimum: 0
   * @return displayDecimals
   */
  @javax.annotation.Nullable
  public Integer getDisplayDecimals() {
    return displayDecimals;
  }

  public void setDisplayDecimals(@javax.annotation.Nullable Integer displayDecimals) {
    this.displayDecimals = displayDecimals;
  }


  public OQLGeneratedMetric unitId(@javax.annotation.Nullable Integer unitId) {
    this.unitId = unitId;
    return this;
  }

  /**
   * Get unitId
   * @return unitId
   */
  @javax.annotation.Nullable
  public Integer getUnitId() {
    return unitId;
  }

  public void setUnitId(@javax.annotation.Nullable Integer unitId) {
    this.unitId = unitId;
  }



  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    OQLGeneratedMetric oqLGeneratedMetric = (OQLGeneratedMetric) o;
    return Objects.equals(this.id, oqLGeneratedMetric.id) &&
        Objects.equals(this.name, oqLGeneratedMetric.name) &&
        Objects.equals(this.displayName, oqLGeneratedMetric.displayName) &&
        Objects.equals(this.description, oqLGeneratedMetric.description) &&
        Objects.equals(this.label, oqLGeneratedMetric.label) &&
        Objects.equals(this.enabled, oqLGeneratedMetric.enabled) &&
        Objects.equals(this.line, oqLGeneratedMetric.line) &&
        Objects.equals(this.machineId, oqLGeneratedMetric.machineId) &&
        Objects.equals(this.macroId, oqLGeneratedMetric.macroId) &&
        Objects.equals(this.variables, oqLGeneratedMetric.variables) &&
        Objects.equals(this.columnConfig, oqLGeneratedMetric.columnConfig) &&
        Objects.equals(this.schedule, oqLGeneratedMetric.schedule) &&
        Objects.equals(this.useDeltasum, oqLGeneratedMetric.useDeltasum) &&
        Objects.equals(this.displayDecimals, oqLGeneratedMetric.displayDecimals) &&
        Objects.equals(this.unitId, oqLGeneratedMetric.unitId);
  }

  private static <T> boolean equalsNullable(JsonNullable<T> a, JsonNullable<T> b) {
    return a == b || (a != null && b != null && a.isPresent() && b.isPresent() && Objects.deepEquals(a.get(), b.get()));
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, name, displayName, description, label, enabled, line, machineId, macroId, variables, columnConfig, schedule, useDeltasum, displayDecimals, unitId);
  }

  private static <T> int hashCodeNullable(JsonNullable<T> a) {
    if (a == null) {
      return 1;
    }
    return a.isPresent() ? Arrays.deepHashCode(new Object[]{a.get()}) : 31;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class OQLGeneratedMetric {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    displayName: ").append(toIndentedString(displayName)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    label: ").append(toIndentedString(label)).append("\n");
    sb.append("    enabled: ").append(toIndentedString(enabled)).append("\n");
    sb.append("    line: ").append(toIndentedString(line)).append("\n");
    sb.append("    machineId: ").append(toIndentedString(machineId)).append("\n");
    sb.append("    macroId: ").append(toIndentedString(macroId)).append("\n");
    sb.append("    variables: ").append(toIndentedString(variables)).append("\n");
    sb.append("    columnConfig: ").append(toIndentedString(columnConfig)).append("\n");
    sb.append("    schedule: ").append(toIndentedString(schedule)).append("\n");
    sb.append("    useDeltasum: ").append(toIndentedString(useDeltasum)).append("\n");
    sb.append("    displayDecimals: ").append(toIndentedString(displayDecimals)).append("\n");
    sb.append("    unitId: ").append(toIndentedString(unitId)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(Object o) {
    return o == null ? "null" : o.toString().replace("\n", "\n    ");
  }


  public static HashSet<String> openapiFields;
  public static HashSet<String> openapiRequiredFields;

  static {
    // a set of all properties/fields (JSON key names)
    openapiFields = new HashSet<String>(Arrays.asList("id", "name", "display_name", "description", "label", "enabled", "line", "machine_id", "macro_id", "variables", "column_config", "schedule", "use_deltasum", "display_decimals", "unit_id"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to OQLGeneratedMetric
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!OQLGeneratedMetric.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in OQLGeneratedMetric is not found in the empty JSON string", OQLGeneratedMetric.openapiRequiredFields.toString()));
        }
      }

      Set<Map.Entry<String, JsonElement>> entries = jsonElement.getAsJsonObject().entrySet();
      // check to see if the JSON string contains additional fields
      for (Map.Entry<String, JsonElement> entry : entries) {
        if (!OQLGeneratedMetric.openapiFields.contains(entry.getKey())) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The field `%s` in the JSON string is not defined in the `OQLGeneratedMetric` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("id") != null && !jsonObj.get("id").isJsonNull()) && !jsonObj.get("id").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `id` to be a primitive type in the JSON string but got `%s`", jsonObj.get("id").toString()));
      }
      if ((jsonObj.get("name") != null && !jsonObj.get("name").isJsonNull()) && !jsonObj.get("name").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `name` to be a primitive type in the JSON string but got `%s`", jsonObj.get("name").toString()));
      }
      if ((jsonObj.get("display_name") != null && !jsonObj.get("display_name").isJsonNull()) && !jsonObj.get("display_name").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `display_name` to be a primitive type in the JSON string but got `%s`", jsonObj.get("display_name").toString()));
      }
      if ((jsonObj.get("description") != null && !jsonObj.get("description").isJsonNull()) && !jsonObj.get("description").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `description` to be a primitive type in the JSON string but got `%s`", jsonObj.get("description").toString()));
      }
      if ((jsonObj.get("label") != null && !jsonObj.get("label").isJsonNull()) && !jsonObj.get("label").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `label` to be a primitive type in the JSON string but got `%s`", jsonObj.get("label").toString()));
      }
      // validate the optional field `line`
      if (jsonObj.get("line") != null && !jsonObj.get("line").isJsonNull()) {
        Line.validateJsonElement(jsonObj.get("line"));
      }
      if ((jsonObj.get("machine_id") != null && !jsonObj.get("machine_id").isJsonNull()) && !jsonObj.get("machine_id").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `machine_id` to be a primitive type in the JSON string but got `%s`", jsonObj.get("machine_id").toString()));
      }
      if ((jsonObj.get("macro_id") != null && !jsonObj.get("macro_id").isJsonNull()) && !jsonObj.get("macro_id").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `macro_id` to be a primitive type in the JSON string but got `%s`", jsonObj.get("macro_id").toString()));
      }
      if ((jsonObj.get("schedule") != null && !jsonObj.get("schedule").isJsonNull()) && !jsonObj.get("schedule").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `schedule` to be a primitive type in the JSON string but got `%s`", jsonObj.get("schedule").toString()));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!OQLGeneratedMetric.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'OQLGeneratedMetric' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<OQLGeneratedMetric> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(OQLGeneratedMetric.class));

       return (TypeAdapter<T>) new TypeAdapter<OQLGeneratedMetric>() {
           @Override
           public void write(JsonWriter out, OQLGeneratedMetric value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public OQLGeneratedMetric read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of OQLGeneratedMetric given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of OQLGeneratedMetric
   * @throws IOException if the JSON string is invalid with respect to OQLGeneratedMetric
   */
  public static OQLGeneratedMetric fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, OQLGeneratedMetric.class);
  }

  /**
   * Convert an instance of OQLGeneratedMetric to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

