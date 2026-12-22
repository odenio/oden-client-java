

# PageComponent

One node of a page's component tree.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **UUID** |  |  |
|**parentId** | **UUID** | The parent component; null for a root. |  [optional] |
|**type** | **String** | Component type, e.g. &#x60;grid&#x60;, &#x60;gridTile&#x60;, &#x60;value&#x60;, &#x60;lineChart&#x60;, &#x60;bar&#x60;, &#x60;sidebar&#x60;, &#x60;alarms&#x60;, &#x60;text&#x60;, &#x60;collection&#x60;, &#x60;button&#x60;. |  |
|**parameters** | **Object** | The component&#39;s settings (a JSON object). Datasets are bound with &#x60;dataset.datasetId&#x60; (an OQL macro id). |  [optional] |



