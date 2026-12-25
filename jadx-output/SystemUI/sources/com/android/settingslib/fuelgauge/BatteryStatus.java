package com.android.settingslib.fuelgauge;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.SystemProperties;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class BatteryStatus {
    public int chargingStatus;
    public int health;
    public Optional incompatibleCharger;
    public int level;
    public int maxChargingWattage;
    public int plugged;
    public boolean present;
    public int status;

    public BatteryStatus(Intent intent, Optional optional) {
        this.status = intent.getIntExtra("status", 1);
        this.plugged = intent.getIntExtra("plugged", 0);
        int intExtra = intent.getIntExtra("level", -1);
        int intExtra2 = intent.getIntExtra(SurfaceAnimValueHolder.PROPERTY_SCALE, 0);
        this.level = intExtra2 == 0 ? -1 : Math.round((intExtra / intExtra2) * 100.0f);
        this.health = intent.getIntExtra("health", 1);
        this.chargingStatus = intent.getIntExtra("android.os.extra.CHARGING_STATUS", 1);
        this.present = intent.getBooleanExtra("present", true);
        this.incompatibleCharger = optional;
        int intExtra3 = intent.getIntExtra("max_charging_current", -1);
        this.maxChargingWattage = intExtra3 > 0 ? (int) Math.round(intExtra3 * 0.001d * (intent.getIntExtra("max_charging_voltage", -1) <= 0 ? 5000000 : r6) * 0.001d) : -1;
    }

    private static int getFastChargingThresholdResId() {
        if (BatteryUtils.sChargingStringV2Enabled == null) {
            BatteryUtils.sChargingStringV2Enabled = Boolean.valueOf(SystemProperties.getBoolean("charging_string.apply_v2", false));
        }
        return BatteryUtils.sChargingStringV2Enabled.booleanValue() ? R.integer.config_chargingFastThreshold_v2 : R.integer.config_chargingFastThreshold;
    }

    public final int getChargingSpeed(Context context) throws Resources.NotFoundException {
        int integer = context.getResources().getInteger(R.integer.config_chargingSlowlyThreshold);
        int integer2 = context.getResources().getInteger(getFastChargingThresholdResId());
        int i = this.maxChargingWattage;
        if (i <= 0) {
            return -1;
        }
        if (i < integer) {
            return 0;
        }
        return i > integer2 ? 2 : 1;
    }

    public boolean isCharged() {
        return this.status == 5 || this.level >= 100;
    }

    public boolean isPluggedIn() {
        int i = this.plugged;
        return i == 1 || i == 2 || i == 4 || i == 8;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BatteryStatus{status=");
        sb.append(this.status);
        sb.append(",level=");
        sb.append(this.level);
        sb.append(",plugged=");
        sb.append(this.plugged);
        sb.append(",chargingStatus=");
        sb.append(this.chargingStatus);
        sb.append(",maxChargingWattage=");
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.maxChargingWattage, "}", sb);
    }
}
