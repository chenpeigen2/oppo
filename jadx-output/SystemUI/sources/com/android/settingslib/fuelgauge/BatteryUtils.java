package com.android.settingslib.fuelgauge;

import android.os.SystemProperties;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class BatteryUtils {
    public static Boolean sChargingStringV2Enabled;

    public static void setChargingStringV2Enabled(Boolean bool, boolean z) {
        if (z) {
            SystemProperties.set("charging_string.apply_v2", bool == null ? "" : String.valueOf(bool));
        }
        sChargingStringV2Enabled = bool;
    }

    public static void setChargingStringV2Enabled(Boolean bool) {
        setChargingStringV2Enabled(bool, true);
    }
}
