package com.oplus.deviceplugin.sdk.entity;

import androidx.annotation.Keep;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@Keep
/* loaded from: classes6.dex */
public final class BatteryInfo {
    private BatteryType batteryType;
    private boolean charge;
    private int value;

    public /* synthetic */ BatteryInfo(BatteryType batteryType, int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(batteryType, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? false : z);
    }

    public static /* synthetic */ BatteryInfo copy$default(BatteryInfo batteryInfo, BatteryType batteryType, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            batteryType = batteryInfo.batteryType;
        }
        if ((i2 & 2) != 0) {
            i = batteryInfo.value;
        }
        if ((i2 & 4) != 0) {
            z = batteryInfo.charge;
        }
        return batteryInfo.copy(batteryType, i, z);
    }

    public final BatteryType component1() {
        return this.batteryType;
    }

    public final int component2() {
        return this.value;
    }

    public final boolean component3() {
        return this.charge;
    }

    public final BatteryInfo copy(BatteryType batteryType, int i, boolean z) {
        return new BatteryInfo(batteryType, i, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BatteryInfo)) {
            return false;
        }
        BatteryInfo batteryInfo = (BatteryInfo) obj;
        return this.batteryType == batteryInfo.batteryType && this.value == batteryInfo.value && this.charge == batteryInfo.charge;
    }

    public final BatteryType getBatteryType() {
        return this.batteryType;
    }

    public final boolean getCharge() {
        return this.charge;
    }

    public final int getValue() {
        return this.value;
    }

    public int hashCode() {
        return Boolean.hashCode(this.charge) + MonoSpline$$ExternalSyntheticOutline0.m(this.value, this.batteryType.hashCode() * 31, 31);
    }

    public final void setBatteryType(BatteryType batteryType) {
        this.batteryType = batteryType;
    }

    public final void setCharge(boolean z) {
        this.charge = z;
    }

    public final void setValue(int i) {
        this.value = i;
    }

    public String toString() {
        BatteryType batteryType = this.batteryType;
        int i = this.value;
        boolean z = this.charge;
        StringBuilder sb = new StringBuilder("BatteryInfo(batteryType=");
        sb.append(batteryType);
        sb.append(", value=");
        sb.append(i);
        sb.append(", charge=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, z);
    }

    public BatteryInfo(BatteryType batteryType, int i, boolean z) {
        this.batteryType = batteryType;
        this.value = i;
        this.charge = z;
    }
}
