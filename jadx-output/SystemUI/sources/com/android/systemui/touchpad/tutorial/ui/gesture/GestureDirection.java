package com.android.systemui.touchpad.tutorial.ui.gesture;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class GestureDirection {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GestureDirection[] $VALUES;
    public static final GestureDirection LEFT;
    public static final GestureDirection RIGHT;

    static {
        GestureDirection gestureDirection = new GestureDirection("LEFT", 0);
        LEFT = gestureDirection;
        GestureDirection gestureDirection2 = new GestureDirection("RIGHT", 1);
        RIGHT = gestureDirection2;
        GestureDirection[] gestureDirectionArr = {gestureDirection, gestureDirection2};
        $VALUES = gestureDirectionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(gestureDirectionArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static GestureDirection valueOf(String str) {
        return (GestureDirection) Enum.valueOf(GestureDirection.class, str);
    }

    public static GestureDirection[] values() {
        return (GestureDirection[]) $VALUES.clone();
    }
}
