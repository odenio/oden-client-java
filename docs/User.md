

# User

A user of an organization.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **UUID** |  |  |
|**username** | **String** |  |  |
|**type** | **UserType** |  |  |
|**orgAdmin** | **Boolean** | Whether the user is an organization admin. |  |
|**teams** | [**List&lt;UserTeam&gt;**](UserTeam.md) | The teams the user is in. Not returned when creating a user. |  [optional] |
|**factory** | [**Factory**](Factory.md) |  |  [optional] |



