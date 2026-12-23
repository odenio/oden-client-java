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


package oden.api;

import oden.ApiException;
import oden.model.CreateFactoryUserRequest;
import oden.model.CreateUserRequest;
import oden.model.DeleteUser200Response;
import oden.model.GenericError;
import oden.model.SearchLines400Response;
import oden.model.SearchLines500Response;
import oden.model.SearchUnmappedTagsRequestDevicesInner;
import oden.model.SearchUsersRequest;
import oden.model.UpdateFactoryUserRequest;
import oden.model.UpdateUserRequest;
import oden.model.User;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * API tests for UsersApi
 */
@Disabled
public class UsersApiTest {

    private final UsersApi api = new UsersApi();

    /**
     * Create an operator or monitor login for a factory
     *
     * Creates an operator or monitor user: a login shared by a factory&#39;s shop floor screens rather than one person&#39;s account. You choose the password; no email is sent, and the password is never returned.  &#x60;username&#x60; must have the form of an email address. &#x60;factory&#x60; is a factory of your organization, by &#x60;id&#x60; or &#x60;name&#x60;. A username already used in that factory is a 400.  After a 500, check &#x60;search_users&#x60; before trying again: the user can exist without a working login, in which case delete it and create it again.  Requires an organization admin token. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void createFactoryUserTest() throws ApiException {
        CreateFactoryUserRequest createFactoryUserRequest = null;
        User response = api.createFactoryUser(createFactoryUserRequest);
        // TODO: test validations
    }

    /**
     * Create a user and email them an invite
     *
     * Creates a user in your organization who signs in to Oden with their own email address, and emails them an invite to activate their account. No email is sent when their email domain signs in through your organization&#39;s SSO.  &#x60;username&#x60; must be an email address, and one already in use is a 409. Set &#x60;org_admin&#x60; to make the user an organization admin, who can manage users and change configuration for the whole organization. It defaults to false.  Creating a user who was deleted earlier restores them with their previous id and teams. Their organization admin status is set by this request.  For a shared operator or monitor login, use &#x60;create_factory_user&#x60;.  Requires an organization admin token. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void createUserTest() throws ApiException {
        CreateUserRequest createUserRequest = null;
        User response = api.createUser(createUserRequest);
        // TODO: test validations
    }

    /**
     * Delete a user
     *
     * Deletes the user with &#x60;id&#x60;, of any type, and their login, so they can no longer sign in. The login of a user who signs in through SSO belongs to your identity provider and is not deleted, but it no longer gives access to Oden.  A 503 means the delete did not finish; send the same request again. You cannot delete your own user (403).  Requires an organization admin token. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void deleteUserTest() throws ApiException {
        SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner = null;
        DeleteUser200Response response = api.deleteUser(searchUnmappedTagsRequestDevicesInner);
        // TODO: test validations
    }

    /**
     * Email a user a new invite
     *
     * Sends a new invite to a user who has not activated their account yet, for example because the first invite expired.  A user who has already activated is a 409, and should reset their password instead. A user with no login is also a 409, and must be deleted and created again. SSO, operator and monitor users have no invite (400).  Requires an organization admin token. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void resendUserInviteTest() throws ApiException {
        SearchUnmappedTagsRequestDevicesInner searchUnmappedTagsRequestDevicesInner = null;
        DeleteUser200Response response = api.resendUserInvite(searchUnmappedTagsRequestDevicesInner);
        // TODO: test validations
    }

    /**
     * Search the users of your organization
     *
     * Returns your organization&#39;s active users, ordered by username, with their type, organization admin status and teams. With no filters it returns every user.  User types are &#x60;default&#x60; (a person who signs in to Oden), and &#x60;operator&#x60; and &#x60;monitor&#x60; (a login shared by a factory&#39;s shop floor screens).  &#x60;username&#x60; matches the whole username, ignoring case. An unknown &#x60;id&#x60; is a 404; any other search with no match returns an empty list. The factory of an operator or monitor user is not returned.  Requires an organization admin token. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void searchUsersTest() throws ApiException {
        SearchUsersRequest searchUsersRequest = null;
        List<User> response = api.searchUsers(searchUsersRequest);
        // TODO: test validations
    }

    /**
     * Change the username, password or factory of an operator or monitor login
     *
     * Updates the operator or monitor user with &#x60;id&#x60;. Fields you omit keep their current value, and at least one is required. Changing the password affects every screen that uses this login. The password is never returned.  &#x60;factory&#x60; is a factory of the user&#39;s organization, by &#x60;id&#x60; or &#x60;name&#x60;.  Requires an organization admin token. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void updateFactoryUserTest() throws ApiException {
        UpdateFactoryUserRequest updateFactoryUserRequest = null;
        User response = api.updateFactoryUser(updateFactoryUserRequest);
        // TODO: test validations
    }

    /**
     * Grant or remove a user&#39;s organization admin status
     *
     * Sets whether the user with &#x60;id&#x60; is an organization admin. Organization admins can manage users and change configuration for the whole organization. Only &#x60;default&#x60; users can be admins.  You cannot remove your own admin status (403).  Requires an organization admin token. 
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void updateUserTest() throws ApiException {
        UpdateUserRequest updateUserRequest = null;
        User response = api.updateUser(updateUserRequest);
        // TODO: test validations
    }

}
