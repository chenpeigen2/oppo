package com.android.systemui.biometrics.shared.model;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class PeripheralFingerprintSensorLocationKt {
    public static final PeripheralFingerprintSensorLocation toPeripheralFingerprintSensorLocation(byte b) {
        if (b == 0) {
            return PeripheralFingerprintSensorLocation.UNKNOWN;
        }
        if (b == 1) {
            return PeripheralFingerprintSensorLocation.KEYBOARD_BOTTOM_LEFT;
        }
        if (b == 2) {
            return PeripheralFingerprintSensorLocation.KEYBOARD_BOTTOM_RIGHT;
        }
        if (b == 3) {
            return PeripheralFingerprintSensorLocation.KEYBOARD_TOP_RIGHT;
        }
        if (b == 4) {
            return PeripheralFingerprintSensorLocation.RIGHT_SIDE;
        }
        if (b == 5) {
            return PeripheralFingerprintSensorLocation.LEFT_SIDE;
        }
        if (b == 6) {
            return PeripheralFingerprintSensorLocation.LEFT_OF_POWER_BUTTON_TOP_RIGHT;
        }
        if (b == 7) {
            return PeripheralFingerprintSensorLocation.POWER_BUTTON_TOP_RIGHT_KEY;
        }
        Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(b, "Invalid PhysicalSensorLocation value: "));
        return null;
    }
}
