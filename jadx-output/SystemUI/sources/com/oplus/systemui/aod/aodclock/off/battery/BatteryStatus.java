package com.oplus.systemui.aod.aodclock.off.battery;

import android.content.Context;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.battery.OplusBatteryController;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class BatteryStatus {
    public boolean mIsPluggedWireless;
    public boolean mIsReverseChargeType;
    public boolean mIsCharging = false;
    public boolean mIsFull = false;
    public int mLevel = -1;

    public BatteryStatus(Context context) {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BatteryStatus)) {
            return false;
        }
        BatteryStatus batteryStatus = (BatteryStatus) obj;
        return this.mIsCharging == batteryStatus.mIsCharging && this.mIsFull == batteryStatus.mIsFull && this.mIsPluggedWireless == batteryStatus.mIsPluggedWireless && this.mIsReverseChargeType == batteryStatus.mIsReverseChargeType && this.mLevel == batteryStatus.mLevel;
    }

    public int getLevel() {
        return Math.min(Math.max(0, this.mLevel), 100);
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.mIsCharging), Boolean.valueOf(this.mIsFull), Boolean.valueOf(this.mIsPluggedWireless), Boolean.valueOf(this.mIsReverseChargeType), Integer.valueOf(this.mLevel));
    }

    public final boolean isLowBattery() {
        return this.mLevel <= 10 && !this.mIsCharging;
    }

    public void setIsCharging(boolean z) {
        this.mIsCharging = z;
    }

    public void setIsFull(boolean z) {
        this.mIsFull = z;
    }

    public void setLevel(int i) {
        this.mLevel = i;
    }

    public void setPluggedWireless(boolean z) {
        this.mIsPluggedWireless = z;
    }

    public void setReverseChargeType(boolean z) {
        this.mIsReverseChargeType = z;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BatteryStatus{mIsCharging = ");
        sb.append(this.mIsCharging);
        sb.append(", mIsFull = ");
        sb.append(this.mIsFull);
        sb.append(", mIsPluggedWireless = ");
        sb.append(this.mIsPluggedWireless);
        sb.append(", mIsReverseChargeType = ");
        sb.append(this.mIsReverseChargeType);
        sb.append(", mLevel=");
        return FloatList$$ExternalSyntheticOutline0.m(sb, this.mLevel, '}');
    }

    public final void updateInfo() {
        this.mIsCharging = OplusBatteryController.getInstance().getCharging();
        this.mIsFull = OplusBatteryController.getInstance().isFull();
        this.mLevel = OplusBatteryController.getInstance().getLevel();
        this.mIsPluggedWireless = OplusBatteryController.getInstance().getWirelessCharging();
        this.mIsReverseChargeType = OplusBatteryController.getInstance().getWirelessChargingReverse();
    }
}
