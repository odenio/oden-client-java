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
import java.util.UUID;
import oden.model.Factory;
import oden.model.Match;
import oden.model.WorkflowMode;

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
 * An entity representing a single line of production.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2026-12-22T13:57:13.788375231Z[Etc/UTC]", comments = "Generator version: 7.23.0")
public class Line {
  public static final String SERIALIZED_NAME_ID = "id";
  @SerializedName(SERIALIZED_NAME_ID)
  @javax.annotation.Nullable
  private UUID id;

  public static final String SERIALIZED_NAME_NAME = "name";
  @SerializedName(SERIALIZED_NAME_NAME)
  @javax.annotation.Nullable
  private String name;

  public static final String SERIALIZED_NAME_SECONDARY_NAME = "secondary_name";
  @SerializedName(SERIALIZED_NAME_SECONDARY_NAME)
  @javax.annotation.Nullable
  private String secondaryName;

  public static final String SERIALIZED_NAME_FACTORY = "factory";
  @SerializedName(SERIALIZED_NAME_FACTORY)
  @javax.annotation.Nullable
  private Factory factory;

  public static final String SERIALIZED_NAME_VISIBLE = "visible";
  @SerializedName(SERIALIZED_NAME_VISIBLE)
  @javax.annotation.Nullable
  private Boolean visible;

  public static final String SERIALIZED_NAME_WORKFLOW_RUNS = "workflow_runs";
  @SerializedName(SERIALIZED_NAME_WORKFLOW_RUNS)
  @javax.annotation.Nullable
  private WorkflowMode workflowRuns;

  public static final String SERIALIZED_NAME_WORKFLOW_BATCHES = "workflow_batches";
  @SerializedName(SERIALIZED_NAME_WORKFLOW_BATCHES)
  @javax.annotation.Nullable
  private WorkflowMode workflowBatches;

  public static final String SERIALIZED_NAME_WORKFLOW_STATES = "workflow_states";
  @SerializedName(SERIALIZED_NAME_WORKFLOW_STATES)
  @javax.annotation.Nullable
  private WorkflowMode workflowStates;

  public static final String SERIALIZED_NAME_MATCH = "match";
  @SerializedName(SERIALIZED_NAME_MATCH)
  @javax.annotation.Nullable
  private Match match = Match.UNIQUE;

  public Line() {
  }

  public Line id(@javax.annotation.Nullable UUID id) {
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


  public Line name(@javax.annotation.Nullable String name) {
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


  public Line secondaryName(@javax.annotation.Nullable String secondaryName) {
    this.secondaryName = secondaryName;
    return this;
  }

  /**
   * Get secondaryName
   * @return secondaryName
   */
  @javax.annotation.Nullable
  public String getSecondaryName() {
    return secondaryName;
  }

  public void setSecondaryName(@javax.annotation.Nullable String secondaryName) {
    this.secondaryName = secondaryName;
  }


  public Line factory(@javax.annotation.Nullable Factory factory) {
    this.factory = factory;
    return this;
  }

  /**
   * Get factory
   * @return factory
   */
  @javax.annotation.Nullable
  public Factory getFactory() {
    return factory;
  }

  public void setFactory(@javax.annotation.Nullable Factory factory) {
    this.factory = factory;
  }


  public Line visible(@javax.annotation.Nullable Boolean visible) {
    this.visible = visible;
    return this;
  }

  /**
   * Hidden lines are kept but not shown to users.
   * @return visible
   */
  @javax.annotation.Nullable
  public Boolean getVisible() {
    return visible;
  }

  public void setVisible(@javax.annotation.Nullable Boolean visible) {
    this.visible = visible;
  }


  public Line workflowRuns(@javax.annotation.Nullable WorkflowMode workflowRuns) {
    this.workflowRuns = workflowRuns;
    return this;
  }

  /**
   * Get workflowRuns
   * @return workflowRuns
   */
  @javax.annotation.Nullable
  public WorkflowMode getWorkflowRuns() {
    return workflowRuns;
  }

  public void setWorkflowRuns(@javax.annotation.Nullable WorkflowMode workflowRuns) {
    this.workflowRuns = workflowRuns;
  }


  public Line workflowBatches(@javax.annotation.Nullable WorkflowMode workflowBatches) {
    this.workflowBatches = workflowBatches;
    return this;
  }

  /**
   * Get workflowBatches
   * @return workflowBatches
   */
  @javax.annotation.Nullable
  public WorkflowMode getWorkflowBatches() {
    return workflowBatches;
  }

  public void setWorkflowBatches(@javax.annotation.Nullable WorkflowMode workflowBatches) {
    this.workflowBatches = workflowBatches;
  }


  public Line workflowStates(@javax.annotation.Nullable WorkflowMode workflowStates) {
    this.workflowStates = workflowStates;
    return this;
  }

  /**
   * Get workflowStates
   * @return workflowStates
   */
  @javax.annotation.Nullable
  public WorkflowMode getWorkflowStates() {
    return workflowStates;
  }

  public void setWorkflowStates(@javax.annotation.Nullable WorkflowMode workflowStates) {
    this.workflowStates = workflowStates;
  }


  public Line match(@javax.annotation.Nullable Match match) {
    this.match = match;
    return this;
  }

  /**
   * Get match
   * @return match
   */
  @javax.annotation.Nullable
  public Match getMatch() {
    return match;
  }

  public void setMatch(@javax.annotation.Nullable Match match) {
    this.match = match;
  }



  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Line line = (Line) o;
    return Objects.equals(this.id, line.id) &&
        Objects.equals(this.name, line.name) &&
        Objects.equals(this.secondaryName, line.secondaryName) &&
        Objects.equals(this.factory, line.factory) &&
        Objects.equals(this.visible, line.visible) &&
        Objects.equals(this.workflowRuns, line.workflowRuns) &&
        Objects.equals(this.workflowBatches, line.workflowBatches) &&
        Objects.equals(this.workflowStates, line.workflowStates) &&
        Objects.equals(this.match, line.match);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, name, secondaryName, factory, visible, workflowRuns, workflowBatches, workflowStates, match);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Line {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    secondaryName: ").append(toIndentedString(secondaryName)).append("\n");
    sb.append("    factory: ").append(toIndentedString(factory)).append("\n");
    sb.append("    visible: ").append(toIndentedString(visible)).append("\n");
    sb.append("    workflowRuns: ").append(toIndentedString(workflowRuns)).append("\n");
    sb.append("    workflowBatches: ").append(toIndentedString(workflowBatches)).append("\n");
    sb.append("    workflowStates: ").append(toIndentedString(workflowStates)).append("\n");
    sb.append("    match: ").append(toIndentedString(match)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("id", "name", "secondary_name", "factory", "visible", "workflow_runs", "workflow_batches", "workflow_states", "match"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to Line
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!Line.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in Line is not found in the empty JSON string", Line.openapiRequiredFields.toString()));
        }
      }

      Set<Map.Entry<String, JsonElement>> entries = jsonElement.getAsJsonObject().entrySet();
      // check to see if the JSON string contains additional fields
      for (Map.Entry<String, JsonElement> entry : entries) {
        if (!Line.openapiFields.contains(entry.getKey())) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The field `%s` in the JSON string is not defined in the `Line` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("id") != null && !jsonObj.get("id").isJsonNull()) && !jsonObj.get("id").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `id` to be a primitive type in the JSON string but got `%s`", jsonObj.get("id").toString()));
      }
      if ((jsonObj.get("name") != null && !jsonObj.get("name").isJsonNull()) && !jsonObj.get("name").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `name` to be a primitive type in the JSON string but got `%s`", jsonObj.get("name").toString()));
      }
      if ((jsonObj.get("secondary_name") != null && !jsonObj.get("secondary_name").isJsonNull()) && !jsonObj.get("secondary_name").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `secondary_name` to be a primitive type in the JSON string but got `%s`", jsonObj.get("secondary_name").toString()));
      }
      // validate the optional field `factory`
      if (jsonObj.get("factory") != null && !jsonObj.get("factory").isJsonNull()) {
        Factory.validateJsonElement(jsonObj.get("factory"));
      }
      // validate the optional field `workflow_runs`
      if (jsonObj.get("workflow_runs") != null && !jsonObj.get("workflow_runs").isJsonNull()) {
        WorkflowMode.validateJsonElement(jsonObj.get("workflow_runs"));
      }
      // validate the optional field `workflow_batches`
      if (jsonObj.get("workflow_batches") != null && !jsonObj.get("workflow_batches").isJsonNull()) {
        WorkflowMode.validateJsonElement(jsonObj.get("workflow_batches"));
      }
      // validate the optional field `workflow_states`
      if (jsonObj.get("workflow_states") != null && !jsonObj.get("workflow_states").isJsonNull()) {
        WorkflowMode.validateJsonElement(jsonObj.get("workflow_states"));
      }
      // validate the optional field `match`
      if (jsonObj.get("match") != null && !jsonObj.get("match").isJsonNull()) {
        Match.validateJsonElement(jsonObj.get("match"));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!Line.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'Line' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<Line> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(Line.class));

       return (TypeAdapter<T>) new TypeAdapter<Line>() {
           @Override
           public void write(JsonWriter out, Line value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public Line read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of Line given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of Line
   * @throws IOException if the JSON string is invalid with respect to Line
   */
  public static Line fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, Line.class);
  }

  /**
   * Convert an instance of Line to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

