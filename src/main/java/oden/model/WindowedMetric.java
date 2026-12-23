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
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import oden.model.Line;
import oden.model.SetCalculatedMetricRequestMachine;
import oden.model.WindowedMetricSourceMetricsInner;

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
 * A windowed metric (deprecated: read and delete only). Exactly one of &#x60;template_name&#x60; and &#x60;formula&#x60; is set. 
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2026-12-23T18:18:19.304523155Z[Etc/UTC]", comments = "Generator version: 7.23.0")
public class WindowedMetric {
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

  public static final String SERIALIZED_NAME_VISIBLE = "visible";
  @SerializedName(SERIALIZED_NAME_VISIBLE)
  @javax.annotation.Nullable
  private Boolean visible;

  public static final String SERIALIZED_NAME_USE_DELTASUM = "use_deltasum";
  @SerializedName(SERIALIZED_NAME_USE_DELTASUM)
  @javax.annotation.Nullable
  private Boolean useDeltasum;

  public static final String SERIALIZED_NAME_UNIT_ID = "unit_id";
  @SerializedName(SERIALIZED_NAME_UNIT_ID)
  @javax.annotation.Nullable
  private Integer unitId;

  public static final String SERIALIZED_NAME_DISPLAY_DECIMALS = "display_decimals";
  @SerializedName(SERIALIZED_NAME_DISPLAY_DECIMALS)
  @javax.annotation.Nullable
  private Integer displayDecimals;

  public static final String SERIALIZED_NAME_WINDOW_SIZE = "window_size";
  @SerializedName(SERIALIZED_NAME_WINDOW_SIZE)
  @javax.annotation.Nullable
  private Integer windowSize;

  public static final String SERIALIZED_NAME_WINDOW_SLIDE = "window_slide";
  @SerializedName(SERIALIZED_NAME_WINDOW_SLIDE)
  @javax.annotation.Nullable
  private Integer windowSlide;

  public static final String SERIALIZED_NAME_TEMPLATE_NAME = "template_name";
  @SerializedName(SERIALIZED_NAME_TEMPLATE_NAME)
  @javax.annotation.Nullable
  private String templateName;

  public static final String SERIALIZED_NAME_FORMULA = "formula";
  @SerializedName(SERIALIZED_NAME_FORMULA)
  @javax.annotation.Nullable
  private String formula;

  public static final String SERIALIZED_NAME_REVISION = "revision";
  @SerializedName(SERIALIZED_NAME_REVISION)
  @javax.annotation.Nullable
  private Integer revision;

  public static final String SERIALIZED_NAME_MACHINE = "machine";
  @SerializedName(SERIALIZED_NAME_MACHINE)
  @javax.annotation.Nullable
  private SetCalculatedMetricRequestMachine machine;

  public static final String SERIALIZED_NAME_LINE = "line";
  @SerializedName(SERIALIZED_NAME_LINE)
  @javax.annotation.Nullable
  private Line line;

  public static final String SERIALIZED_NAME_SOURCE_METRICS = "source_metrics";
  @SerializedName(SERIALIZED_NAME_SOURCE_METRICS)
  @javax.annotation.Nullable
  private List<WindowedMetricSourceMetricsInner> sourceMetrics = new ArrayList<>();

  public WindowedMetric() {
  }

  public WindowedMetric(
     Integer revision
  ) {
    this();
    this.revision = revision;
  }

  public WindowedMetric id(@javax.annotation.Nullable UUID id) {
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


  public WindowedMetric name(@javax.annotation.Nullable String name) {
    this.name = name;
    return this;
  }

  /**
   * Get name
   * @return name
   */
  @javax.annotation.Nullable
  public String getName() {
    return name;
  }

  public void setName(@javax.annotation.Nullable String name) {
    this.name = name;
  }


  public WindowedMetric displayName(@javax.annotation.Nullable String displayName) {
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


  public WindowedMetric description(@javax.annotation.Nullable String description) {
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


  public WindowedMetric visible(@javax.annotation.Nullable Boolean visible) {
    this.visible = visible;
    return this;
  }

  /**
   * Get visible
   * @return visible
   */
  @javax.annotation.Nullable
  public Boolean getVisible() {
    return visible;
  }

  public void setVisible(@javax.annotation.Nullable Boolean visible) {
    this.visible = visible;
  }


  public WindowedMetric useDeltasum(@javax.annotation.Nullable Boolean useDeltasum) {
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


  public WindowedMetric unitId(@javax.annotation.Nullable Integer unitId) {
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


  public WindowedMetric displayDecimals(@javax.annotation.Nullable Integer displayDecimals) {
    this.displayDecimals = displayDecimals;
    return this;
  }

  /**
   * Get displayDecimals
   * @return displayDecimals
   */
  @javax.annotation.Nullable
  public Integer getDisplayDecimals() {
    return displayDecimals;
  }

  public void setDisplayDecimals(@javax.annotation.Nullable Integer displayDecimals) {
    this.displayDecimals = displayDecimals;
  }


  public WindowedMetric windowSize(@javax.annotation.Nullable Integer windowSize) {
    this.windowSize = windowSize;
    return this;
  }

  /**
   * Get windowSize
   * @return windowSize
   */
  @javax.annotation.Nullable
  public Integer getWindowSize() {
    return windowSize;
  }

  public void setWindowSize(@javax.annotation.Nullable Integer windowSize) {
    this.windowSize = windowSize;
  }


  public WindowedMetric windowSlide(@javax.annotation.Nullable Integer windowSlide) {
    this.windowSlide = windowSlide;
    return this;
  }

  /**
   * Get windowSlide
   * @return windowSlide
   */
  @javax.annotation.Nullable
  public Integer getWindowSlide() {
    return windowSlide;
  }

  public void setWindowSlide(@javax.annotation.Nullable Integer windowSlide) {
    this.windowSlide = windowSlide;
  }


  public WindowedMetric templateName(@javax.annotation.Nullable String templateName) {
    this.templateName = templateName;
    return this;
  }

  /**
   * Get templateName
   * @return templateName
   */
  @javax.annotation.Nullable
  public String getTemplateName() {
    return templateName;
  }

  public void setTemplateName(@javax.annotation.Nullable String templateName) {
    this.templateName = templateName;
  }


  public WindowedMetric formula(@javax.annotation.Nullable String formula) {
    this.formula = formula;
    return this;
  }

  /**
   * A JavaScript expression over the source metrics&#39; &#x60;var_name&#x60;s.
   * @return formula
   */
  @javax.annotation.Nullable
  public String getFormula() {
    return formula;
  }

  public void setFormula(@javax.annotation.Nullable String formula) {
    this.formula = formula;
  }


  /**
   * Get revision
   * @return revision
   */
  @javax.annotation.Nullable
  public Integer getRevision() {
    return revision;
  }



  public WindowedMetric machine(@javax.annotation.Nullable SetCalculatedMetricRequestMachine machine) {
    this.machine = machine;
    return this;
  }

  /**
   * Get machine
   * @return machine
   */
  @javax.annotation.Nullable
  public SetCalculatedMetricRequestMachine getMachine() {
    return machine;
  }

  public void setMachine(@javax.annotation.Nullable SetCalculatedMetricRequestMachine machine) {
    this.machine = machine;
  }


  public WindowedMetric line(@javax.annotation.Nullable Line line) {
    this.line = line;
    return this;
  }

  /**
   * Get line
   * @return line
   */
  @javax.annotation.Nullable
  public Line getLine() {
    return line;
  }

  public void setLine(@javax.annotation.Nullable Line line) {
    this.line = line;
  }


  public WindowedMetric sourceMetrics(@javax.annotation.Nullable List<WindowedMetricSourceMetricsInner> sourceMetrics) {
    this.sourceMetrics = sourceMetrics;
    return this;
  }

  public WindowedMetric addSourceMetricsItem(WindowedMetricSourceMetricsInner sourceMetricsItem) {
    if (this.sourceMetrics == null) {
      this.sourceMetrics = new ArrayList<>();
    }
    this.sourceMetrics.add(sourceMetricsItem);
    return this;
  }

  /**
   * Get sourceMetrics
   * @return sourceMetrics
   */
  @javax.annotation.Nullable
  public List<WindowedMetricSourceMetricsInner> getSourceMetrics() {
    return sourceMetrics;
  }

  public void setSourceMetrics(@javax.annotation.Nullable List<WindowedMetricSourceMetricsInner> sourceMetrics) {
    this.sourceMetrics = sourceMetrics;
  }



  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    WindowedMetric windowedMetric = (WindowedMetric) o;
    return Objects.equals(this.id, windowedMetric.id) &&
        Objects.equals(this.name, windowedMetric.name) &&
        Objects.equals(this.displayName, windowedMetric.displayName) &&
        Objects.equals(this.description, windowedMetric.description) &&
        Objects.equals(this.visible, windowedMetric.visible) &&
        Objects.equals(this.useDeltasum, windowedMetric.useDeltasum) &&
        Objects.equals(this.unitId, windowedMetric.unitId) &&
        Objects.equals(this.displayDecimals, windowedMetric.displayDecimals) &&
        Objects.equals(this.windowSize, windowedMetric.windowSize) &&
        Objects.equals(this.windowSlide, windowedMetric.windowSlide) &&
        Objects.equals(this.templateName, windowedMetric.templateName) &&
        Objects.equals(this.formula, windowedMetric.formula) &&
        Objects.equals(this.revision, windowedMetric.revision) &&
        Objects.equals(this.machine, windowedMetric.machine) &&
        Objects.equals(this.line, windowedMetric.line) &&
        Objects.equals(this.sourceMetrics, windowedMetric.sourceMetrics);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, name, displayName, description, visible, useDeltasum, unitId, displayDecimals, windowSize, windowSlide, templateName, formula, revision, machine, line, sourceMetrics);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class WindowedMetric {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    displayName: ").append(toIndentedString(displayName)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    visible: ").append(toIndentedString(visible)).append("\n");
    sb.append("    useDeltasum: ").append(toIndentedString(useDeltasum)).append("\n");
    sb.append("    unitId: ").append(toIndentedString(unitId)).append("\n");
    sb.append("    displayDecimals: ").append(toIndentedString(displayDecimals)).append("\n");
    sb.append("    windowSize: ").append(toIndentedString(windowSize)).append("\n");
    sb.append("    windowSlide: ").append(toIndentedString(windowSlide)).append("\n");
    sb.append("    templateName: ").append(toIndentedString(templateName)).append("\n");
    sb.append("    formula: ").append(toIndentedString(formula)).append("\n");
    sb.append("    revision: ").append(toIndentedString(revision)).append("\n");
    sb.append("    machine: ").append(toIndentedString(machine)).append("\n");
    sb.append("    line: ").append(toIndentedString(line)).append("\n");
    sb.append("    sourceMetrics: ").append(toIndentedString(sourceMetrics)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("id", "name", "display_name", "description", "visible", "use_deltasum", "unit_id", "display_decimals", "window_size", "window_slide", "template_name", "formula", "revision", "machine", "line", "source_metrics"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to WindowedMetric
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!WindowedMetric.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in WindowedMetric is not found in the empty JSON string", WindowedMetric.openapiRequiredFields.toString()));
        }
      }

      Set<Map.Entry<String, JsonElement>> entries = jsonElement.getAsJsonObject().entrySet();
      // check to see if the JSON string contains additional fields
      for (Map.Entry<String, JsonElement> entry : entries) {
        if (!WindowedMetric.openapiFields.contains(entry.getKey())) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The field `%s` in the JSON string is not defined in the `WindowedMetric` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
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
      if ((jsonObj.get("template_name") != null && !jsonObj.get("template_name").isJsonNull()) && !jsonObj.get("template_name").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `template_name` to be a primitive type in the JSON string but got `%s`", jsonObj.get("template_name").toString()));
      }
      if ((jsonObj.get("formula") != null && !jsonObj.get("formula").isJsonNull()) && !jsonObj.get("formula").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `formula` to be a primitive type in the JSON string but got `%s`", jsonObj.get("formula").toString()));
      }
      // validate the optional field `machine`
      if (jsonObj.get("machine") != null && !jsonObj.get("machine").isJsonNull()) {
        SetCalculatedMetricRequestMachine.validateJsonElement(jsonObj.get("machine"));
      }
      // validate the optional field `line`
      if (jsonObj.get("line") != null && !jsonObj.get("line").isJsonNull()) {
        Line.validateJsonElement(jsonObj.get("line"));
      }
      if (jsonObj.get("source_metrics") != null && !jsonObj.get("source_metrics").isJsonNull()) {
        JsonArray jsonArraysourceMetrics = jsonObj.getAsJsonArray("source_metrics");
        if (jsonArraysourceMetrics != null) {
          // ensure the json data is an array
          if (!jsonObj.get("source_metrics").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `source_metrics` to be an array in the JSON string but got `%s`", jsonObj.get("source_metrics").toString()));
          }

          // validate the optional field `source_metrics` (array)
          for (int i = 0; i < jsonArraysourceMetrics.size(); i++) {
            WindowedMetricSourceMetricsInner.validateJsonElement(jsonArraysourceMetrics.get(i));
          };
        }
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!WindowedMetric.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'WindowedMetric' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<WindowedMetric> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(WindowedMetric.class));

       return (TypeAdapter<T>) new TypeAdapter<WindowedMetric>() {
           @Override
           public void write(JsonWriter out, WindowedMetric value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public WindowedMetric read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of WindowedMetric given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of WindowedMetric
   * @throws IOException if the JSON string is invalid with respect to WindowedMetric
   */
  public static WindowedMetric fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, WindowedMetric.class);
  }

  /**
   * Convert an instance of WindowedMetric to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

