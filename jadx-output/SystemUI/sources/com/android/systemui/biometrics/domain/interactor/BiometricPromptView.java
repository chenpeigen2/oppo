package com.android.systemui.biometrics.domain.interactor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BiometricPromptView {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BiometricPromptView[] $VALUES;
    public static final BiometricPromptView BIOMETRIC;
    public static final BiometricPromptView CREDENTIAL;
    public static final BiometricPromptView FALLBACK;

    static {
        BiometricPromptView biometricPromptView = new BiometricPromptView("CREDENTIAL", 0);
        CREDENTIAL = biometricPromptView;
        BiometricPromptView biometricPromptView2 = new BiometricPromptView("BIOMETRIC", 1);
        BIOMETRIC = biometricPromptView2;
        BiometricPromptView biometricPromptView3 = new BiometricPromptView("FALLBACK", 2);
        FALLBACK = biometricPromptView3;
        BiometricPromptView[] biometricPromptViewArr = {biometricPromptView, biometricPromptView2, biometricPromptView3};
        $VALUES = biometricPromptViewArr;
        $ENTRIES = EnumEntriesKt.enumEntries(biometricPromptViewArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static BiometricPromptView valueOf(String str) {
        return (BiometricPromptView) Enum.valueOf(BiometricPromptView.class, str);
    }

    public static BiometricPromptView[] values() {
        return (BiometricPromptView[]) $VALUES.clone();
    }
}
