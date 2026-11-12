# @general-galactic/capacitor-esp-idf-provisioning

A capacitor plugin that wraps the Espressif IDF Provisioning libraries for iOS and Android.

- [IDF Provisioning Overview](https://docs.espressif.com/projects/esp-idf/en/latest/esp32/api-reference/provisioning/provisioning.html)
- [IDF Provisioning Library for iOS](https://github.com/espressif/esp-idf-provisioning-ios)
- [IDF Provisioning Library for Android](https://github.com/espressif/esp-idf-provisioning-android)


Using this library will allow you to use an Ionic app to provision Espressif devices running the WiFi provisioning stack.

## NOTE:

I've regained access to our npm organization so this package is now published on npm instead of github packages. To consume future versions you should remove the github packages config for this repo.

## Android Support

This project will only work in Android apps using SDK Level 25 or higher. [Android SDK Distribution Stats](https://apilevels.com)

## Install

```bash
npm install @general-galactic/capacitor-esp-idf-provisioning
npx cap sync
```

## Initial Integration into an Android App

Apps will need to add the maven repo to their `build.gradle` file so that the ESPProvision library from Espressif can be included:
```
allprojects {
    repositories {
        google()
        jcenter()
        maven { url 'https://jitpack.io' } // <-- Add This line
    }
}
```

## Troubleshooting

**`Android build won't run after adding the npm dependency`**
You need to add the `https://jitpack.io` repository to your `build.gradle`. See 'Initial Integration into an Android App' above.

**`ESPProvisioning is not implemented on [iOS|Android]`**
You need to run `npx cap sync`

## API

<docgen-index>

* [`checkPermissions()`](#checkpermissions)
* [`requestPermissions()`](#requestpermissions)
* [`checkStatus()`](#checkstatus)
* [`searchESPDevices(...)`](#searchespdevices)
* [`connect(...)`](#connect)
* [`scanWifiList(...)`](#scanwifilist)
* [`provision(...)`](#provision)
* [`sendCustomDataString(...)`](#sendcustomdatastring)
* [`disconnect(...)`](#disconnect)
* [`openLocationSettings()`](#openlocationsettings)
* [`openBluetoothSettings()`](#openbluetoothsettings)
* [`openAppSettings()`](#openappsettings)
* [`enableLogging()`](#enablelogging)
* [`disableLogging()`](#disablelogging)
* [Interfaces](#interfaces)
* [Type Aliases](#type-aliases)
* [Enums](#enums)

</docgen-index>

<docgen-api>
<!--Update the source file JSDoc comments and rerun docgen to update the docs below-->

### checkPermissions()

```typescript
checkPermissions() => Promise<PermissionStatus>
```

Check the status of system permissions:
- **ble** - Bluetooth access
- **location** - Location access, android only

**Returns:** <code>Promise&lt;<a href="#permissionstatus">PermissionStatus</a>&gt;</code>

--------------------


### requestPermissions()

```typescript
requestPermissions() => Promise<PermissionStatus>
```

Have the system prompt the user for access to the proper permissions - Android only.

**Returns:** <code>Promise&lt;<a href="#permissionstatus">PermissionStatus</a>&gt;</code>

--------------------


### checkStatus()

```typescript
checkStatus() => Promise<EspProvisioningStatus>
```

See if the bluetooth adapter is up and running

**Returns:** <code>Promise&lt;<a href="#espprovisioningstatus">EspProvisioningStatus</a>&gt;</code>

--------------------


### searchESPDevices(...)

```typescript
searchESPDevices(options: { devicePrefix: string; transport: ESPTransport; security: ESPSecurity; }) => Promise<{ devices?: ESPDevice[]; }>
```

Perform a BLE scan to find devices that are connection with the given devicePrefix. The transport and security
parameters map directly to ESPProvision's own values.

| Param         | Type                                                                                                                                          |
| ------------- | --------------------------------------------------------------------------------------------------------------------------------------------- |
| **`options`** | <code>{ devicePrefix: string; transport: <a href="#esptransport">ESPTransport</a>; security: <a href="#espsecurity">ESPSecurity</a>; }</code> |

**Returns:** <code>Promise&lt;{ devices?: ESPDevice[]; }&gt;</code>

--------------------


### connect(...)

```typescript
connect(options: { deviceName: string; proofOfPossession: string; }) => Promise<{ connected: boolean; }>
```

Connect to the device with the given name using the given proofOfPossession.

| Param         | Type                                                            |
| ------------- | --------------------------------------------------------------- |
| **`options`** | <code>{ deviceName: string; proofOfPossession: string; }</code> |

**Returns:** <code>Promise&lt;{ connected: boolean; }&gt;</code>

--------------------


### scanWifiList(...)

```typescript
scanWifiList(options: { deviceName: string; }) => Promise<{ networks?: ESPNetwork[]; }>
```

Request a list of available WiFi networks from the device with the given name.

| Param         | Type                                 |
| ------------- | ------------------------------------ |
| **`options`** | <code>{ deviceName: string; }</code> |

**Returns:** <code>Promise&lt;{ networks?: ESPNetwork[]; }&gt;</code>

--------------------


### provision(...)

```typescript
provision(options: { deviceName: string; ssid: string; passPhrase?: string; }) => Promise<{ success: boolean; }>
```

Provision the device onto WiFi using the given ssid and passPhrase.

| Param         | Type                                                                    |
| ------------- | ----------------------------------------------------------------------- |
| **`options`** | <code>{ deviceName: string; ssid: string; passPhrase?: string; }</code> |

**Returns:** <code>Promise&lt;{ success: boolean; }&gt;</code>

--------------------


### sendCustomDataString(...)

```typescript
sendCustomDataString(options: { deviceName: string; path: string; dataString: string; }) => Promise<{ success: boolean; returnString?: string; }>
```

Send a custom string to the device with the given name. This is usefull if you need to share other data with
your device during provisioning. NOTE: Android will truncate returned strings to around 512 bytes. If you need
to send more than 512 bytes back on a read you'll need to implement a mechanism to do so.

| Param         | Type                                                                   |
| ------------- | ---------------------------------------------------------------------- |
| **`options`** | <code>{ deviceName: string; path: string; dataString: string; }</code> |

**Returns:** <code>Promise&lt;{ success: boolean; returnString?: string; }&gt;</code>

--------------------


### disconnect(...)

```typescript
disconnect(options: { deviceName: string; }) => Promise<void>
```

Disconnect from the device.

| Param         | Type                                 |
| ------------- | ------------------------------------ |
| **`options`** | <code>{ deviceName: string; }</code> |

--------------------


### openLocationSettings()

```typescript
openLocationSettings() => Promise<{ value: boolean; }>
```

Open the user's location settings for your app. Android only.

**Returns:** <code>Promise&lt;{ value: boolean; }&gt;</code>

--------------------


### openBluetoothSettings()

```typescript
openBluetoothSettings() => Promise<{ value: boolean; }>
```

Open the user's bluetooth settings for your app. Android only.

**Returns:** <code>Promise&lt;{ value: boolean; }&gt;</code>

--------------------


### openAppSettings()

```typescript
openAppSettings() => Promise<{ value: boolean; }>
```

Open the OS settings for your app.

**Returns:** <code>Promise&lt;{ value: boolean; }&gt;</code>

--------------------


### enableLogging()

```typescript
enableLogging() => Promise<void>
```

Enable extra logging - useful for troubleshooting. Best on iOS because the iOS ESPProvision
library offers much more verbose logging when enabled.

--------------------


### disableLogging()

```typescript
disableLogging() => Promise<void>
```

Disable detailed logging.

--------------------


### Interfaces


#### PermissionStatus

| Prop           | Type                                                        |
| -------------- | ----------------------------------------------------------- |
| **`ble`**      | <code><a href="#permissionstate">PermissionState</a></code> |
| **`location`** | <code><a href="#permissionstate">PermissionState</a></code> |


#### EspProvisioningStatus

| Prop           | Type                                                                       |
| -------------- | -------------------------------------------------------------------------- |
| **`ble`**      | <code>{ supported: boolean; allowed: boolean; poweredOn: boolean; }</code> |
| **`location`** | <code>{ allowed: boolean; }</code>                                         |


#### ESPDevice

| Prop                    | Type                                                                          | Description                          |
| ----------------------- | ----------------------------------------------------------------------------- | ------------------------------------ |
| **`name`**              | <code>string</code>                                                           | Your devices must have a unique name |
| **`advertisementData`** | <code><a href="#espdeviceadvertisingdata">ESPDeviceAdvertisingData</a></code> |                                      |


#### ESPDeviceAdvertisingData

| Prop                   | Type                  | Description                                                                                                                          |
| ---------------------- | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------ |
| **`localName`**        | <code>string</code>   | The advertised local name of the device                                                                                              |
| **`isConnectable`**    | <code>number</code>   | 1 if the device is connectable, 0 if not. Android 8.0+ only.                                                                         |
| **`manufacturerData`** | <code>string</code>   | Manufacturer specific data as a lowercase hex string. The first 2 bytes are the company ID (little-endian), followed by the payload. |
| **`serviceUUIDs`**     | <code>string[]</code> | Advertised service UUIDs, uppercase                                                                                                  |


#### ESPNetwork

| Prop       | Type                                                                                      |
| ---------- | ----------------------------------------------------------------------------------------- |
| **`ssid`** | <code>string</code>                                                                       |
| **`rssi`** | <code>number</code>                                                                       |
| **`auth`** | <code>'open' \| 'wep' \| 'wpapsk' \| 'wpawpa2psk' \| 'wpa2enterprise' \| 'unknown'</code> |


### Type Aliases


#### PermissionState

<code>'prompt' | 'prompt-with-rationale' | 'granted' | 'denied'</code>


### Enums


#### ESPTransport

| Members      | Value                 |
| ------------ | --------------------- |
| **`ble`**    | <code>'ble'</code>    |
| **`softap`** | <code>'softap'</code> |


#### ESPSecurity

| Members        | Value                   |
| -------------- | ----------------------- |
| **`unsecure`** | <code>'unsecure'</code> |
| **`secure`**   | <code>'secure'</code>   |

</docgen-api>
