package com.android.systemui.keyguard.shared.quickaffordance;

import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyguardQuickAffordancePosition {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ KeyguardQuickAffordancePosition[] $VALUES;
    public static final KeyguardQuickAffordancePosition BOTTOM_END;
    public static final KeyguardQuickAffordancePosition BOTTOM_START;
    public static final Companion Companion;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
        public final KeyguardQuickAffordancePosition parseKeyguardQuickAffordancePosition(String str) {
            if (Intrinsics.areEqual(str, "bottom_start")) {
                return KeyguardQuickAffordancePosition.BOTTOM_START;
            }
            if (Intrinsics.areEqual(str, "bottom_end")) {
                return KeyguardQuickAffordancePosition.BOTTOM_END;
            }
            return null;
        }
    }

    static {
        KeyguardQuickAffordancePosition keyguardQuickAffordancePosition = new KeyguardQuickAffordancePosition("BOTTOM_START", 0);
        BOTTOM_START = keyguardQuickAffordancePosition;
        KeyguardQuickAffordancePosition keyguardQuickAffordancePosition2 = new KeyguardQuickAffordancePosition("BOTTOM_END", 1);
        BOTTOM_END = keyguardQuickAffordancePosition2;
        KeyguardQuickAffordancePosition[] keyguardQuickAffordancePositionArr = {keyguardQuickAffordancePosition, keyguardQuickAffordancePosition2};
        $VALUES = keyguardQuickAffordancePositionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(keyguardQuickAffordancePositionArr);
        Companion = new Companion();
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static KeyguardQuickAffordancePosition valueOf(String str) {
        return (KeyguardQuickAffordancePosition) Enum.valueOf(KeyguardQuickAffordancePosition.class, str);
    }

    public static KeyguardQuickAffordancePosition[] values() {
        return (KeyguardQuickAffordancePosition[]) $VALUES.clone();
    }

    public final String toSlotId() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return "bottom_start";
        }
        if (iOrdinal == 1) {
            return "bottom_end";
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }
}
