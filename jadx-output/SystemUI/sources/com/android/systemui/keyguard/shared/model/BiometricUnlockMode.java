package com.android.systemui.keyguard.shared.model;

import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class BiometricUnlockMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BiometricUnlockMode[] $VALUES;
    public static final Companion Companion;
    public static final BiometricUnlockMode DISMISS;
    public static final BiometricUnlockMode DISMISS_BOUNCER;
    public static final BiometricUnlockMode NONE;
    public static final BiometricUnlockMode NONE_UNLOCKED;
    public static final BiometricUnlockMode ONLY_WAKE;
    public static final BiometricUnlockMode ONLY_WAKE_UNLOCKED;
    public static final BiometricUnlockMode SHOW_BOUNCER;
    public static final BiometricUnlockMode WAKE_AND_DISMISS;
    public static final BiometricUnlockMode WAKE_AND_DISMISS_FROM_DREAM;
    public static final BiometricUnlockMode WAKE_AND_DISMISS_PULSING;
    private static final Set<BiometricUnlockMode> dismissesKeyguardModes;
    private static final Set<BiometricUnlockMode> wakeAndDismissModes;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final boolean dismissesKeyguard(BiometricUnlockMode biometricUnlockMode) {
            return BiometricUnlockMode.dismissesKeyguardModes.contains(biometricUnlockMode);
        }

        public final boolean isWakeAndDismiss(BiometricUnlockMode biometricUnlockMode) {
            return BiometricUnlockMode.wakeAndDismissModes.contains(biometricUnlockMode);
        }
    }

    static {
        BiometricUnlockMode biometricUnlockMode = new BiometricUnlockMode("NONE", 0);
        NONE = biometricUnlockMode;
        BiometricUnlockMode biometricUnlockMode2 = new BiometricUnlockMode("NONE_UNLOCKED", 1);
        NONE_UNLOCKED = biometricUnlockMode2;
        BiometricUnlockMode biometricUnlockMode3 = new BiometricUnlockMode("WAKE_AND_DISMISS", 2);
        WAKE_AND_DISMISS = biometricUnlockMode3;
        BiometricUnlockMode biometricUnlockMode4 = new BiometricUnlockMode("WAKE_AND_DISMISS_PULSING", 3);
        WAKE_AND_DISMISS_PULSING = biometricUnlockMode4;
        BiometricUnlockMode biometricUnlockMode5 = new BiometricUnlockMode("SHOW_BOUNCER", 4);
        SHOW_BOUNCER = biometricUnlockMode5;
        BiometricUnlockMode biometricUnlockMode6 = new BiometricUnlockMode("ONLY_WAKE", 5);
        ONLY_WAKE = biometricUnlockMode6;
        BiometricUnlockMode biometricUnlockMode7 = new BiometricUnlockMode("ONLY_WAKE_UNLOCKED", 6);
        ONLY_WAKE_UNLOCKED = biometricUnlockMode7;
        BiometricUnlockMode biometricUnlockMode8 = new BiometricUnlockMode("DISMISS", 7);
        DISMISS = biometricUnlockMode8;
        BiometricUnlockMode biometricUnlockMode9 = new BiometricUnlockMode("DISMISS_BOUNCER", 8);
        DISMISS_BOUNCER = biometricUnlockMode9;
        BiometricUnlockMode biometricUnlockMode10 = new BiometricUnlockMode("WAKE_AND_DISMISS_FROM_DREAM", 9);
        WAKE_AND_DISMISS_FROM_DREAM = biometricUnlockMode10;
        BiometricUnlockMode[] biometricUnlockModeArr = {biometricUnlockMode, biometricUnlockMode2, biometricUnlockMode3, biometricUnlockMode4, biometricUnlockMode5, biometricUnlockMode6, biometricUnlockMode7, biometricUnlockMode8, biometricUnlockMode9, biometricUnlockMode10};
        $VALUES = biometricUnlockModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(biometricUnlockModeArr);
        Companion = new Companion();
        wakeAndDismissModes = SetsKt__SetsKt.setOf((Object[]) new BiometricUnlockMode[]{biometricUnlockMode3, biometricUnlockMode10, biometricUnlockMode4});
        dismissesKeyguardModes = SetsKt__SetsKt.setOf((Object[]) new BiometricUnlockMode[]{biometricUnlockMode3, biometricUnlockMode4, biometricUnlockMode8, biometricUnlockMode10, biometricUnlockMode9});
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static BiometricUnlockMode valueOf(String str) {
        return (BiometricUnlockMode) Enum.valueOf(BiometricUnlockMode.class, str);
    }

    public static BiometricUnlockMode[] values() {
        return (BiometricUnlockMode[]) $VALUES.clone();
    }
}
