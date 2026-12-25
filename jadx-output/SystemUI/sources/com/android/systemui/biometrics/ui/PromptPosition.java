package com.android.systemui.biometrics.ui;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PromptPosition {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PromptPosition[] $VALUES;
    public static final PromptPosition Bottom;
    public static final PromptPosition Center;
    public static final PromptPosition Left;
    public static final PromptPosition Right;
    public static final PromptPosition Top;

    static {
        PromptPosition promptPosition = new PromptPosition("Top", 0);
        Top = promptPosition;
        PromptPosition promptPosition2 = new PromptPosition("Bottom", 1);
        Bottom = promptPosition2;
        PromptPosition promptPosition3 = new PromptPosition("Left", 2);
        Left = promptPosition3;
        PromptPosition promptPosition4 = new PromptPosition("Right", 3);
        Right = promptPosition4;
        PromptPosition promptPosition5 = new PromptPosition("Center", 4);
        Center = promptPosition5;
        PromptPosition[] promptPositionArr = {promptPosition, promptPosition2, promptPosition3, promptPosition4, promptPosition5};
        $VALUES = promptPositionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(promptPositionArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static PromptPosition valueOf(String str) {
        return (PromptPosition) Enum.valueOf(PromptPosition.class, str);
    }

    public static PromptPosition[] values() {
        return (PromptPosition[]) $VALUES.clone();
    }
}
