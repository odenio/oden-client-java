

# SetLineAttributesRequest

Attribute values to set on one line.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**line** | [**Line**](Line.md) |  |  |
|**attributes** | [**List&lt;LineAttribute&gt;**](LineAttribute.md) |  |  |
|**mode** | [**ModeEnum**](#ModeEnum) | How values already on the line are treated: - &#x60;replace_types&#x60;: replace the line&#39;s values of each mentioned type; keep other types - &#x60;replace_all&#x60;: the sent list becomes the line&#39;s complete set - &#x60;add&#x60;: add the values; remove nothing  |  [optional] |



## Enum: ModeEnum

| Name | Value |
|---- | -----|
| LineAttributesSetModeReplaceTypes | &quot;replace_types&quot; |
| LineAttributesSetModeReplaceAll | &quot;replace_all&quot; |
| LineAttributesSetModeAdd | &quot;add&quot; |



