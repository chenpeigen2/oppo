package com.android.systemui.biometrics.shared.model;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class FingerprintSensorTypeKt {
    public static final int toInt(FingerprintSensorType fingerprintSensorType) {
        switch (fingerprintSensorType.ordinal()) {
            case 0:
                return 0;
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
                return 6;
            default:
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return 0;
        }
    }

    public static final FingerprintSensorType toSensorType(int i) {
        switch (i) {
            case 0:
                return FingerprintSensorType.UNKNOWN;
            case 1:
                return FingerprintSensorType.REAR;
            case 2:
                return FingerprintSensorType.UDFPS_ULTRASONIC;
            case 3:
                return FingerprintSensorType.UDFPS_OPTICAL;
            case 4:
                return FingerprintSensorType.POWER_BUTTON;
            case 5:
                return FingerprintSensorType.HOME_BUTTON;
            case 6:
                return FingerprintSensorType.STANDALONE;
            default:
                Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Invalid SensorType value: "));
                return null;
        }
    }
}
