

# OQLMacroRevision

One historical revision of an OQL macro, as listed by `search_oql_macro_revisions`.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **UUID** |  |  [optional] |
|**revision** | **Long** |  |  [optional] |
|**name** | **String** |  |  [optional] |
|**expansion** | **String** |  |  [optional] |
|**description** | **String** |  |  [optional] |
|**variables** | **Object** |  |  [optional] |
|**returns** | **Object** |  |  [optional] |
|**updateFrequency** | **Object** |  |  [optional] |
|**global** | **Boolean** |  |  [optional] |
|**forgeEnabled** | **Boolean** |  |  [optional] |
|**validFrom** | **OffsetDateTime** | When this revision took effect. |  [optional] |
|**validTo** | **OffsetDateTime** | When this revision was superseded or the macro deleted; absent on the current revision. |  [optional] |
|**deleted** | **Boolean** | True on the revision that records the macro&#39;s deletion. |  [optional] |
|**updatedBy** | **String** | Username of whoever wrote this revision, when known. |  [optional] |



