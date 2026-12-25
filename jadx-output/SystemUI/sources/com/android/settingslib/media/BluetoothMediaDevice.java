package com.android.settingslib.media;

import android.bluetooth.BluetoothClass;
import android.content.Context;
import android.media.MediaRoute2Info;
import android.media.RouteListingPreference;
import com.android.settingslib.bluetooth.BluetoothUtils;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BluetoothMediaDevice extends MediaDevice {
    public final CachedBluetoothDevice mCachedDevice;
    public final boolean mIsMutingExpectedDevice;

    public BluetoothMediaDevice(Context context, CachedBluetoothDevice cachedBluetoothDevice, MediaRoute2Info mediaRoute2Info, DynamicRouteAttributes dynamicRouteAttributes, RouteListingPreference.Item item, boolean z) {
        super(context, mediaRoute2Info, dynamicRouteAttributes, item);
        this.mCachedDevice = cachedBluetoothDevice;
        this.mIsMutingExpectedDevice = z;
        initDeviceRecord();
    }

    public CachedBluetoothDevice getCachedDevice() {
        return this.mCachedDevice;
    }

    public int getGroupId() {
        CachedBluetoothDevice cachedBluetoothDevice = this.mCachedDevice;
        if (cachedBluetoothDevice != null) {
            return cachedBluetoothDevice.getGroupId();
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0034  */
    @Override // com.android.settingslib.media.MediaDevice
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.graphics.drawable.Drawable getIcon() {
        /*
            r5 = this;
            com.android.settingslib.bluetooth.CachedBluetoothDevice r0 = r5.mCachedDevice
            android.bluetooth.BluetoothDevice r0 = r0.getDevice()
            java.util.List r1 = com.android.settingslib.bluetooth.BluetoothUtils.BLUETOOTH_DEVICE_CLASS_HEADSET
            java.lang.String r1 = "settings_ui"
            java.lang.String r2 = "bt_advanced_header_enabled"
            r3 = 1
            boolean r1 = android.provider.DeviceConfig.getBoolean(r1, r2, r3)
            java.lang.String r2 = "BluetoothUtils"
            r4 = 0
            if (r1 != 0) goto L1d
            java.lang.String r0 = "isAdvancedDetailsHeader: advancedEnabled is false"
            android.util.Log.d(r2, r0)
        L1b:
            r3 = r4
            goto L28
        L1d:
            boolean r0 = com.android.settingslib.bluetooth.BluetoothUtils.getBooleanMetaData(r0)
            if (r0 == 0) goto L1b
            java.lang.String r0 = "isAdvancedDetailsHeader: untetheredHeadset is true"
            android.util.Log.d(r2, r0)
        L28:
            android.content.Context r0 = r5.mContext
            if (r3 == 0) goto L34
            r5 = 2131233981(0x7f080cbd, float:1.8084115E38)
            android.graphics.drawable.Drawable r5 = r0.getDrawable(r5)
            return r5
        L34:
            com.android.settingslib.bluetooth.CachedBluetoothDevice r5 = r5.mCachedDevice
            android.util.Pair r5 = com.android.settingslib.bluetooth.BluetoothUtils.getBtClassDrawableWithDescription(r0, r5)
            java.lang.Object r5 = r5.first
            android.graphics.drawable.Drawable r5 = (android.graphics.drawable.Drawable) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.media.BluetoothMediaDevice.getIcon():android.graphics.drawable.Drawable");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0034  */
    @Override // com.android.settingslib.media.MediaDevice
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.graphics.drawable.Drawable getIconWithoutBackground() {
        /*
            r5 = this;
            com.android.settingslib.bluetooth.CachedBluetoothDevice r0 = r5.mCachedDevice
            android.bluetooth.BluetoothDevice r0 = r0.getDevice()
            java.util.List r1 = com.android.settingslib.bluetooth.BluetoothUtils.BLUETOOTH_DEVICE_CLASS_HEADSET
            java.lang.String r1 = "settings_ui"
            java.lang.String r2 = "bt_advanced_header_enabled"
            r3 = 1
            boolean r1 = android.provider.DeviceConfig.getBoolean(r1, r2, r3)
            java.lang.String r2 = "BluetoothUtils"
            r4 = 0
            if (r1 != 0) goto L1d
            java.lang.String r0 = "isAdvancedDetailsHeader: advancedEnabled is false"
            android.util.Log.d(r2, r0)
        L1b:
            r3 = r4
            goto L28
        L1d:
            boolean r0 = com.android.settingslib.bluetooth.BluetoothUtils.getBooleanMetaData(r0)
            if (r0 == 0) goto L1b
            java.lang.String r0 = "isAdvancedDetailsHeader: untetheredHeadset is true"
            android.util.Log.d(r2, r0)
        L28:
            android.content.Context r0 = r5.mContext
            if (r3 == 0) goto L34
            r5 = 2131233981(0x7f080cbd, float:1.8084115E38)
            android.graphics.drawable.Drawable r5 = r0.getDrawable(r5)
            return r5
        L34:
            com.android.settingslib.bluetooth.CachedBluetoothDevice r5 = r5.mCachedDevice
            android.util.Pair r5 = com.android.settingslib.bluetooth.BluetoothUtils.getBtClassDrawableWithDescription(r0, r5)
            java.lang.Object r5 = r5.first
            android.graphics.drawable.Drawable r5 = (android.graphics.drawable.Drawable) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.media.BluetoothMediaDevice.getIconWithoutBackground():android.graphics.drawable.Drawable");
    }

    @Override // com.android.settingslib.media.MediaDevice
    public String getId() {
        return (!this.mCachedDevice.isHearingDevice() || this.mCachedDevice.getHiSyncId() == 0) ? this.mCachedDevice.getAddress() : Long.toString(this.mCachedDevice.getHiSyncId());
    }

    @Override // com.android.settingslib.media.MediaDevice
    public String getName() {
        MediaRoute2Info mediaRoute2Info = this.mRouteInfo;
        return mediaRoute2Info != null ? mediaRoute2Info.getName().toString() : this.mCachedDevice.getName();
    }

    @Override // com.android.settingslib.media.MediaDevice
    public int getSelectionBehavior() {
        return 1;
    }

    @Override // com.android.settingslib.media.MediaDevice
    public String getSummary() {
        return (isConnected() || this.mCachedDevice.isBusy()) ? this.mCachedDevice.getConnectionSummary() : this.mContext.getString(R.string.bluetooth_disconnected);
    }

    @Override // com.android.settingslib.media.MediaDevice
    public final boolean isCarKitDevice() {
        BluetoothClass bluetoothClass = this.mCachedDevice.getDevice().getBluetoothClass();
        if (bluetoothClass == null) {
            return false;
        }
        int deviceClass = bluetoothClass.getDeviceClass();
        return deviceClass == 1032 || deviceClass == 1056;
    }

    @Override // com.android.settingslib.media.MediaDevice
    public final boolean isConnected() {
        return this.mCachedDevice.getBondState() == 12 && this.mCachedDevice.isConnected();
    }

    @Override // com.android.settingslib.media.MediaDevice
    public final boolean isFastPairDevice() {
        CachedBluetoothDevice cachedBluetoothDevice = this.mCachedDevice;
        return cachedBluetoothDevice != null && BluetoothUtils.getBooleanMetaData(cachedBluetoothDevice.getDevice());
    }

    @Override // com.android.settingslib.media.MediaDevice
    public final boolean isMutingExpectedDevice() {
        return this.mIsMutingExpectedDevice;
    }
}
