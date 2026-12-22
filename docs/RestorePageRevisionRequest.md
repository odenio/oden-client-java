

# RestorePageRevisionRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **UUID** |  |  |
|**revision** | **Long** | The revision whose content to restore. |  |
|**asDraft** | **Boolean** | Save the restored content as an unpublished draft. |  [optional] |
|**expectedRevision** | **Long** | Refuse the write with 409 unless the page&#39;s latest revision is this number. |  [optional] |



