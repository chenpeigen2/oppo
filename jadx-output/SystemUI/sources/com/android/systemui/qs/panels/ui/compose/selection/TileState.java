package com.android.systemui.qs.panels.ui.compose.selection;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TileState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TileState[] $VALUES;
    public static final TileState GreyedOut;
    public static final TileState New;
    public static final TileState None;
    public static final TileState Placeable;
    public static final TileState Removable;
    public static final TileState Selected;

    static {
        TileState tileState = new TileState("New", 0);
        New = tileState;
        TileState tileState2 = new TileState("None", 1);
        None = tileState2;
        TileState tileState3 = new TileState("Removable", 2);
        Removable = tileState3;
        TileState tileState4 = new TileState("Selected", 3);
        Selected = tileState4;
        TileState tileState5 = new TileState("Placeable", 4);
        Placeable = tileState5;
        TileState tileState6 = new TileState("GreyedOut", 5);
        GreyedOut = tileState6;
        TileState[] tileStateArr = {tileState, tileState2, tileState3, tileState4, tileState5, tileState6};
        $VALUES = tileStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tileStateArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static TileState valueOf(String str) {
        return (TileState) Enum.valueOf(TileState.class, str);
    }

    public static TileState[] values() {
        return (TileState[]) $VALUES.clone();
    }
}
