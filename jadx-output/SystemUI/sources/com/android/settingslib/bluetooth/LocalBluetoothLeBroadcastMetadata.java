package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothLeBroadcastMetadata;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LocalBluetoothLeBroadcastMetadata {
    private final BluetoothLeBroadcastMetadata metadata;

    public LocalBluetoothLeBroadcastMetadata(BluetoothLeBroadcastMetadata bluetoothLeBroadcastMetadata) {
        this.metadata = bluetoothLeBroadcastMetadata;
    }

    public final BluetoothLeBroadcastMetadata convertToBroadcastMetadata(String str) {
        return BluetoothLeBroadcastMetadataExt.INSTANCE.convertToBroadcastMetadata(str);
    }

    public final String convertToQrCodeString() {
        String qrCodeString;
        BluetoothLeBroadcastMetadata bluetoothLeBroadcastMetadata = this.metadata;
        return (bluetoothLeBroadcastMetadata == null || (qrCodeString = BluetoothLeBroadcastMetadataExt.INSTANCE.toQrCodeString(bluetoothLeBroadcastMetadata)) == null) ? "" : qrCodeString;
    }
}
