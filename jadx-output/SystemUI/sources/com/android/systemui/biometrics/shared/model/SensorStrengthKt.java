package com.android.systemui.biometrics.shared.model;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class SensorStrengthKt {
    public static final int toInt(SensorStrength sensorStrength) {
        int iOrdinal = sensorStrength.ordinal();
        if (iOrdinal == 0) {
            return 0;
        }
        if (iOrdinal == 1) {
            return 1;
        }
        if (iOrdinal == 2) {
            return 2;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return 0;
    }

    public static final SensorStrength toSensorStrength(int i) {
        if (i == 0) {
            return SensorStrength.CONVENIENCE;
        }
        if (i == 1) {
            return SensorStrength.WEAK;
        }
        if (i == 2) {
            return SensorStrength.STRONG;
        }
        Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Invalid SensorStrength value: "));
        return null;
    }
}
