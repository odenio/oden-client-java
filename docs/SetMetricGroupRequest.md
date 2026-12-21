

# SetMetricGroupRequest

A metric group to create (no `id`) or update (with `id`). 

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **UUID** | The group to update. Omit to create. |  [optional] |
|**name** | **String** | Display name. Required on create. |  [optional] |
|**description** | **String** |  |  [optional] |
|**unitKindOfQuantity** | [**UnitKindOfQuantityEnum**](#UnitKindOfQuantityEnum) | What the group measures. A metric can only be mapped into a group whose kind matches the kind of the metric&#39;s unit.  |  [optional] |



## Enum: UnitKindOfQuantityEnum

| Name | Value |
|---- | -----|
| KindOfQuantityMass | &quot;MASS&quot; |
| KindOfQuantityLength | &quot;LENGTH&quot; |
| KindOfQuantityTime | &quot;TIME&quot; |
| KindOfQuantityAmountOfSubstance | &quot;AMOUNT_OF_SUBSTANCE&quot; |
| KindOfQuantityElectricCurrent | &quot;ELECTRIC_CURRENT&quot; |
| KindOfQuantityTemperature | &quot;TEMPERATURE&quot; |
| KindOfQuantityLuminousIntensity | &quot;LUMINOUS_INTENSITY&quot; |
| KindOfQuantityVolume | &quot;VOLUME&quot; |
| KindOfQuantityArea | &quot;AREA&quot; |
| KindOfQuantityVelocity | &quot;VELOCITY&quot; |
| KindOfQuantityAcceleration | &quot;ACCELERATION&quot; |
| KindOfQuantityFrequency | &quot;FREQUENCY&quot; |
| KindOfQuantityPressure | &quot;PRESSURE&quot; |
| KindOfQuantityMaxDensity | &quot;MAX_DENSITY&quot; |
| KindOfQuantityAreaMassDensity | &quot;AREA_MASS_DENSITY&quot; |
| KindOfQuantityLinearMassDensity | &quot;LINEAR_MASS_DENSITY&quot; |
| KindOfQuantityBinary | &quot;BINARY&quot; |
| KindOfQuantityCount | &quot;COUNT&quot; |
| KindOfQuantityRatio | &quot;RATIO&quot; |
| KindOfQuantityForce | &quot;FORCE&quot; |
| KindOfQuantityMassFlowRate | &quot;MASS_FLOW_RATE&quot; |
| KindOfQuantityVolumeFlowRate | &quot;VOLUME_FLOW_RATE&quot; |
| KindOfQuantityVoltage | &quot;VOLTAGE&quot; |
| KindOfQuantityPower | &quot;POWER&quot; |
| KindOfQuantityEnergy | &quot;ENERGY&quot; |
| KindOfQuantityPlaneAngle | &quot;PLANE_ANGLE&quot; |
| KindOfQuantitySolidAngle | &quot;SOLID_ANGLE&quot; |



