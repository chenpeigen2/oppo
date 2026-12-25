package com.android.systemui.screencapture.record.largescreen.ui.compose;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class ButtonPlacement {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ButtonPlacement[] $VALUES;
    public static final ButtonPlacement Bottom;
    public static final ButtonPlacement Inside;
    public static final ButtonPlacement Left;
    public static final ButtonPlacement Right;
    public static final ButtonPlacement Top;

    static {
        ButtonPlacement buttonPlacement = new ButtonPlacement("Inside", 0);
        Inside = buttonPlacement;
        ButtonPlacement buttonPlacement2 = new ButtonPlacement("Top", 1);
        Top = buttonPlacement2;
        ButtonPlacement buttonPlacement3 = new ButtonPlacement("Bottom", 2);
        Bottom = buttonPlacement3;
        ButtonPlacement buttonPlacement4 = new ButtonPlacement("Left", 3);
        Left = buttonPlacement4;
        ButtonPlacement buttonPlacement5 = new ButtonPlacement("Right", 4);
        Right = buttonPlacement5;
        ButtonPlacement[] buttonPlacementArr = {buttonPlacement, buttonPlacement2, buttonPlacement3, buttonPlacement4, buttonPlacement5};
        $VALUES = buttonPlacementArr;
        $ENTRIES = EnumEntriesKt.enumEntries(buttonPlacementArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ButtonPlacement valueOf(String str) {
        return (ButtonPlacement) Enum.valueOf(ButtonPlacement.class, str);
    }

    public static ButtonPlacement[] values() {
        return (ButtonPlacement[]) $VALUES.clone();
    }
}
