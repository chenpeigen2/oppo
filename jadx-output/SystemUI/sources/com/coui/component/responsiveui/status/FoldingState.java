package com.coui.component.responsiveui.status;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class FoldingState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FoldingState[] $VALUES;
    public static final FoldingState FOLD;
    public static final FoldingState UNFOLD;
    public static final FoldingState UNKNOWN;

    static {
        FoldingState foldingState = new FoldingState("FOLD", 0);
        FOLD = foldingState;
        FoldingState foldingState2 = new FoldingState("UNFOLD", 1);
        UNFOLD = foldingState2;
        FoldingState foldingState3 = new FoldingState("UNKNOWN", 2);
        UNKNOWN = foldingState3;
        FoldingState[] foldingStateArr = {foldingState, foldingState2, foldingState3};
        $VALUES = foldingStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(foldingStateArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static FoldingState valueOf(String str) {
        return (FoldingState) Enum.valueOf(FoldingState.class, str);
    }

    public static FoldingState[] values() {
        return (FoldingState[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return name();
    }
}
