package com.android.settingslib.bluetooth;

import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BatteryLevelsInfo {
    public final int caseBatteryLevel;
    public final int leftBatteryLevel;
    public final int overallBatteryLevel;
    public final int rightBatteryLevel;

    public BatteryLevelsInfo(int i, int i2, int i3, int i4) {
        this.leftBatteryLevel = i;
        this.rightBatteryLevel = i2;
        this.caseBatteryLevel = i3;
        this.overallBatteryLevel = i4;
    }

    public final BatteryLevelsInfo copy(int i, int i2, int i3, int i4) {
        return new BatteryLevelsInfo(i, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BatteryLevelsInfo)) {
            return false;
        }
        BatteryLevelsInfo batteryLevelsInfo = (BatteryLevelsInfo) obj;
        return this.leftBatteryLevel == batteryLevelsInfo.leftBatteryLevel && this.rightBatteryLevel == batteryLevelsInfo.rightBatteryLevel && this.caseBatteryLevel == batteryLevelsInfo.caseBatteryLevel && this.overallBatteryLevel == batteryLevelsInfo.overallBatteryLevel;
    }

    public final int getCaseBatteryLevel() {
        return this.caseBatteryLevel;
    }

    public final int getLeftBatteryLevel() {
        return this.leftBatteryLevel;
    }

    public final int getOverallBatteryLevel() {
        return this.overallBatteryLevel;
    }

    public final int getRightBatteryLevel() {
        return this.rightBatteryLevel;
    }

    public final int hashCode() {
        return Integer.hashCode(this.overallBatteryLevel) + MonoSpline$$ExternalSyntheticOutline0.m(this.caseBatteryLevel, MonoSpline$$ExternalSyntheticOutline0.m(this.rightBatteryLevel, Integer.hashCode(this.leftBatteryLevel) * 31, 31), 31);
    }

    public String toString() {
        return TimerSpan$$ExternalSyntheticOutline0.m(this.caseBatteryLevel, this.overallBatteryLevel, ", overallBatteryLevel=", ")", FloatList$$ExternalSyntheticOutline0.m("BatteryLevelsInfo(leftBatteryLevel=", this.leftBatteryLevel, this.rightBatteryLevel, ", rightBatteryLevel=", ", caseBatteryLevel="));
    }
}
