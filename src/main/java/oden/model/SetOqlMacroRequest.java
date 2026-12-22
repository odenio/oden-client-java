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
 * Create (omit &#x60;id&#x60;; &#x60;name&#x60; and &#x60;expansion&#x60; required) or update (with &#x60;id&#x60;; omitted fields are preserved) an OQL macro. 
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2026-12-22T11:53:50.159773346Z[Etc/UTC]", comments = "Generator version: 7.23.0")
public class SetOqlMacroRequest {
  public static final String SERIALIZED_NAME_ID = "id";
  @SerializedName(SERIALIZED_NAME_ID)
  @javax.annotation.Nullable
  private UUID id;

  public static final String SERIALIZED_NAME_NAME = "name";
  @SerializedName(SERIALIZED_NAME_NAME)
  @javax.annotation.Nullable
  private String name;

  public static final String SERIALIZED_NAME_EXPANSION = "expansion";
  @SerializedName(SERIALIZED_NAME_EXPANSION)
  @javax.annotation.Nullable
  private String expansion;

  public static final String SERIALIZED_NAME_DESCRIPTION = "description";
  @SerializedName(SERIALIZED_NAME_DESCRIPTION)
  @javax.annotation.Nullable
  private String description;

  public static final String SERIALIZED_NAME_VARIABLES = "variables";
  @SerializedName(SERIALIZED_NAME_VARIABLES)
  @javax.annotation.Nullable
  private Object variables = null;

  public static final String SERIALIZED_NAME_RETURNS = "returns";
  @SerializedName(SERIALIZED_NAME_RETURNS)
  @javax.annotation.Nullable
  private Object returns = null;

  public static final String SERIALIZED_NAME_UPDATE_FREQUENCY = "update_frequency";
  @SerializedName(SERIALIZED_NAME_UPDATE_FREQUENCY)
  @javax.annotation.Nullable
  private Object updateFrequency = null;

  public static final String SERIALIZED_NAME_FORGE_ENABLED = "forge_enabled";
  @SerializedName(SERIALIZED_NAME_FORGE_ENABLED)
  @javax.annotation.Nullable
  private Boolean forgeEnabled;

  public static final String SERIALIZED_NAME_GLOBAL = "global";
  @SerializedName(SERIALIZED_NAME_GLOBAL)
  @javax.annotation.Nullable
  private Boolean global;

  public SetOqlMacroRequest() {
  }

  public SetOqlMacroRequest id(@javax.annotation.Nullable UUID id) {
    this.id = id;
    return this;
  }

  /**
   * The macro to update. Omit to create.
   * @return id
   */
  @javax.annotation.Nullable
  public UUID getId() {
    return id;
  }

  public void setId(@javax.annotation.Nullable UUID id) {
    this.id = id;
  }


  public SetOqlMacroRequest name(@javax.annotation.Nullable String name) {
    this.name = name;
    return this;
  }

  /**
   * The macro&#39;s call signature, e.g. &#x60;line_oee($line_id, $start, $end)&#x60;. Required on create.
   * @return name
   */
  @javax.annotation.Nullable
  public String getName() {
    return name;
  }

  public void setName(@javax.annotation.Nullable String name) {
    this.name = name;
  }


  public SetOqlMacroRequest expansion(@javax.annotation.Nullable String expansion) {
    this.expansion = expansion;
    return this;
  }

  /**
   * The OQL body, with &#x60;$variable&#x60; placeholders. Required on create.
   * @return expansion
   */
  @javax.annotation.Nullable
  public String getExpansion() {
    return expansion;
  }

  public void setExpansion(@javax.annotation.Nullable String expansion) {
    this.expansion = expansion;
  }


  public SetOqlMacroRequest description(@javax.annotation.Nullable String description) {
    this.description = description;
    return this;
  }

  /**
   * Human-readable description. On update, &#x60;\&quot;\&quot;&#x60; clears it.
   * @return description
   */
  @javax.annotation.Nullable
  public String getDescription() {
    return description;
  }

  public void setDescription(@javax.annotation.Nullable String description) {
    this.description = description;
  }


  public SetOqlMacroRequest variables(@javax.annotation.Nullable Object variables) {
    this.variables = variables;
    return this;
  }

  /**
   * Variable definitions, a JSON object. On update, &#x60;null&#x60; clears them.
   * @return variables
   */
  @javax.annotation.Nullable
  public Object getVariables() {
    return variables;
  }

  public void setVariables(@javax.annotation.Nullable Object variables) {
    this.variables = variables;
  }


  public SetOqlMacroRequest returns(@javax.annotation.Nullable Object returns) {
    this.returns = returns;
    return this;
  }

  /**
   * Return column schema; setting it makes the macro usable as a Page Builder dataset, e.g. &#x60;[{\&quot;name\&quot;: \&quot;value\&quot;, \&quot;type\&quot;: \&quot;number\&quot;, \&quot;index\&quot;: 0}]&#x60;. On update, &#x60;null&#x60; clears it. 
   * @return returns
   */
  @javax.annotation.Nullable
  public Object getReturns() {
    return returns;
  }

  public void setReturns(@javax.annotation.Nullable Object returns) {
    this.returns = returns;
  }


  public SetOqlMacroRequest updateFrequency(@javax.annotation.Nullable Object updateFrequency) {
    this.updateFrequency = updateFrequency;
    return this;
  }

  /**
   * Polling interval configuration, a JSON object. On update, &#x60;null&#x60; clears it.
   * @return updateFrequency
   */
  @javax.annotation.Nullable
  public Object getUpdateFrequency() {
    return updateFrequency;
  }

  public void setUpdateFrequency(@javax.annotation.Nullable Object updateFrequency) {
    this.updateFrequency = updateFrequency;
  }


  public SetOqlMacroRequest forgeEnabled(@javax.annotation.Nullable Boolean forgeEnabled) {
    this.forgeEnabled = forgeEnabled;
    return this;
  }

  /**
   * Whether Forge may use the macro. Oden admins only.
   * @return forgeEnabled
   */
  @javax.annotation.Nullable
  public Boolean getForgeEnabled() {
    return forgeEnabled;
  }

  public void setForgeEnabled(@javax.annotation.Nullable Boolean forgeEnabled) {
    this.forgeEnabled = forgeEnabled;
  }


  public SetOqlMacroRequest global(@javax.annotation.Nullable Boolean global) {
    this.global = global;
    return this;
  }

  /**
   * Create only: true creates a global macro shared by every organization instead of one in your organization. Oden admins only. Ignored on update; a macro&#39;s owner never changes. 
   * @return global
   */
  @javax.annotation.Nullable
  public Boolean getGlobal() {
    return global;
  }

  public void setGlobal(@javax.annotation.Nullable Boolean global) {
    this.global = global;
  }



  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SetOqlMacroRequest setOqlMacroRequest = (SetOqlMacroRequest) o;
    return Objects.equals(this.id, setOqlMacroRequest.id) &&
        Objects.equals(this.name, setOqlMacroRequest.name) &&
        Objects.equals(this.expansion, setOqlMacroRequest.expansion) &&
        Objects.equals(this.description, setOqlMacroRequest.description) &&
        Objects.equals(this.variables, setOqlMacroRequest.variables) &&
        Objects.equals(this.returns, setOqlMacroRequest.returns) &&
        Objects.equals(this.updateFrequency, setOqlMacroRequest.updateFrequency) &&
        Objects.equals(this.forgeEnabled, setOqlMacroRequest.forgeEnabled) &&
        Objects.equals(this.global, setOqlMacroRequest.global);
  }

  private static <T> boolean equalsNullable(JsonNullable<T> a, JsonNullable<T> b) {
    return a == b || (a != null && b != null && a.isPresent() && b.isPresent() && Objects.deepEquals(a.get(), b.get()));
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, name, expansion, description, variables, returns, updateFrequency, forgeEnabled, global);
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
    sb.append("class SetOqlMacroRequest {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    expansion: ").append(toIndentedString(expansion)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    variables: ").append(toIndentedString(variables)).append("\n");
    sb.append("    returns: ").append(toIndentedString(returns)).append("\n");
    sb.append("    updateFrequency: ").append(toIndentedString(updateFrequency)).append("\n");
    sb.append("    forgeEnabled: ").append(toIndentedString(forgeEnabled)).append("\n");
    sb.append("    global: ").append(toIndentedString(global)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("id", "name", "expansion", "description", "variables", "returns", "update_frequency", "forge_enabled", "global"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to SetOqlMacroRequest
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!SetOqlMacroRequest.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in SetOqlMacroRequest is not found in the empty JSON string", SetOqlMacroRequest.openapiRequiredFields.toString()));
        }
      }

      Set<Map.Entry<String, JsonElement>> entries = jsonElement.getAsJsonObject().entrySet();
      // check to see if the JSON string contains additional fields
      for (Map.Entry<String, JsonElement> entry : entries) {
        if (!SetOqlMacroRequest.openapiFields.contains(entry.getKey())) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The field `%s` in the JSON string is not defined in the `SetOqlMacroRequest` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("id") != null && !jsonObj.get("id").isJsonNull()) && !jsonObj.get("id").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `id` to be a primitive type in the JSON string but got `%s`", jsonObj.get("id").toString()));
      }
      if ((jsonObj.get("name") != null && !jsonObj.get("name").isJsonNull()) && !jsonObj.get("name").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `name` to be a primitive type in the JSON string but got `%s`", jsonObj.get("name").toString()));
      }
      if ((jsonObj.get("expansion") != null && !jsonObj.get("expansion").isJsonNull()) && !jsonObj.get("expansion").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `expansion` to be a primitive type in the JSON string but got `%s`", jsonObj.get("expansion").toString()));
      }
      if ((jsonObj.get("description") != null && !jsonObj.get("description").isJsonNull()) && !jsonObj.get("description").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `description` to be a primitive type in the JSON string but got `%s`", jsonObj.get("description").toString()));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!SetOqlMacroRequest.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'SetOqlMacroRequest' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<SetOqlMacroRequest> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(SetOqlMacroRequest.class));

       return (TypeAdapter<T>) new TypeAdapter<SetOqlMacroRequest>() {
           @Override
           public void write(JsonWriter out, SetOqlMacroRequest value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public SetOqlMacroRequest read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of SetOqlMacroRequest given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of SetOqlMacroRequest
   * @throws IOException if the JSON string is invalid with respect to SetOqlMacroRequest
   */
  public static SetOqlMacroRequest fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, SetOqlMacroRequest.class);
  }

  /**
   * Convert an instance of SetOqlMacroRequest to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

