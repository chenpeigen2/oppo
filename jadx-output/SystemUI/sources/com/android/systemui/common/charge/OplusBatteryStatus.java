package com.android.systemui.common.charge;

import android.content.Intent;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import com.android.settingslib.fuelgauge.BatteryStatus;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusBatteryStatus extends BatteryStatus {
    public int mNotifyCode;
    public final int mReverseChargeType;
    public final int mShiftPrompt;

    public OplusBatteryStatus(Intent intent) {
        super(intent, Optional.empty());
        this.mNotifyCode = intent.getIntExtra("notifycode", 0);
        this.mReverseChargeType = intent.getIntExtra("wireless_reverse_chg_type", 0);
        this.mShiftPrompt = intent.getIntExtra("wireless_deviated_chg_type", 0);
    }

    public int getNotifyCode() {
        return this.mNotifyCode;
    }

    @Override // com.android.settingslib.fuelgauge.BatteryStatus
    public final boolean isCharged() {
        return this.status == 5;
    }

    @Override // com.android.settingslib.fuelgauge.BatteryStatus
    public final boolean isPluggedIn() {
        return this.plugged != 0;
    }

    public void setNotifyCode(int i) {
        this.mNotifyCode = i;
    }

    @Override // com.android.settingslib.fuelgauge.BatteryStatus
    public final String toString() {
        StringBuilder sb = new StringBuilder("BatteryStatus{status=");
        sb.append(this.status);
        sb.append(",level=");
        sb.append(this.level);
        sb.append(",plugged=");
        sb.append(this.plugged);
        sb.append(",maxChargingWattage=");
        sb.append(this.maxChargingWattage);
        sb.append(",mNotifyCode=");
        sb.append(this.mNotifyCode);
        sb.append(", mReverseChargeType=");
        sb.append(this.mReverseChargeType);
        sb.append(",mShiftPrompt=");
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.mShiftPrompt, "}", sb);
    }
}
