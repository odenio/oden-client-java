

# SetPageRequestComponentsInner

A component to write. `id` is the existing component's id, or any unique string for a new component (replaced by a new UUID). 

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** |  |  [optional] |
|**parentId** | **String** | The &#x60;id&#x60; of another component in the same request; null or omitted for a root. |  [optional] |
|**type** | **String** |  |  |
|**parameters** | **Object** | The component&#39;s settings (a JSON object). Defaults to &#x60;{}&#x60;. |  [optional] |



