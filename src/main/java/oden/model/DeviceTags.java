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
import oden.model.DeviceTagsDevice;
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
 * The tags one device is streaming, split into those no active metric maps and a count of those it does. 
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2026-12-23T18:18:19.304523155Z[Etc/UTC]", comments = "Generator version: 7.23.0")
public class DeviceTags {
  public static final String SERIALIZED_NAME_DEVICE = "device";
  @SerializedName(SERIALIZED_NAME_DEVICE)
  @javax.annotation.Nonnull
  private DeviceTagsDevice device;

  public static final String SERIALIZED_NAME_FACTORY = "factory";
  @SerializedName(SERIALIZED_NAME_FACTORY)
  @javax.annotation.Nonnull
  private Factory factory;

  public static final String SERIALIZED_NAME_UNMAPPED_TAGS = "unmapped_tags";
  @SerializedName(SERIALIZED_NAME_UNMAPPED_TAGS)
  @javax.annotation.Nonnull
  private List<String> unmappedTags = new ArrayList<>();

  public static final String SERIALIZED_NAME_OBSERVED_TAG_COUNT = "observed_tag_count";
  @SerializedName(SERIALIZED_NAME_OBSERVED_TAG_COUNT)
  @javax.annotation.Nonnull
  private Integer observedTagCount;

  public static final String SERIALIZED_NAME_MAPPED_TAG_COUNT = "mapped_tag_count";
  @SerializedName(SERIALIZED_NAME_MAPPED_TAG_COUNT)
  @javax.annotation.Nonnull
  private Integer mappedTagCount;

  public static final String SERIALIZED_NAME_HAS_RECENT_MESSAGE = "has_recent_message";
  @SerializedName(SERIALIZED_NAME_HAS_RECENT_MESSAGE)
  @javax.annotation.Nonnull
  private Boolean hasRecentMessage;

  public DeviceTags() {
  }

  public DeviceTags(
     List<String> unmappedTags, 
     Integer observedTagCount, 
     Integer mappedTagCount, 
     Boolean hasRecentMessage
  ) {
    this();
    this.unmappedTags = unmappedTags;
    this.observedTagCount = observedTagCount;
    this.mappedTagCount = mappedTagCount;
    this.hasRecentMessage = hasRecentMessage;
  }

  public DeviceTags device(@javax.annotation.Nonnull DeviceTagsDevice device) {
    this.device = device;
    return this;
  }

  /**
   * Get device
   * @return device
   */
  @javax.annotation.Nonnull
  public DeviceTagsDevice getDevice() {
    return device;
  }

  public void setDevice(@javax.annotation.Nonnull DeviceTagsDevice device) {
    this.device = device;
  }


  public DeviceTags factory(@javax.annotation.Nonnull Factory factory) {
    this.factory = factory;
    return this;
  }

  /**
   * Get factory
   * @return factory
   */
  @javax.annotation.Nonnull
  public Factory getFactory() {
    return factory;
  }

  public void setFactory(@javax.annotation.Nonnull Factory factory) {
    this.factory = factory;
  }


  /**
   * Streaming tag names with no active metric mapped to them, sorted.
   * @return unmappedTags
   */
  @javax.annotation.Nonnull
  public List<String> getUnmappedTags() {
    return unmappedTags;
  }



  /**
   * Number of tags in the device&#39;s message this hour.
   * @return observedTagCount
   */
  @javax.annotation.Nonnull
  public Integer getObservedTagCount() {
    return observedTagCount;
  }



  /**
   * How many of the observed tags are mapped to a metric (&#x60;observed_tag_count&#x60; minus unmapped).
   * @return mappedTagCount
   */
  @javax.annotation.Nonnull
  public Integer getMappedTagCount() {
    return mappedTagCount;
  }



  /**
   * False when the device sent no telemetry this hour, in which case the tag lists are empty because nothing was observed, not because everything is mapped. 
   * @return hasRecentMessage
   */
  @javax.annotation.Nonnull
  public Boolean getHasRecentMessage() {
    return hasRecentMessage;
  }




  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    DeviceTags deviceTags = (DeviceTags) o;
    return Objects.equals(this.device, deviceTags.device) &&
        Objects.equals(this.factory, deviceTags.factory) &&
        Objects.equals(this.unmappedTags, deviceTags.unmappedTags) &&
        Objects.equals(this.observedTagCount, deviceTags.observedTagCount) &&
        Objects.equals(this.mappedTagCount, deviceTags.mappedTagCount) &&
        Objects.equals(this.hasRecentMessage, deviceTags.hasRecentMessage);
  }

  @Override
  public int hashCode() {
    return Objects.hash(device, factory, unmappedTags, observedTagCount, mappedTagCount, hasRecentMessage);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DeviceTags {\n");
    sb.append("    device: ").append(toIndentedString(device)).append("\n");
    sb.append("    factory: ").append(toIndentedString(factory)).append("\n");
    sb.append("    unmappedTags: ").append(toIndentedString(unmappedTags)).append("\n");
    sb.append("    observedTagCount: ").append(toIndentedString(observedTagCount)).append("\n");
    sb.append("    mappedTagCount: ").append(toIndentedString(mappedTagCount)).append("\n");
    sb.append("    hasRecentMessage: ").append(toIndentedString(hasRecentMessage)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("device", "factory", "unmapped_tags", "observed_tag_count", "mapped_tag_count", "has_recent_message"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("device", "factory", "unmapped_tags", "observed_tag_count", "mapped_tag_count", "has_recent_message"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to DeviceTags
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!DeviceTags.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in DeviceTags is not found in the empty JSON string", DeviceTags.openapiRequiredFields.toString()));
        }
      }

      Set<Map.Entry<String, JsonElement>> entries = jsonElement.getAsJsonObject().entrySet();
      // check to see if the JSON string contains additional fields
      for (Map.Entry<String, JsonElement> entry : entries) {
        if (!DeviceTags.openapiFields.contains(entry.getKey())) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The field `%s` in the JSON string is not defined in the `DeviceTags` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : DeviceTags.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      // validate the required field `device`
      DeviceTagsDevice.validateJsonElement(jsonObj.get("device"));
      // validate the required field `factory`
      Factory.validateJsonElement(jsonObj.get("factory"));
      // ensure the required json array is present
      if (jsonObj.get("unmapped_tags") == null) {
        throw new IllegalArgumentException("Expected the field `linkedContent` to be an array in the JSON string but got `null`");
      } else if (!jsonObj.get("unmapped_tags").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `unmapped_tags` to be an array in the JSON string but got `%s`", jsonObj.get("unmapped_tags").toString()));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!DeviceTags.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'DeviceTags' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<DeviceTags> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(DeviceTags.class));

       return (TypeAdapter<T>) new TypeAdapter<DeviceTags>() {
           @Override
           public void write(JsonWriter out, DeviceTags value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public DeviceTags read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of DeviceTags given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of DeviceTags
   * @throws IOException if the JSON string is invalid with respect to DeviceTags
   */
  public static DeviceTags fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, DeviceTags.class);
  }

  /**
   * Convert an instance of DeviceTags to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

