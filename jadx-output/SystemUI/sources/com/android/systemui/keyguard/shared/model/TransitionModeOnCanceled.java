package com.android.systemui.keyguard.shared.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class TransitionModeOnCanceled {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TransitionModeOnCanceled[] $VALUES;
    public static final TransitionModeOnCanceled LAST_VALUE;
    public static final TransitionModeOnCanceled RESET;
    public static final TransitionModeOnCanceled REVERSE;

    static {
        TransitionModeOnCanceled transitionModeOnCanceled = new TransitionModeOnCanceled("LAST_VALUE", 0);
        LAST_VALUE = transitionModeOnCanceled;
        TransitionModeOnCanceled transitionModeOnCanceled2 = new TransitionModeOnCanceled("RESET", 1);
        RESET = transitionModeOnCanceled2;
        TransitionModeOnCanceled transitionModeOnCanceled3 = new TransitionModeOnCanceled("REVERSE", 2);
        REVERSE = transitionModeOnCanceled3;
        TransitionModeOnCanceled[] transitionModeOnCanceledArr = {transitionModeOnCanceled, transitionModeOnCanceled2, transitionModeOnCanceled3};
        $VALUES = transitionModeOnCanceledArr;
        $ENTRIES = EnumEntriesKt.enumEntries(transitionModeOnCanceledArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static TransitionModeOnCanceled valueOf(String str) {
        return (TransitionModeOnCanceled) Enum.valueOf(TransitionModeOnCanceled.class, str);
    }

    public static TransitionModeOnCanceled[] values() {
        return (TransitionModeOnCanceled[]) $VALUES.clone();
    }
}
