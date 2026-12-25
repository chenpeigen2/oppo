package com.coui.appcompat.animation.touchanimation.param;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DragDirection {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DragDirection[] $VALUES;
    public static final DragDirection X;
    public static final DragDirection XY;
    public static final DragDirection Y;

    static {
        DragDirection dragDirection = new DragDirection("X", 0);
        X = dragDirection;
        DragDirection dragDirection2 = new DragDirection("Y", 1);
        Y = dragDirection2;
        DragDirection dragDirection3 = new DragDirection("XY", 2);
        XY = dragDirection3;
        DragDirection[] dragDirectionArr = {dragDirection, dragDirection2, dragDirection3};
        $VALUES = dragDirectionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dragDirectionArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static DragDirection valueOf(String str) {
        return (DragDirection) Enum.valueOf(DragDirection.class, str);
    }

    public static DragDirection[] values() {
        return (DragDirection[]) $VALUES.clone();
    }
}
