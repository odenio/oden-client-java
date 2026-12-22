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
 * A metric group to create (no &#x60;id&#x60;) or update (with &#x60;id&#x60;). 
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2026-12-22T14:22:26.147994472Z[Etc/UTC]", comments = "Generator version: 7.23.0")
public class SetMetricGroupRequest {
  public static final String SERIALIZED_NAME_ID = "id";
  @SerializedName(SERIALIZED_NAME_ID)
  @javax.annotation.Nullable
  private UUID id;

  public static final String SERIALIZED_NAME_NAME = "name";
  @SerializedName(SERIALIZED_NAME_NAME)
  @javax.annotation.Nullable
  private String name;

  public static final String SERIALIZED_NAME_DESCRIPTION = "description";
  @SerializedName(SERIALIZED_NAME_DESCRIPTION)
  @javax.annotation.Nullable
  private String description;

  /**
   * What the group measures. A metric can only be mapped into a group whose kind matches the kind of the metric&#39;s unit. 
   */
  @JsonAdapter(UnitKindOfQuantityEnum.Adapter.class)
  public enum UnitKindOfQuantityEnum {
    KindOfQuantityMass("MASS"),
    
    KindOfQuantityLength("LENGTH"),
    
    KindOfQuantityTime("TIME"),
    
    KindOfQuantityAmountOfSubstance("AMOUNT_OF_SUBSTANCE"),
    
    KindOfQuantityElectricCurrent("ELECTRIC_CURRENT"),
    
    KindOfQuantityTemperature("TEMPERATURE"),
    
    KindOfQuantityLuminousIntensity("LUMINOUS_INTENSITY"),
    
    KindOfQuantityVolume("VOLUME"),
    
    KindOfQuantityArea("AREA"),
    
    KindOfQuantityVelocity("VELOCITY"),
    
    KindOfQuantityAcceleration("ACCELERATION"),
    
    KindOfQuantityFrequency("FREQUENCY"),
    
    KindOfQuantityPressure("PRESSURE"),
    
    KindOfQuantityMaxDensity("MAX_DENSITY"),
    
    KindOfQuantityAreaMassDensity("AREA_MASS_DENSITY"),
    
    KindOfQuantityLinearMassDensity("LINEAR_MASS_DENSITY"),
    
    KindOfQuantityBinary("BINARY"),
    
    KindOfQuantityCount("COUNT"),
    
    KindOfQuantityRatio("RATIO"),
    
    KindOfQuantityForce("FORCE"),
    
    KindOfQuantityMassFlowRate("MASS_FLOW_RATE"),
    
    KindOfQuantityVolumeFlowRate("VOLUME_FLOW_RATE"),
    
    KindOfQuantityVoltage("VOLTAGE"),
    
    KindOfQuantityPower("POWER"),
    
    KindOfQuantityEnergy("ENERGY"),
    
    KindOfQuantityPlaneAngle("PLANE_ANGLE"),
    
    KindOfQuantitySolidAngle("SOLID_ANGLE");

    private String value;

    UnitKindOfQuantityEnum(String value) {
      this.value = value;
    }

    public String getValue() {
      return value;
    }

    @Override
    public String toString() {
      return String.valueOf(value);
    }

    public static UnitKindOfQuantityEnum fromValue(String value) {
      for (UnitKindOfQuantityEnum b : UnitKindOfQuantityEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }

    public static class Adapter extends TypeAdapter<UnitKindOfQuantityEnum> {
      @Override
      public void write(final JsonWriter jsonWriter, final UnitKindOfQuantityEnum enumeration) throws IOException {
        jsonWriter.value(enumeration.getValue());
      }

      @Override
      public UnitKindOfQuantityEnum read(final JsonReader jsonReader) throws IOException {
        String value =  jsonReader.nextString();
        return UnitKindOfQuantityEnum.fromValue(value);
      }
    }

    public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      String value = jsonElement.getAsString();
      UnitKindOfQuantityEnum.fromValue(value);
    }
  }

  public static final String SERIALIZED_NAME_UNIT_KIND_OF_QUANTITY = "unit_kind_of_quantity";
  @SerializedName(SERIALIZED_NAME_UNIT_KIND_OF_QUANTITY)
  @javax.annotation.Nullable
  private UnitKindOfQuantityEnum unitKindOfQuantity;

  public SetMetricGroupRequest() {
  }

  public SetMetricGroupRequest id(@javax.annotation.Nullable UUID id) {
    this.id = id;
    return this;
  }

  /**
   * The group to update. Omit to create.
   * @return id
   */
  @javax.annotation.Nullable
  public UUID getId() {
    return id;
  }

  public void setId(@javax.annotation.Nullable UUID id) {
    this.id = id;
  }


  public SetMetricGroupRequest name(@javax.annotation.Nullable String name) {
    this.name = name;
    return this;
  }

  /**
   * Display name. Required on create.
   * @return name
   */
  @javax.annotation.Nullable
  public String getName() {
    return name;
  }

  public void setName(@javax.annotation.Nullable String name) {
    this.name = name;
  }


  public SetMetricGroupRequest description(@javax.annotation.Nullable String description) {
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


  public SetMetricGroupRequest unitKindOfQuantity(@javax.annotation.Nullable UnitKindOfQuantityEnum unitKindOfQuantity) {
    this.unitKindOfQuantity = unitKindOfQuantity;
    return this;
  }

  /**
   * What the group measures. A metric can only be mapped into a group whose kind matches the kind of the metric&#39;s unit. 
   * @return unitKindOfQuantity
   */
  @javax.annotation.Nullable
  public UnitKindOfQuantityEnum getUnitKindOfQuantity() {
    return unitKindOfQuantity;
  }

  public void setUnitKindOfQuantity(@javax.annotation.Nullable UnitKindOfQuantityEnum unitKindOfQuantity) {
    this.unitKindOfQuantity = unitKindOfQuantity;
  }



  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SetMetricGroupRequest setMetricGroupRequest = (SetMetricGroupRequest) o;
    return Objects.equals(this.id, setMetricGroupRequest.id) &&
        Objects.equals(this.name, setMetricGroupRequest.name) &&
        Objects.equals(this.description, setMetricGroupRequest.description) &&
        Objects.equals(this.unitKindOfQuantity, setMetricGroupRequest.unitKindOfQuantity);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, name, description, unitKindOfQuantity);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SetMetricGroupRequest {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    unitKindOfQuantity: ").append(toIndentedString(unitKindOfQuantity)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("id", "name", "description", "unit_kind_of_quantity"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to SetMetricGroupRequest
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!SetMetricGroupRequest.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in SetMetricGroupRequest is not found in the empty JSON string", SetMetricGroupRequest.openapiRequiredFields.toString()));
        }
      }

      Set<Map.Entry<String, JsonElement>> entries = jsonElement.getAsJsonObject().entrySet();
      // check to see if the JSON string contains additional fields
      for (Map.Entry<String, JsonElement> entry : entries) {
        if (!SetMetricGroupRequest.openapiFields.contains(entry.getKey())) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The field `%s` in the JSON string is not defined in the `SetMetricGroupRequest` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("id") != null && !jsonObj.get("id").isJsonNull()) && !jsonObj.get("id").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `id` to be a primitive type in the JSON string but got `%s`", jsonObj.get("id").toString()));
      }
      if ((jsonObj.get("name") != null && !jsonObj.get("name").isJsonNull()) && !jsonObj.get("name").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `name` to be a primitive type in the JSON string but got `%s`", jsonObj.get("name").toString()));
      }
      if ((jsonObj.get("description") != null && !jsonObj.get("description").isJsonNull()) && !jsonObj.get("description").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `description` to be a primitive type in the JSON string but got `%s`", jsonObj.get("description").toString()));
      }
      if ((jsonObj.get("unit_kind_of_quantity") != null && !jsonObj.get("unit_kind_of_quantity").isJsonNull()) && !jsonObj.get("unit_kind_of_quantity").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `unit_kind_of_quantity` to be a primitive type in the JSON string but got `%s`", jsonObj.get("unit_kind_of_quantity").toString()));
      }
      // validate the optional field `unit_kind_of_quantity`
      if (jsonObj.get("unit_kind_of_quantity") != null && !jsonObj.get("unit_kind_of_quantity").isJsonNull()) {
        UnitKindOfQuantityEnum.validateJsonElement(jsonObj.get("unit_kind_of_quantity"));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!SetMetricGroupRequest.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'SetMetricGroupRequest' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<SetMetricGroupRequest> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(SetMetricGroupRequest.class));

       return (TypeAdapter<T>) new TypeAdapter<SetMetricGroupRequest>() {
           @Override
           public void write(JsonWriter out, SetMetricGroupRequest value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public SetMetricGroupRequest read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of SetMetricGroupRequest given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of SetMetricGroupRequest
   * @throws IOException if the JSON string is invalid with respect to SetMetricGroupRequest
   */
  public static SetMetricGroupRequest fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, SetMetricGroupRequest.class);
  }

  /**
   * Convert an instance of SetMetricGroupRequest to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

