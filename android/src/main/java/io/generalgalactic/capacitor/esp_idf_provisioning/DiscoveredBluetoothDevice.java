package io.generalgalactic.capacitor.esp_idf_provisioning;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.le.ScanRecord;
import android.bluetooth.le.ScanResult;
import android.os.Build;
import android.os.ParcelUuid;
import android.util.SparseArray;
import com.getcapacitor.JSArray;
import com.getcapacitor.JSObject;
import java.io.ByteArrayOutputStream;
import java.util.List;
import java.util.Locale;

public class DiscoveredBluetoothDevice {

    private BluetoothDevice bluetoothDevice;
    private ScanResult scanResult;
    private String serviceUUID;
    private Number rssi;

    public DiscoveredBluetoothDevice(BluetoothDevice bluetoothDevice, ScanResult scanResult) {
        this.bluetoothDevice = bluetoothDevice;
        this.scanResult = scanResult;
        this.rssi = scanResult.getRssi();

        ScanRecord scanRecord = scanResult.getScanRecord();
        if (scanRecord != null && scanRecord.getServiceUuids() != null && scanRecord.getServiceUuids().size() > 0) {
            this.serviceUUID = scanRecord.getServiceUuids().get(0).toString();
        }
    }

    @SuppressLint("MissingPermission")
    public String getName() {
        return this.bluetoothDevice.getName();
    }

    public BluetoothDevice getBluetoothDevice() {
        return this.bluetoothDevice;
    }

    public Number getRssi() {
        return rssi;
    }

    public String getServiceUUID() {
        return serviceUUID;
    }

    /**
     * Builds the advertisement data in the shape documented by ESPDeviceAdvertisingData (src/definitions.ts).
     */
    public JSObject getAdvertisementData() {
        JSObject output = new JSObject();
        ScanRecord scanRecord = this.scanResult.getScanRecord();

        String localName = scanRecord != null ? scanRecord.getDeviceName() : null;
        if (localName == null) localName = this.getName();
        if (localName != null) output.put("localName", localName);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            output.put("isConnectable", this.scanResult.isConnectable() ? 1 : 0);
        }

        if (scanRecord == null) return output;

        List<ParcelUuid> serviceUuids = scanRecord.getServiceUuids();
        if (serviceUuids != null && !serviceUuids.isEmpty()) {
            JSArray uuids = new JSArray();
            for (ParcelUuid uuid : serviceUuids) {
                uuids.put(uuid.toString().toUpperCase(Locale.ROOT));
            }
            output.put("serviceUUIDs", uuids);
        }

        // Match iOS kCBAdvDataManufacturerData: 2-byte little-endian company ID followed by the payload.
        SparseArray<byte[]> manufacturerData = scanRecord.getManufacturerSpecificData();
        if (manufacturerData != null && manufacturerData.size() > 0) {
            ByteArrayOutputStream bytes = new ByteArrayOutputStream();
            for (int i = 0; i < manufacturerData.size(); i++) {
                int companyId = manufacturerData.keyAt(i);
                byte[] payload = manufacturerData.valueAt(i);
                bytes.write(companyId & 0xFF);
                bytes.write((companyId >> 8) & 0xFF);
                if (payload != null) bytes.write(payload, 0, payload.length);
            }
            output.put("manufacturerData", bytesToHex(bytes.toByteArray()));
        }

        return output;
    }

    private static String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder(bytes.length * 2);
        for (byte b : bytes) {
            sb.append(String.format("%02x", b & 0xFF));
        }
        return sb.toString();
    }
}
