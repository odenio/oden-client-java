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
 * Create (omit &#x60;id&#x60;; &#x60;factory&#x60; and &#x60;display_name&#x60; required) or update (with &#x60;id&#x60;; omitted, empty or zero fields are preserved) a device. 
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2026-12-23T19:07:32.365219871Z[Etc/UTC]", comments = "Generator version: 7.23.0")
public class SetDeviceRequest {
  public static final String SERIALIZED_NAME_ID = "id";
  @SerializedName(SERIALIZED_NAME_ID)
  @javax.annotation.Nullable
  private UUID id;

  public static final String SERIALIZED_NAME_FACTORY = "factory";
  @SerializedName(SERIALIZED_NAME_FACTORY)
  @javax.annotation.Nullable
  private Factory factory;

  public static final String SERIALIZED_NAME_DISPLAY_NAME = "display_name";
  @SerializedName(SERIALIZED_NAME_DISPLAY_NAME)
  @javax.annotation.Nullable
  private String displayName;

  public static final String SERIALIZED_NAME_EDGE_ADDRESS = "edge_address";
  @SerializedName(SERIALIZED_NAME_EDGE_ADDRESS)
  @javax.annotation.Nullable
  private String edgeAddress;

  public static final String SERIALIZED_NAME_PORT = "port";
  @SerializedName(SERIALIZED_NAME_PORT)
  @javax.annotation.Nullable
  private Long port;

  public static final String SERIALIZED_NAME_BATCH_SIZE = "batch_size";
  @SerializedName(SERIALIZED_NAME_BATCH_SIZE)
  @javax.annotation.Nullable
  private Long batchSize;

  public static final String SERIALIZED_NAME_CUSTOMER_SLUG = "customer_slug";
  @SerializedName(SERIALIZED_NAME_CUSTOMER_SLUG)
  @javax.annotation.Nullable
  private String customerSlug;

  public static final String SERIALIZED_NAME_SITE_SLUG = "site_slug";
  @SerializedName(SERIALIZED_NAME_SITE_SLUG)
  @javax.annotation.Nullable
  private String siteSlug;

  public SetDeviceRequest() {
  }

  public SetDeviceRequest id(@javax.annotation.Nullable UUID id) {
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


  public SetDeviceRequest factory(@javax.annotation.Nullable Factory factory) {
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


  public SetDeviceRequest displayName(@javax.annotation.Nullable String displayName) {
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


  public SetDeviceRequest edgeAddress(@javax.annotation.Nullable String edgeAddress) {
    this.edgeAddress = edgeAddress;
    return this;
  }

  /**
   * Get edgeAddress
   * @return edgeAddress
   */
  @javax.annotation.Nullable
  public String getEdgeAddress() {
    return edgeAddress;
  }

  public void setEdgeAddress(@javax.annotation.Nullable String edgeAddress) {
    this.edgeAddress = edgeAddress;
  }


  public SetDeviceRequest port(@javax.annotation.Nullable Long port) {
    this.port = port;
    return this;
  }

  /**
   * Get port
   * minimum: 0
   * maximum: 65535
   * @return port
   */
  @javax.annotation.Nullable
  public Long getPort() {
    return port;
  }

  public void setPort(@javax.annotation.Nullable Long port) {
    this.port = port;
  }


  public SetDeviceRequest batchSize(@javax.annotation.Nullable Long batchSize) {
    this.batchSize = batchSize;
    return this;
  }

  /**
   * Get batchSize
   * minimum: 0
   * maximum: 2147483647
   * @return batchSize
   */
  @javax.annotation.Nullable
  public Long getBatchSize() {
    return batchSize;
  }

  public void setBatchSize(@javax.annotation.Nullable Long batchSize) {
    this.batchSize = batchSize;
  }


  public SetDeviceRequest customerSlug(@javax.annotation.Nullable String customerSlug) {
    this.customerSlug = customerSlug;
    return this;
  }

  /**
   * Create only. Defaults to the organization name.
   * @return customerSlug
   */
  @javax.annotation.Nullable
  public String getCustomerSlug() {
    return customerSlug;
  }

  public void setCustomerSlug(@javax.annotation.Nullable String customerSlug) {
    this.customerSlug = customerSlug;
  }


  public SetDeviceRequest siteSlug(@javax.annotation.Nullable String siteSlug) {
    this.siteSlug = siteSlug;
    return this;
  }

  /**
   * Create only. Defaults to the factory name.
   * @return siteSlug
   */
  @javax.annotation.Nullable
  public String getSiteSlug() {
    return siteSlug;
  }

  public void setSiteSlug(@javax.annotation.Nullable String siteSlug) {
    this.siteSlug = siteSlug;
  }



  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SetDeviceRequest setDeviceRequest = (SetDeviceRequest) o;
    return Objects.equals(this.id, setDeviceRequest.id) &&
        Objects.equals(this.factory, setDeviceRequest.factory) &&
        Objects.equals(this.displayName, setDeviceRequest.displayName) &&
        Objects.equals(this.edgeAddress, setDeviceRequest.edgeAddress) &&
        Objects.equals(this.port, setDeviceRequest.port) &&
        Objects.equals(this.batchSize, setDeviceRequest.batchSize) &&
        Objects.equals(this.customerSlug, setDeviceRequest.customerSlug) &&
        Objects.equals(this.siteSlug, setDeviceRequest.siteSlug);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, factory, displayName, edgeAddress, port, batchSize, customerSlug, siteSlug);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SetDeviceRequest {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    factory: ").append(toIndentedString(factory)).append("\n");
    sb.append("    displayName: ").append(toIndentedString(displayName)).append("\n");
    sb.append("    edgeAddress: ").append(toIndentedString(edgeAddress)).append("\n");
    sb.append("    port: ").append(toIndentedString(port)).append("\n");
    sb.append("    batchSize: ").append(toIndentedString(batchSize)).append("\n");
    sb.append("    customerSlug: ").append(toIndentedString(customerSlug)).append("\n");
    sb.append("    siteSlug: ").append(toIndentedString(siteSlug)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("id", "factory", "display_name", "edge_address", "port", "batch_size", "customer_slug", "site_slug"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to SetDeviceRequest
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!SetDeviceRequest.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in SetDeviceRequest is not found in the empty JSON string", SetDeviceRequest.openapiRequiredFields.toString()));
        }
      }

      Set<Map.Entry<String, JsonElement>> entries = jsonElement.getAsJsonObject().entrySet();
      // check to see if the JSON string contains additional fields
      for (Map.Entry<String, JsonElement> entry : entries) {
        if (!SetDeviceRequest.openapiFields.contains(entry.getKey())) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The field `%s` in the JSON string is not defined in the `SetDeviceRequest` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("id") != null && !jsonObj.get("id").isJsonNull()) && !jsonObj.get("id").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `id` to be a primitive type in the JSON string but got `%s`", jsonObj.get("id").toString()));
      }
      // validate the optional field `factory`
      if (jsonObj.get("factory") != null && !jsonObj.get("factory").isJsonNull()) {
        Factory.validateJsonElement(jsonObj.get("factory"));
      }
      if ((jsonObj.get("display_name") != null && !jsonObj.get("display_name").isJsonNull()) && !jsonObj.get("display_name").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `display_name` to be a primitive type in the JSON string but got `%s`", jsonObj.get("display_name").toString()));
      }
      if ((jsonObj.get("edge_address") != null && !jsonObj.get("edge_address").isJsonNull()) && !jsonObj.get("edge_address").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `edge_address` to be a primitive type in the JSON string but got `%s`", jsonObj.get("edge_address").toString()));
      }
      if ((jsonObj.get("customer_slug") != null && !jsonObj.get("customer_slug").isJsonNull()) && !jsonObj.get("customer_slug").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `customer_slug` to be a primitive type in the JSON string but got `%s`", jsonObj.get("customer_slug").toString()));
      }
      if ((jsonObj.get("site_slug") != null && !jsonObj.get("site_slug").isJsonNull()) && !jsonObj.get("site_slug").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `site_slug` to be a primitive type in the JSON string but got `%s`", jsonObj.get("site_slug").toString()));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!SetDeviceRequest.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'SetDeviceRequest' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<SetDeviceRequest> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(SetDeviceRequest.class));

       return (TypeAdapter<T>) new TypeAdapter<SetDeviceRequest>() {
           @Override
           public void write(JsonWriter out, SetDeviceRequest value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public SetDeviceRequest read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of SetDeviceRequest given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of SetDeviceRequest
   * @throws IOException if the JSON string is invalid with respect to SetDeviceRequest
   */
  public static SetDeviceRequest fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, SetDeviceRequest.class);
  }

  /**
   * Convert an instance of SetDeviceRequest to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

