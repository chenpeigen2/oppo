package com.coui.appcompat.passworddial.gesture;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class TouchArea {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TouchArea[] $VALUES;
    public static final TouchArea CENTER;
    public static final TouchArea LEFT;
    public static final TouchArea RIGHT;

    static {
        TouchArea touchArea = new TouchArea("LEFT", 0);
        LEFT = touchArea;
        TouchArea touchArea2 = new TouchArea("CENTER", 1);
        CENTER = touchArea2;
        TouchArea touchArea3 = new TouchArea("RIGHT", 2);
        RIGHT = touchArea3;
        TouchArea[] touchAreaArr = {touchArea, touchArea2, touchArea3};
        $VALUES = touchAreaArr;
        $ENTRIES = EnumEntriesKt.enumEntries(touchAreaArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static TouchArea valueOf(String str) {
        return (TouchArea) Enum.valueOf(TouchArea.class, str);
    }

    public static TouchArea[] values() {
        return (TouchArea[]) $VALUES.clone();
    }
}
