package com.android.systemui.lowlight.shared.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ScreenState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ScreenState[] $VALUES;
    public static final ScreenState OFF;

    static {
        ScreenState screenState = new ScreenState("ON", 0);
        ScreenState screenState2 = new ScreenState("DOZE", 1);
        ScreenState screenState3 = new ScreenState("OFF", 2);
        OFF = screenState3;
        ScreenState[] screenStateArr = {screenState, screenState2, screenState3};
        $VALUES = screenStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(screenStateArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ScreenState valueOf(String str) {
        return (ScreenState) Enum.valueOf(ScreenState.class, str);
    }

    public static ScreenState[] values() {
        return (ScreenState[]) $VALUES.clone();
    }
}
