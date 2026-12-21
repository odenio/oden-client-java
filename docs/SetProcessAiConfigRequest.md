

# SetProcessAiConfigRequest

The full Process AI config to save for a line.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**line** | [**Line**](Line.md) |  |  |
|**config** | **Map&lt;String, Object&gt;** | The full Process AI configuration document. Replaces the current config. |  |
|**revision** | **Long** | The revision you read. When set, the save fails with 409 if the line&#39;s current revision is different. Omit when the line has no config yet.  |  [optional] |



