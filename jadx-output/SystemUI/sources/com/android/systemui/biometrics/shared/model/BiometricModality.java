package com.android.systemui.biometrics.shared.model;

import com.oplus.keyguard.utils.KeyguardUtils;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BiometricModality {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BiometricModality[] $VALUES;
    public static final BiometricModality Face;
    public static final BiometricModality Fingerprint;
    public static final BiometricModality None;

    static {
        BiometricModality biometricModality = new BiometricModality("None", 0);
        None = biometricModality;
        BiometricModality biometricModality2 = new BiometricModality(KeyguardUtils.UNLOCK_BY_FP, 1);
        Fingerprint = biometricModality2;
        BiometricModality biometricModality3 = new BiometricModality(KeyguardUtils.UNLOCK_BY_FA, 2);
        Face = biometricModality3;
        BiometricModality[] biometricModalityArr = {biometricModality, biometricModality2, biometricModality3};
        $VALUES = biometricModalityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(biometricModalityArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static BiometricModality valueOf(String str) {
        return (BiometricModality) Enum.valueOf(BiometricModality.class, str);
    }

    public static BiometricModality[] values() {
        return (BiometricModality[]) $VALUES.clone();
    }
}
