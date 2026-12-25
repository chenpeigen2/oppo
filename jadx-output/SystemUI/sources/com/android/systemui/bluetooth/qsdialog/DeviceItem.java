package com.android.systemui.bluetooth.qsdialog;

import android.graphics.drawable.Drawable;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.systemui.biometrics.ui.PromptIconState$$ExternalSyntheticOutline0;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DeviceItem {
    private String actionAccessibilityLabel;
    public final int actionIconAccessibilityLabelRes;
    public final int actionIconRes;
    private final Integer background;
    private final CachedBluetoothDevice cachedBluetoothDevice;
    private final String connectionSummary;
    private final String deviceName;
    private final Pair<Drawable, String> iconWithDescription;
    public boolean isActive;
    public boolean isEnabled;
    private final DeviceItemType type;

    /* JADX WARN: Multi-variable type inference failed */
    public DeviceItem(DeviceItemType deviceItemType, CachedBluetoothDevice cachedBluetoothDevice, String str, String str2, Pair<? extends Drawable, String> pair, Integer num, boolean z, String str3, boolean z2, int i, int i2) {
        this.type = deviceItemType;
        this.cachedBluetoothDevice = cachedBluetoothDevice;
        this.deviceName = str;
        this.connectionSummary = str2;
        this.iconWithDescription = pair;
        this.background = num;
        this.isEnabled = z;
        this.actionAccessibilityLabel = str3;
        this.isActive = z2;
        this.actionIconRes = i;
        this.actionIconAccessibilityLabelRes = i2;
    }

    public final DeviceItemType component1() {
        return this.type;
    }

    public final CachedBluetoothDevice component2() {
        return this.cachedBluetoothDevice;
    }

    public final String component3() {
        return this.deviceName;
    }

    public final String component4() {
        return this.connectionSummary;
    }

    public final Pair<Drawable, String> component5() {
        return this.iconWithDescription;
    }

    public final Integer component6() {
        return this.background;
    }

    public final String component8() {
        return this.actionAccessibilityLabel;
    }

    public final DeviceItem copy(DeviceItemType deviceItemType, CachedBluetoothDevice cachedBluetoothDevice, String str, String str2, Pair<? extends Drawable, String> pair, Integer num, boolean z, String str3, boolean z2, int i, int i2) {
        return new DeviceItem(deviceItemType, cachedBluetoothDevice, str, str2, pair, num, z, str3, z2, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceItem)) {
            return false;
        }
        DeviceItem deviceItem = (DeviceItem) obj;
        return this.type == deviceItem.type && Intrinsics.areEqual(this.cachedBluetoothDevice, deviceItem.cachedBluetoothDevice) && Intrinsics.areEqual(this.deviceName, deviceItem.deviceName) && Intrinsics.areEqual(this.connectionSummary, deviceItem.connectionSummary) && Intrinsics.areEqual(this.iconWithDescription, deviceItem.iconWithDescription) && Intrinsics.areEqual(this.background, deviceItem.background) && this.isEnabled == deviceItem.isEnabled && Intrinsics.areEqual(this.actionAccessibilityLabel, deviceItem.actionAccessibilityLabel) && this.isActive == deviceItem.isActive && this.actionIconRes == deviceItem.actionIconRes && this.actionIconAccessibilityLabelRes == deviceItem.actionIconAccessibilityLabelRes;
    }

    public final String getActionAccessibilityLabel() {
        return this.actionAccessibilityLabel;
    }

    public final int getActionIconAccessibilityLabelRes() {
        return this.actionIconAccessibilityLabelRes;
    }

    public final int getActionIconRes() {
        return this.actionIconRes;
    }

    public final Integer getBackground() {
        return this.background;
    }

    public final CachedBluetoothDevice getCachedBluetoothDevice() {
        return this.cachedBluetoothDevice;
    }

    public final String getConnectionSummary() {
        return this.connectionSummary;
    }

    public final String getDeviceName() {
        return this.deviceName;
    }

    public final Pair<Drawable, String> getIconWithDescription() {
        return this.iconWithDescription;
    }

    public final DeviceItemType getType() {
        return this.type;
    }

    public final int hashCode() {
        int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((this.cachedBluetoothDevice.hashCode() + (this.type.hashCode() * 31)) * 31, 31, this.deviceName), 31, this.connectionSummary);
        Pair<Drawable, String> pair = this.iconWithDescription;
        int iHashCode = (iM + (pair == null ? 0 : pair.hashCode())) * 31;
        Integer num = this.background;
        return Integer.hashCode(this.actionIconAccessibilityLabelRes) + MonoSpline$$ExternalSyntheticOutline0.m(this.actionIconRes, ChangeSize$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((iHashCode + (num != null ? num.hashCode() : 0)) * 31, 31, this.isEnabled), 31, this.actionAccessibilityLabel), 31, this.isActive), 31);
    }

    public final void setActionAccessibilityLabel(String str) {
        this.actionAccessibilityLabel = str;
    }

    public final void setActive(boolean z) {
        this.isActive = z;
    }

    public final void setEnabled(boolean z) {
        this.isEnabled = z;
    }

    public String toString() {
        DeviceItemType deviceItemType = this.type;
        CachedBluetoothDevice cachedBluetoothDevice = this.cachedBluetoothDevice;
        String str = this.deviceName;
        String str2 = this.connectionSummary;
        Pair<Drawable, String> pair = this.iconWithDescription;
        Integer num = this.background;
        boolean z = this.isEnabled;
        String str3 = this.actionAccessibilityLabel;
        boolean z2 = this.isActive;
        StringBuilder sb = new StringBuilder("DeviceItem(type=");
        sb.append(deviceItemType);
        sb.append(", cachedBluetoothDevice=");
        sb.append(cachedBluetoothDevice);
        sb.append(", deviceName=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(sb, str, ", connectionSummary=", str2, ", iconWithDescription=");
        sb.append(pair);
        sb.append(", background=");
        sb.append(num);
        sb.append(", isEnabled=");
        DeviceItem$$ExternalSyntheticOutline0.m(", actionAccessibilityLabel=", str3, ", isActive=", sb, z);
        PromptIconState$$ExternalSyntheticOutline0.m(this.actionIconRes, ", actionIconRes=", ", actionIconAccessibilityLabelRes=", sb, z2);
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.actionIconAccessibilityLabelRes, ")", sb);
    }
}
