

# ProcessAIConfig

One revision of a line's Process AI config.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**frontendConfigId** | **UUID** | Id of the stored config. Absent for a legacy config that has not been saved in the stage-based format yet. |  [optional] [readonly] |
|**line** | [**Line**](Line.md) |  |  [optional] |
|**revision** | **Long** | Revision number, starting at 0. Pass it to &#x60;set_process_ai_config&#x60; for optimistic concurrency. |  [optional] [readonly] |
|**validFrom** | **OffsetDateTime** | When this revision became active. |  [optional] [readonly] |
|**validTo** | **OffsetDateTime** | When this revision was superseded. Absent for the current revision. |  [optional] [readonly] |
|**updatedByUserId** | **UUID** | Id of the user who saved this revision. |  [optional] [readonly] |
|**updatedByUsername** | **String** | Username of the user who saved this revision. |  [optional] [readonly] |
|**config** | **Map&lt;String, Object&gt;** | The full Process AI configuration document. |  [optional] |



