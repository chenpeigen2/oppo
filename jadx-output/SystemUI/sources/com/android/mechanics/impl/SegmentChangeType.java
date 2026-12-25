package com.android.mechanics.impl;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SegmentChangeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SegmentChangeType[] $VALUES;
    public static final SegmentChangeType Direction;
    public static final SegmentChangeType Same;
    public static final SegmentChangeType SameOppositeDirection;
    public static final SegmentChangeType Spec;
    public static final SegmentChangeType Traverse;

    static {
        SegmentChangeType segmentChangeType = new SegmentChangeType("Same", 0);
        Same = segmentChangeType;
        SegmentChangeType segmentChangeType2 = new SegmentChangeType("SameOppositeDirection", 1);
        SameOppositeDirection = segmentChangeType2;
        SegmentChangeType segmentChangeType3 = new SegmentChangeType("Direction", 2);
        Direction = segmentChangeType3;
        SegmentChangeType segmentChangeType4 = new SegmentChangeType("Traverse", 3);
        Traverse = segmentChangeType4;
        SegmentChangeType segmentChangeType5 = new SegmentChangeType("Spec", 4);
        Spec = segmentChangeType5;
        SegmentChangeType[] segmentChangeTypeArr = {segmentChangeType, segmentChangeType2, segmentChangeType3, segmentChangeType4, segmentChangeType5};
        $VALUES = segmentChangeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(segmentChangeTypeArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static SegmentChangeType valueOf(String str) {
        return (SegmentChangeType) Enum.valueOf(SegmentChangeType.class, str);
    }

    public static SegmentChangeType[] values() {
        return (SegmentChangeType[]) $VALUES.clone();
    }
}
