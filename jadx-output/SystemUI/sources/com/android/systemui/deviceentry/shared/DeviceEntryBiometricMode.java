package com.android.systemui.deviceentry.shared;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DeviceEntryBiometricMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DeviceEntryBiometricMode[] $VALUES;
    public static final DeviceEntryBiometricMode CO_EXPERIENCE;
    public static final DeviceEntryBiometricMode FACE_ONLY;
    public static final DeviceEntryBiometricMode FINGERPRINT_ONLY;
    public static final DeviceEntryBiometricMode NONE;

    static {
        DeviceEntryBiometricMode deviceEntryBiometricMode = new DeviceEntryBiometricMode("NONE", 0);
        NONE = deviceEntryBiometricMode;
        DeviceEntryBiometricMode deviceEntryBiometricMode2 = new DeviceEntryBiometricMode("FACE_ONLY", 1);
        FACE_ONLY = deviceEntryBiometricMode2;
        DeviceEntryBiometricMode deviceEntryBiometricMode3 = new DeviceEntryBiometricMode("FINGERPRINT_ONLY", 2);
        FINGERPRINT_ONLY = deviceEntryBiometricMode3;
        DeviceEntryBiometricMode deviceEntryBiometricMode4 = new DeviceEntryBiometricMode("CO_EXPERIENCE", 3);
        CO_EXPERIENCE = deviceEntryBiometricMode4;
        DeviceEntryBiometricMode[] deviceEntryBiometricModeArr = {deviceEntryBiometricMode, deviceEntryBiometricMode2, deviceEntryBiometricMode3, deviceEntryBiometricMode4};
        $VALUES = deviceEntryBiometricModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(deviceEntryBiometricModeArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static DeviceEntryBiometricMode valueOf(String str) {
        return (DeviceEntryBiometricMode) Enum.valueOf(DeviceEntryBiometricMode.class, str);
    }

    public static DeviceEntryBiometricMode[] values() {
        return (DeviceEntryBiometricMode[]) $VALUES.clone();
    }
}
