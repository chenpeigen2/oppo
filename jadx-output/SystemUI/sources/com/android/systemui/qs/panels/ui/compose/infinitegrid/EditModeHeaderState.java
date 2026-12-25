package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class EditModeHeaderState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EditModeHeaderState[] $VALUES;
    public static final EditModeHeaderState Idle;
    public static final EditModeHeaderState Place;

    static {
        EditModeHeaderState editModeHeaderState = new EditModeHeaderState("Place", 0);
        Place = editModeHeaderState;
        EditModeHeaderState editModeHeaderState2 = new EditModeHeaderState("Idle", 1);
        Idle = editModeHeaderState2;
        EditModeHeaderState[] editModeHeaderStateArr = {editModeHeaderState, editModeHeaderState2};
        $VALUES = editModeHeaderStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(editModeHeaderStateArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static EditModeHeaderState valueOf(String str) {
        return (EditModeHeaderState) Enum.valueOf(EditModeHeaderState.class, str);
    }

    public static EditModeHeaderState[] values() {
        return (EditModeHeaderState[]) $VALUES.clone();
    }
}
