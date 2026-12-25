package com.android.systemui.bluetooth.qsdialog;

import android.content.Context;
import com.android.settingslib.bluetooth.BluetoothUtils;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AvailableAudioSharingMediaDeviceItemFactory extends AvailableMediaDeviceItemFactory {
    private final LocalBluetoothManager localBluetoothManager;

    public AvailableAudioSharingMediaDeviceItemFactory(LocalBluetoothManager localBluetoothManager) {
        this.localBluetoothManager = localBluetoothManager;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AvailableMediaDeviceItemFactory, com.android.systemui.bluetooth.qsdialog.DeviceItemFactory
    public DeviceItem create(Context context, CachedBluetoothDevice cachedBluetoothDevice) {
        return DeviceItemFactory.Companion.createDeviceItem(cachedBluetoothDevice, DeviceItemType.AVAILABLE_AUDIO_SHARING_MEDIA_BLUETOOTH_DEVICE, context.getString(R.string.quick_settings_bluetooth_device_audio_sharing_or_switch_active), cachedBluetoothDevice.isBusy() ? R.drawable.bluetooth_tile_dialog_bg_off_busy : R.drawable.bluetooth_tile_dialog_bg_off, "", false, R.drawable.ic_add, R.string.accessibility_bluetooth_device_settings_plus_button_with_name);
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AvailableMediaDeviceItemFactory, com.android.systemui.bluetooth.qsdialog.DeviceItemFactory
    public boolean isFilterMatched(Context context, CachedBluetoothDevice cachedBluetoothDevice, boolean z, boolean z2) {
        return z2 && !z && super.isFilterMatched(context, cachedBluetoothDevice, false, true) && BluetoothUtils.isAvailableAudioSharingMediaBluetoothDevice(cachedBluetoothDevice, this.localBluetoothManager);
    }
}
