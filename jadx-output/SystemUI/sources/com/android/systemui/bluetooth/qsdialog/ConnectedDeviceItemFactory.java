package com.android.systemui.bluetooth.qsdialog;

import android.content.Context;
import android.content.res.Resources;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.systemui.R;
import com.android.systemui.bluetooth.qsdialog.DeviceItemFactory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class ConnectedDeviceItemFactory extends DeviceItemFactory {
    @Override // com.android.systemui.bluetooth.qsdialog.DeviceItemFactory
    public DeviceItem create(Context context, CachedBluetoothDevice cachedBluetoothDevice) throws Resources.NotFoundException {
        DeviceItemFactory.Companion companion = DeviceItemFactory.Companion;
        DeviceItemType deviceItemType = DeviceItemType.CONNECTED_BLUETOOTH_DEVICE;
        String connectionSummary = cachedBluetoothDevice.getConnectionSummary();
        if (connectionSummary == null || connectionSummary.length() == 0) {
            connectionSummary = null;
        }
        if (connectionSummary == null) {
            connectionSummary = context.getString(R.string.quick_settings_bluetooth_device_connected);
        }
        return companion.createDeviceItem(cachedBluetoothDevice, deviceItemType, connectionSummary, cachedBluetoothDevice.isBusy() ? R.drawable.bluetooth_tile_dialog_bg_off_busy : R.drawable.bluetooth_tile_dialog_bg_off, context.getString(R.string.accessibility_quick_settings_bluetooth_device_tap_to_disconnect), false, R.drawable.ic_settings_24dp, R.string.accessibility_bluetooth_device_settings_gear_with_name);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0053 A[RETURN] */
    @Override // com.android.systemui.bluetooth.qsdialog.DeviceItemFactory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean isFilterMatched(android.content.Context r2, com.android.settingslib.bluetooth.CachedBluetoothDevice r3, boolean r4, boolean r5) {
        /*
            r1 = this;
            android.bluetooth.BluetoothDevice r1 = r3.getDevice()
            boolean r1 = com.android.settingslib.bluetooth.BluetoothUtils.isExclusivelyManagedBluetoothDevice(r2, r1)
            r2 = 0
            if (r1 != 0) goto L54
            r1 = 2
            r5 = 1
            if (r4 == 0) goto L11
            r4 = r5
            goto L12
        L11:
            r4 = r1
        L12:
            boolean r0 = com.android.settingslib.bluetooth.BluetoothUtils.isDeviceConnected(r3)
            if (r0 == 0) goto L50
            boolean r0 = r3.isConnectedAshaHearingAidDevice()
            if (r0 != 0) goto L50
            boolean r0 = r3.isConnectedLeAudioDevice()
            if (r0 == 0) goto L25
            goto L50
        L25:
            if (r4 == r5) goto L3f
            if (r4 == r1) goto L2a
            goto L50
        L2a:
            com.android.settingslib.bluetooth.LocalBluetoothProfileManager r4 = r3.mProfileManager
            com.android.settingslib.bluetooth.A2dpProfile r4 = r4.getA2dpProfile()
            if (r4 == 0) goto L3c
            android.bluetooth.BluetoothDevice r3 = r3.mDevice
            int r3 = r4.getConnectionStatus(r3)
            if (r3 != r1) goto L3c
        L3a:
            r1 = r5
            goto L3d
        L3c:
            r1 = r2
        L3d:
            r1 = r1 ^ r5
            goto L51
        L3f:
            com.android.settingslib.bluetooth.LocalBluetoothProfileManager r4 = r3.mProfileManager
            com.android.settingslib.bluetooth.HeadsetProfile r4 = r4.getHeadsetProfile()
            if (r4 == 0) goto L3c
            android.bluetooth.BluetoothDevice r3 = r3.mDevice
            int r3 = r4.getConnectionStatus(r3)
            if (r3 != r1) goto L3c
            goto L3a
        L50:
            r1 = r2
        L51:
            if (r1 == 0) goto L54
            return r5
        L54:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bluetooth.qsdialog.ConnectedDeviceItemFactory.isFilterMatched(android.content.Context, com.android.settingslib.bluetooth.CachedBluetoothDevice, boolean, boolean):boolean");
    }
}
