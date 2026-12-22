

# DeviceTags

The tags one device is streaming, split into those no active metric maps and a count of those it does. 

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**device** | [**DeviceTagsDevice**](DeviceTagsDevice.md) |  |  |
|**factory** | [**Factory**](Factory.md) |  |  |
|**unmappedTags** | **List&lt;String&gt;** | Streaming tag names with no active metric mapped to them, sorted. |  [readonly] |
|**observedTagCount** | **Integer** | Number of tags in the device&#39;s message this hour. |  [readonly] |
|**mappedTagCount** | **Integer** | How many of the observed tags are mapped to a metric (&#x60;observed_tag_count&#x60; minus unmapped). |  [readonly] |
|**hasRecentMessage** | **Boolean** | False when the device sent no telemetry this hour, in which case the tag lists are empty because nothing was observed, not because everything is mapped.  |  [readonly] |



