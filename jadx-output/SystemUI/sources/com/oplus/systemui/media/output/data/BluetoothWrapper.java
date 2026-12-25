package com.oplus.systemui.media.output.data;

import android.bluetooth.BluetoothDevice;
import android.graphics.drawable.Drawable;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class BluetoothWrapper {
    public static final Companion Companion = new Companion();
    private String appleType;
    private final BluetoothDevice device;
    private Drawable icon;
    private final String name;
    public final int type;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public BluetoothWrapper(BluetoothDevice bluetoothDevice, String str, int i, Drawable drawable, String str2) {
        this.device = bluetoothDevice;
        this.name = str;
        this.type = i;
        this.icon = drawable;
        this.appleType = str2;
    }

    public final BluetoothDevice component1() {
        return this.device;
    }

    public final String component2() {
        return this.name;
    }

    public final Drawable component4() {
        return this.icon;
    }

    public final String component5() {
        return this.appleType;
    }

    public final BluetoothWrapper copy(BluetoothDevice bluetoothDevice, String str, int i, Drawable drawable, String str2) {
        return new BluetoothWrapper(bluetoothDevice, str, i, drawable, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BluetoothWrapper)) {
            return false;
        }
        BluetoothWrapper bluetoothWrapper = (BluetoothWrapper) obj;
        return Intrinsics.areEqual(this.device, bluetoothWrapper.device) && Intrinsics.areEqual(this.name, bluetoothWrapper.name) && this.type == bluetoothWrapper.type && Intrinsics.areEqual(this.icon, bluetoothWrapper.icon) && Intrinsics.areEqual(this.appleType, bluetoothWrapper.appleType);
    }

    public final String getAppleType() {
        return this.appleType;
    }

    public final BluetoothDevice getDevice() {
        return this.device;
    }

    public final Drawable getIcon() {
        return this.icon;
    }

    public final String getName() {
        return this.name;
    }

    public final int getType() {
        return this.type;
    }

    public final int hashCode() {
        int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.type, PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.device.hashCode() * 31, 31, this.name), 31);
        Drawable drawable = this.icon;
        int iHashCode = (iM + (drawable == null ? 0 : drawable.hashCode())) * 31;
        String str = this.appleType;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final void setAppleType(String str) {
        this.appleType = str;
    }

    public final void setIcon(Drawable drawable) {
        this.icon = drawable;
    }

    public String toString() {
        return this.device.toString();
    }
}
