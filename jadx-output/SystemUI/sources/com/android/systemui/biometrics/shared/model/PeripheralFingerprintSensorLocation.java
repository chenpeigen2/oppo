package com.android.systemui.biometrics.shared.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PeripheralFingerprintSensorLocation {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PeripheralFingerprintSensorLocation[] $VALUES;
    public static final PeripheralFingerprintSensorLocation KEYBOARD_BOTTOM_LEFT;
    public static final PeripheralFingerprintSensorLocation KEYBOARD_BOTTOM_RIGHT;
    public static final PeripheralFingerprintSensorLocation KEYBOARD_TOP_RIGHT;
    public static final PeripheralFingerprintSensorLocation LEFT_OF_POWER_BUTTON_TOP_RIGHT;
    public static final PeripheralFingerprintSensorLocation LEFT_SIDE;
    public static final PeripheralFingerprintSensorLocation POWER_BUTTON_TOP_RIGHT_KEY;
    public static final PeripheralFingerprintSensorLocation RIGHT_SIDE;
    public static final PeripheralFingerprintSensorLocation UNKNOWN;

    static {
        PeripheralFingerprintSensorLocation peripheralFingerprintSensorLocation = new PeripheralFingerprintSensorLocation("UNKNOWN", 0);
        UNKNOWN = peripheralFingerprintSensorLocation;
        PeripheralFingerprintSensorLocation peripheralFingerprintSensorLocation2 = new PeripheralFingerprintSensorLocation("KEYBOARD_BOTTOM_LEFT", 1);
        KEYBOARD_BOTTOM_LEFT = peripheralFingerprintSensorLocation2;
        PeripheralFingerprintSensorLocation peripheralFingerprintSensorLocation3 = new PeripheralFingerprintSensorLocation("KEYBOARD_BOTTOM_RIGHT", 2);
        KEYBOARD_BOTTOM_RIGHT = peripheralFingerprintSensorLocation3;
        PeripheralFingerprintSensorLocation peripheralFingerprintSensorLocation4 = new PeripheralFingerprintSensorLocation("KEYBOARD_TOP_RIGHT", 3);
        KEYBOARD_TOP_RIGHT = peripheralFingerprintSensorLocation4;
        PeripheralFingerprintSensorLocation peripheralFingerprintSensorLocation5 = new PeripheralFingerprintSensorLocation("RIGHT_SIDE", 4);
        RIGHT_SIDE = peripheralFingerprintSensorLocation5;
        PeripheralFingerprintSensorLocation peripheralFingerprintSensorLocation6 = new PeripheralFingerprintSensorLocation("LEFT_SIDE", 5);
        LEFT_SIDE = peripheralFingerprintSensorLocation6;
        PeripheralFingerprintSensorLocation peripheralFingerprintSensorLocation7 = new PeripheralFingerprintSensorLocation("LEFT_OF_POWER_BUTTON_TOP_RIGHT", 6);
        LEFT_OF_POWER_BUTTON_TOP_RIGHT = peripheralFingerprintSensorLocation7;
        PeripheralFingerprintSensorLocation peripheralFingerprintSensorLocation8 = new PeripheralFingerprintSensorLocation("POWER_BUTTON_TOP_RIGHT_KEY", 7);
        POWER_BUTTON_TOP_RIGHT_KEY = peripheralFingerprintSensorLocation8;
        PeripheralFingerprintSensorLocation[] peripheralFingerprintSensorLocationArr = {peripheralFingerprintSensorLocation, peripheralFingerprintSensorLocation2, peripheralFingerprintSensorLocation3, peripheralFingerprintSensorLocation4, peripheralFingerprintSensorLocation5, peripheralFingerprintSensorLocation6, peripheralFingerprintSensorLocation7, peripheralFingerprintSensorLocation8};
        $VALUES = peripheralFingerprintSensorLocationArr;
        $ENTRIES = EnumEntriesKt.enumEntries(peripheralFingerprintSensorLocationArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static PeripheralFingerprintSensorLocation valueOf(String str) {
        return (PeripheralFingerprintSensorLocation) Enum.valueOf(PeripheralFingerprintSensorLocation.class, str);
    }

    public static PeripheralFingerprintSensorLocation[] values() {
        return (PeripheralFingerprintSensorLocation[]) $VALUES.clone();
    }
}
