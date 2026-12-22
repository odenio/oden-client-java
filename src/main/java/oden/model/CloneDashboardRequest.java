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
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import oden.model.DashboardVariable;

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
 * CloneDashboardRequest
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2026-12-22T15:15:22.024644519Z[Etc/UTC]", comments = "Generator version: 7.23.0")
public class CloneDashboardRequest {
  public static final String SERIALIZED_NAME_SOURCE_DASHBOARD_ID = "source_dashboard_id";
  @SerializedName(SERIALIZED_NAME_SOURCE_DASHBOARD_ID)
  @javax.annotation.Nonnull
  private UUID sourceDashboardId;

  public static final String SERIALIZED_NAME_NAME = "name";
  @SerializedName(SERIALIZED_NAME_NAME)
  @javax.annotation.Nonnull
  private String name;

  public static final String SERIALIZED_NAME_DESCRIPTION = "description";
  @SerializedName(SERIALIZED_NAME_DESCRIPTION)
  @javax.annotation.Nullable
  private String description;

  public static final String SERIALIZED_NAME_PRIVATE = "private";
  @SerializedName(SERIALIZED_NAME_PRIVATE)
  @javax.annotation.Nullable
  private Boolean _private = false;

  public static final String SERIALIZED_NAME_NUM_COLUMNS = "num_columns";
  @SerializedName(SERIALIZED_NAME_NUM_COLUMNS)
  @javax.annotation.Nullable
  private Integer numColumns;

  public static final String SERIALIZED_NAME_VARIABLES = "variables";
  @SerializedName(SERIALIZED_NAME_VARIABLES)
  @javax.annotation.Nullable
  private List<DashboardVariable> variables = new ArrayList<>();

  public static final String SERIALIZED_NAME_USERGROUP_IDS = "usergroup_ids";
  @SerializedName(SERIALIZED_NAME_USERGROUP_IDS)
  @javax.annotation.Nullable
  private List<UUID> usergroupIds = new ArrayList<>();

  public static final String SERIALIZED_NAME_MODULE_NAME_REPLACEMENTS = "module_name_replacements";
  @SerializedName(SERIALIZED_NAME_MODULE_NAME_REPLACEMENTS)
  @javax.annotation.Nullable
  private Map<String, String> moduleNameReplacements = new HashMap<>();

  public CloneDashboardRequest() {
  }

  public CloneDashboardRequest sourceDashboardId(@javax.annotation.Nonnull UUID sourceDashboardId) {
    this.sourceDashboardId = sourceDashboardId;
    return this;
  }

  /**
   * Get sourceDashboardId
   * @return sourceDashboardId
   */
  @javax.annotation.Nonnull
  public UUID getSourceDashboardId() {
    return sourceDashboardId;
  }

  public void setSourceDashboardId(@javax.annotation.Nonnull UUID sourceDashboardId) {
    this.sourceDashboardId = sourceDashboardId;
  }


  public CloneDashboardRequest name(@javax.annotation.Nonnull String name) {
    this.name = name;
    return this;
  }

  /**
   * Get name
   * @return name
   */
  @javax.annotation.Nonnull
  public String getName() {
    return name;
  }

  public void setName(@javax.annotation.Nonnull String name) {
    this.name = name;
  }


  public CloneDashboardRequest description(@javax.annotation.Nullable String description) {
    this.description = description;
    return this;
  }

  /**
   * Copied from the source when omitted.
   * @return description
   */
  @javax.annotation.Nullable
  public String getDescription() {
    return description;
  }

  public void setDescription(@javax.annotation.Nullable String description) {
    this.description = description;
  }


  public CloneDashboardRequest _private(@javax.annotation.Nullable Boolean _private) {
    this._private = _private;
    return this;
  }

  /**
   * Get _private
   * @return _private
   */
  @javax.annotation.Nullable
  public Boolean getPrivate() {
    return _private;
  }

  public void setPrivate(@javax.annotation.Nullable Boolean _private) {
    this._private = _private;
  }


  public CloneDashboardRequest numColumns(@javax.annotation.Nullable Integer numColumns) {
    this.numColumns = numColumns;
    return this;
  }

  /**
   * Copied from the source when omitted.
   * minimum: 1
   * maximum: 3
   * @return numColumns
   */
  @javax.annotation.Nullable
  public Integer getNumColumns() {
    return numColumns;
  }

  public void setNumColumns(@javax.annotation.Nullable Integer numColumns) {
    this.numColumns = numColumns;
  }


  public CloneDashboardRequest variables(@javax.annotation.Nullable List<DashboardVariable> variables) {
    this.variables = variables;
    return this;
  }

  public CloneDashboardRequest addVariablesItem(DashboardVariable variablesItem) {
    if (this.variables == null) {
      this.variables = new ArrayList<>();
    }
    this.variables.add(variablesItem);
    return this;
  }

  /**
   * Copied from the source when omitted.
   * @return variables
   */
  @javax.annotation.Nullable
  public List<DashboardVariable> getVariables() {
    return variables;
  }

  public void setVariables(@javax.annotation.Nullable List<DashboardVariable> variables) {
    this.variables = variables;
  }


  public CloneDashboardRequest usergroupIds(@javax.annotation.Nullable List<UUID> usergroupIds) {
    this.usergroupIds = usergroupIds;
    return this;
  }

  public CloneDashboardRequest addUsergroupIdsItem(UUID usergroupIdsItem) {
    if (this.usergroupIds == null) {
      this.usergroupIds = new ArrayList<>();
    }
    this.usergroupIds.add(usergroupIdsItem);
    return this;
  }

  /**
   * User groups (teams) of your organization to attach.
   * @return usergroupIds
   */
  @javax.annotation.Nullable
  public List<UUID> getUsergroupIds() {
    return usergroupIds;
  }

  public void setUsergroupIds(@javax.annotation.Nullable List<UUID> usergroupIds) {
    this.usergroupIds = usergroupIds;
  }


  public CloneDashboardRequest moduleNameReplacements(@javax.annotation.Nullable Map<String, String> moduleNameReplacements) {
    this.moduleNameReplacements = moduleNameReplacements;
    return this;
  }

  public CloneDashboardRequest putModuleNameReplacementsItem(String key, String moduleNameReplacementsItem) {
    if (this.moduleNameReplacements == null) {
      this.moduleNameReplacements = new HashMap<>();
    }
    this.moduleNameReplacements.put(key, moduleNameReplacementsItem);
    return this;
  }

  /**
   * New module names keyed by the exact source module name.
   * @return moduleNameReplacements
   */
  @javax.annotation.Nullable
  public Map<String, String> getModuleNameReplacements() {
    return moduleNameReplacements;
  }

  public void setModuleNameReplacements(@javax.annotation.Nullable Map<String, String> moduleNameReplacements) {
    this.moduleNameReplacements = moduleNameReplacements;
  }



  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CloneDashboardRequest cloneDashboardRequest = (CloneDashboardRequest) o;
    return Objects.equals(this.sourceDashboardId, cloneDashboardRequest.sourceDashboardId) &&
        Objects.equals(this.name, cloneDashboardRequest.name) &&
        Objects.equals(this.description, cloneDashboardRequest.description) &&
        Objects.equals(this._private, cloneDashboardRequest._private) &&
        Objects.equals(this.numColumns, cloneDashboardRequest.numColumns) &&
        Objects.equals(this.variables, cloneDashboardRequest.variables) &&
        Objects.equals(this.usergroupIds, cloneDashboardRequest.usergroupIds) &&
        Objects.equals(this.moduleNameReplacements, cloneDashboardRequest.moduleNameReplacements);
  }

  @Override
  public int hashCode() {
    return Objects.hash(sourceDashboardId, name, description, _private, numColumns, variables, usergroupIds, moduleNameReplacements);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CloneDashboardRequest {\n");
    sb.append("    sourceDashboardId: ").append(toIndentedString(sourceDashboardId)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    _private: ").append(toIndentedString(_private)).append("\n");
    sb.append("    numColumns: ").append(toIndentedString(numColumns)).append("\n");
    sb.append("    variables: ").append(toIndentedString(variables)).append("\n");
    sb.append("    usergroupIds: ").append(toIndentedString(usergroupIds)).append("\n");
    sb.append("    moduleNameReplacements: ").append(toIndentedString(moduleNameReplacements)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("source_dashboard_id", "name", "description", "private", "num_columns", "variables", "usergroup_ids", "module_name_replacements"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("source_dashboard_id", "name"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to CloneDashboardRequest
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!CloneDashboardRequest.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in CloneDashboardRequest is not found in the empty JSON string", CloneDashboardRequest.openapiRequiredFields.toString()));
        }
      }

      Set<Map.Entry<String, JsonElement>> entries = jsonElement.getAsJsonObject().entrySet();
      // check to see if the JSON string contains additional fields
      for (Map.Entry<String, JsonElement> entry : entries) {
        if (!CloneDashboardRequest.openapiFields.contains(entry.getKey())) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The field `%s` in the JSON string is not defined in the `CloneDashboardRequest` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : CloneDashboardRequest.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (!jsonObj.get("source_dashboard_id").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `source_dashboard_id` to be a primitive type in the JSON string but got `%s`", jsonObj.get("source_dashboard_id").toString()));
      }
      if (!jsonObj.get("name").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `name` to be a primitive type in the JSON string but got `%s`", jsonObj.get("name").toString()));
      }
      if ((jsonObj.get("description") != null && !jsonObj.get("description").isJsonNull()) && !jsonObj.get("description").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `description` to be a primitive type in the JSON string but got `%s`", jsonObj.get("description").toString()));
      }
      if (jsonObj.get("variables") != null && !jsonObj.get("variables").isJsonNull()) {
        JsonArray jsonArrayvariables = jsonObj.getAsJsonArray("variables");
        if (jsonArrayvariables != null) {
          // ensure the json data is an array
          if (!jsonObj.get("variables").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `variables` to be an array in the JSON string but got `%s`", jsonObj.get("variables").toString()));
          }

          // validate the optional field `variables` (array)
          for (int i = 0; i < jsonArrayvariables.size(); i++) {
            DashboardVariable.validateJsonElement(jsonArrayvariables.get(i));
          };
        }
      }
      // ensure the optional json data is an array if present
      if (jsonObj.get("usergroup_ids") != null && !jsonObj.get("usergroup_ids").isJsonNull() && !jsonObj.get("usergroup_ids").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `usergroup_ids` to be an array in the JSON string but got `%s`", jsonObj.get("usergroup_ids").toString()));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!CloneDashboardRequest.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'CloneDashboardRequest' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<CloneDashboardRequest> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(CloneDashboardRequest.class));

       return (TypeAdapter<T>) new TypeAdapter<CloneDashboardRequest>() {
           @Override
           public void write(JsonWriter out, CloneDashboardRequest value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public CloneDashboardRequest read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of CloneDashboardRequest given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of CloneDashboardRequest
   * @throws IOException if the JSON string is invalid with respect to CloneDashboardRequest
   */
  public static CloneDashboardRequest fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, CloneDashboardRequest.class);
  }

  /**
   * Convert an instance of CloneDashboardRequest to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

