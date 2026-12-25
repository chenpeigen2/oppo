package com.android.systemui.statusbar.phone;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class DragAnchors {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DragAnchors[] $VALUES;
    public static final DragAnchors End;
    public static final DragAnchors Start;
    private final float fraction;

    static {
        DragAnchors dragAnchors = new DragAnchors("Start", 0, 0.0f);
        Start = dragAnchors;
        DragAnchors dragAnchors2 = new DragAnchors("End", 1, 1.0f);
        End = dragAnchors2;
        DragAnchors[] dragAnchorsArr = {dragAnchors, dragAnchors2};
        $VALUES = dragAnchorsArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dragAnchorsArr);
    }

    public DragAnchors(String str, int i, float f) {
        this.fraction = f;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static DragAnchors valueOf(String str) {
        return (DragAnchors) Enum.valueOf(DragAnchors.class, str);
    }

    public static DragAnchors[] values() {
        return (DragAnchors[]) $VALUES.clone();
    }

    public final float getFraction() {
        return this.fraction;
    }
}
