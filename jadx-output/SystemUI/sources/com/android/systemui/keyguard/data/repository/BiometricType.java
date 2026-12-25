package com.android.systemui.keyguard.data.repository;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BiometricType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BiometricType[] $VALUES;
    public static final BiometricType FACE;
    public static final BiometricType OTHER_FINGERPRINT;
    public static final BiometricType REAR_FINGERPRINT;
    public static final BiometricType SIDE_FINGERPRINT;
    public static final BiometricType UNDER_DISPLAY_FINGERPRINT;
    public static final BiometricType UNKNOWN;
    private final boolean isFingerprint;

    static {
        BiometricType biometricType = new BiometricType("UNKNOWN", 0, false);
        UNKNOWN = biometricType;
        BiometricType biometricType2 = new BiometricType("REAR_FINGERPRINT", 1, true);
        REAR_FINGERPRINT = biometricType2;
        BiometricType biometricType3 = new BiometricType("UNDER_DISPLAY_FINGERPRINT", 2, true);
        UNDER_DISPLAY_FINGERPRINT = biometricType3;
        BiometricType biometricType4 = new BiometricType("SIDE_FINGERPRINT", 3, true);
        SIDE_FINGERPRINT = biometricType4;
        BiometricType biometricType5 = new BiometricType("OTHER_FINGERPRINT", 4, true);
        OTHER_FINGERPRINT = biometricType5;
        BiometricType biometricType6 = new BiometricType("FACE", 5, false);
        FACE = biometricType6;
        BiometricType[] biometricTypeArr = {biometricType, biometricType2, biometricType3, biometricType4, biometricType5, biometricType6};
        $VALUES = biometricTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(biometricTypeArr);
    }

    public BiometricType(String str, int i, boolean z) {
        this.isFingerprint = z;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static BiometricType valueOf(String str) {
        return (BiometricType) Enum.valueOf(BiometricType.class, str);
    }

    public static BiometricType[] values() {
        return (BiometricType[]) $VALUES.clone();
    }

    public final boolean isFingerprint() {
        return this.isFingerprint;
    }
}
