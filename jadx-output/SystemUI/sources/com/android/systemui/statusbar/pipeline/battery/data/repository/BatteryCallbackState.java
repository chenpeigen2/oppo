package com.android.systemui.statusbar.pipeline.battery.data.repository;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BatteryCallbackState {
    public final boolean isBatteryDefenderEnabled;
    public final boolean isExtremePowerSaveEnabled;
    public final boolean isIncompatibleCharging;
    public final boolean isPluggedIn;
    public final boolean isPowerSaveEnabled;
    public final boolean isStateUnknown;
    private final Integer level;

    public /* synthetic */ BatteryCallbackState(int i) {
        this(null, false, false, false, false, (i & 32) == 0, false);
    }

    public static /* synthetic */ BatteryCallbackState copy$default(BatteryCallbackState batteryCallbackState, Integer num, boolean z, boolean z2, boolean z3, boolean z4, int i) {
        if ((i & 1) != 0) {
            num = batteryCallbackState.level;
        }
        Integer num2 = num;
        if ((i & 2) != 0) {
            z = batteryCallbackState.isPluggedIn;
        }
        boolean z5 = z;
        if ((i & 4) != 0) {
            z2 = batteryCallbackState.isPowerSaveEnabled;
        }
        boolean z6 = z2;
        boolean z7 = batteryCallbackState.isExtremePowerSaveEnabled;
        if ((i & 16) != 0) {
            z3 = batteryCallbackState.isBatteryDefenderEnabled;
        }
        boolean z8 = z3;
        boolean z9 = (i & 32) != 0 ? batteryCallbackState.isStateUnknown : false;
        if ((i & 64) != 0) {
            z4 = batteryCallbackState.isIncompatibleCharging;
        }
        return batteryCallbackState.copy(num2, z5, z6, z7, z8, z9, z4);
    }

    public final Integer component1() {
        return this.level;
    }

    public final BatteryCallbackState copy(Integer num, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        return new BatteryCallbackState(num, z, z2, z3, z4, z5, z6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BatteryCallbackState)) {
            return false;
        }
        BatteryCallbackState batteryCallbackState = (BatteryCallbackState) obj;
        return Intrinsics.areEqual(this.level, batteryCallbackState.level) && this.isPluggedIn == batteryCallbackState.isPluggedIn && this.isPowerSaveEnabled == batteryCallbackState.isPowerSaveEnabled && this.isExtremePowerSaveEnabled == batteryCallbackState.isExtremePowerSaveEnabled && this.isBatteryDefenderEnabled == batteryCallbackState.isBatteryDefenderEnabled && this.isStateUnknown == batteryCallbackState.isStateUnknown && this.isIncompatibleCharging == batteryCallbackState.isIncompatibleCharging;
    }

    public final Integer getLevel() {
        return this.level;
    }

    public final int hashCode() {
        Integer num = this.level;
        return Boolean.hashCode(this.isIncompatibleCharging) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((num == null ? 0 : num.hashCode()) * 31, 31, this.isPluggedIn), 31, this.isPowerSaveEnabled), 31, this.isExtremePowerSaveEnabled), 31, this.isBatteryDefenderEnabled), 31, this.isStateUnknown);
    }

    public String toString() {
        Integer num = this.level;
        StringBuilder sb = new StringBuilder("BatteryCallbackState(level=");
        sb.append(num);
        sb.append(", isPluggedIn=");
        sb.append(this.isPluggedIn);
        sb.append(", isPowerSaveEnabled=");
        KeyguardLogger$$ExternalSyntheticOutline0.m(", isExtremePowerSaveEnabled=", ", isBatteryDefenderEnabled=", sb, this.isPowerSaveEnabled, this.isExtremePowerSaveEnabled);
        KeyguardLogger$$ExternalSyntheticOutline0.m(", isStateUnknown=", ", isIncompatibleCharging=", sb, this.isBatteryDefenderEnabled, this.isStateUnknown);
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, this.isIncompatibleCharging);
    }

    public BatteryCallbackState(Integer num, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.level = num;
        this.isPluggedIn = z;
        this.isPowerSaveEnabled = z2;
        this.isExtremePowerSaveEnabled = z3;
        this.isBatteryDefenderEnabled = z4;
        this.isStateUnknown = z5;
        this.isIncompatibleCharging = z6;
    }
}
