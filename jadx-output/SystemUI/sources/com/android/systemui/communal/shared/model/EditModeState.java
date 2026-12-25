package com.android.systemui.communal.shared.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class EditModeState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EditModeState[] $VALUES;
    public static final EditModeState CREATED;
    public static final EditModeState READY_TO_SHOW;
    public static final EditModeState SHOWING;
    public static final EditModeState STARTING;
    private final int value;

    static {
        EditModeState editModeState = new EditModeState("STARTING", 0, 0);
        STARTING = editModeState;
        EditModeState editModeState2 = new EditModeState("CREATED", 1, 1);
        CREATED = editModeState2;
        EditModeState editModeState3 = new EditModeState("READY_TO_SHOW", 2, 2);
        READY_TO_SHOW = editModeState3;
        EditModeState editModeState4 = new EditModeState("SHOWING", 3, 3);
        SHOWING = editModeState4;
        EditModeState[] editModeStateArr = {editModeState, editModeState2, editModeState3, editModeState4};
        $VALUES = editModeStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(editModeStateArr);
    }

    public EditModeState(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static EditModeState valueOf(String str) {
        return (EditModeState) Enum.valueOf(EditModeState.class, str);
    }

    public static EditModeState[] values() {
        return (EditModeState[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
