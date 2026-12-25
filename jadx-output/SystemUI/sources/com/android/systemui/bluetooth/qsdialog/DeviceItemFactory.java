package com.android.systemui.bluetooth.qsdialog;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.Pair;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class DeviceItemFactory {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final DeviceItem createDeviceItem(CachedBluetoothDevice cachedBluetoothDevice, DeviceItemType deviceItemType, String str, int i, String str2, boolean z, int i2, int i3) throws Resources.NotFoundException {
            String name = cachedBluetoothDevice.getName();
            Pair<Drawable, String> drawableWithDescription = cachedBluetoothDevice.getDrawableWithDescription();
            return new DeviceItem(deviceItemType, cachedBluetoothDevice, name, str, new kotlin.Pair(drawableWithDescription.first, drawableWithDescription.second), Integer.valueOf(i), !cachedBluetoothDevice.isBusy(), str2, z, i2, i3);
        }
    }

    public static final DeviceItem createDeviceItem(CachedBluetoothDevice cachedBluetoothDevice, DeviceItemType deviceItemType, String str, int i, String str2, boolean z, int i2, int i3) {
        return Companion.createDeviceItem(cachedBluetoothDevice, deviceItemType, str, i, str2, z, i2, i3);
    }

    public abstract DeviceItem create(Context context, CachedBluetoothDevice cachedBluetoothDevice);

    public final boolean isFilterMatched(Context context, CachedBluetoothDevice cachedBluetoothDevice, boolean z) {
        return isFilterMatched(context, cachedBluetoothDevice, z, false);
    }

    public abstract boolean isFilterMatched(Context context, CachedBluetoothDevice cachedBluetoothDevice, boolean z, boolean z2);
}
