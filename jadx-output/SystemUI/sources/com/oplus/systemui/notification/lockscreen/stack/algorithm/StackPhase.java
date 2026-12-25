package com.oplus.systemui.notification.lockscreen.stack.algorithm;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class StackPhase {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StackPhase[] $VALUES;
    public static final StackPhase SINKING_STACK;
    public static final StackPhase TOP_STACK;

    static {
        StackPhase stackPhase = new StackPhase("TOP_STACK", 0);
        TOP_STACK = stackPhase;
        StackPhase stackPhase2 = new StackPhase("SINKING_STACK", 1);
        SINKING_STACK = stackPhase2;
        StackPhase[] stackPhaseArr = {stackPhase, stackPhase2};
        $VALUES = stackPhaseArr;
        $ENTRIES = EnumEntriesKt.enumEntries(stackPhaseArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static StackPhase valueOf(String str) {
        return (StackPhase) Enum.valueOf(StackPhase.class, str);
    }

    public static StackPhase[] values() {
        return (StackPhase[]) $VALUES.clone();
    }
}
