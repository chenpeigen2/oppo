package com.android.systemui.bluetooth.qsdialog;

import android.content.Context;
import android.content.res.Resources;
import com.android.settingslib.bluetooth.BluetoothUtils;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.systemui.R;
import com.android.systemui.bluetooth.qsdialog.DeviceItemFactory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AudioSharingMediaDeviceItemFactory extends DeviceItemFactory {
    private final LocalBluetoothManager localBluetoothManager;

    public AudioSharingMediaDeviceItemFactory(LocalBluetoothManager localBluetoothManager) {
        this.localBluetoothManager = localBluetoothManager;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.DeviceItemFactory
    public DeviceItem create(Context context, CachedBluetoothDevice cachedBluetoothDevice) throws Resources.NotFoundException {
        DeviceItemFactory.Companion companion = DeviceItemFactory.Companion;
        DeviceItemType deviceItemType = DeviceItemType.AUDIO_SHARING_MEDIA_BLUETOOTH_DEVICE;
        String connectionSummary = cachedBluetoothDevice.getConnectionSummary();
        if (connectionSummary == null || connectionSummary.length() == 0) {
            connectionSummary = null;
        }
        if (connectionSummary == null) {
            connectionSummary = context.getString(R.string.quick_settings_bluetooth_device_audio_sharing);
        }
        return companion.createDeviceItem(cachedBluetoothDevice, deviceItemType, connectionSummary, cachedBluetoothDevice.isBusy() ? R.drawable.bluetooth_tile_dialog_bg_off_busy : R.drawable.settingslib_switch_bar_bg_on, "", !cachedBluetoothDevice.isBusy(), R.drawable.ic_check, R.string.accessibility_bluetooth_device_settings_checkmark_with_name);
    }

    @Override // com.android.systemui.bluetooth.qsdialog.DeviceItemFactory
    public boolean isFilterMatched(Context context, CachedBluetoothDevice cachedBluetoothDevice, boolean z, boolean z2) {
        return z2 && !z && BluetoothUtils.hasConnectedBroadcastSource(cachedBluetoothDevice, this.localBluetoothManager);
    }
}
