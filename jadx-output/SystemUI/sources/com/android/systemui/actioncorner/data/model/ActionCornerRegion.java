package com.android.systemui.actioncorner.data.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ActionCornerRegion {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ActionCornerRegion[] $VALUES;
    public static final ActionCornerRegion BOTTOM_LEFT;
    public static final ActionCornerRegion BOTTOM_RIGHT;
    public static final ActionCornerRegion TOP_LEFT;
    public static final ActionCornerRegion TOP_RIGHT;

    static {
        ActionCornerRegion actionCornerRegion = new ActionCornerRegion("TOP_LEFT", 0);
        TOP_LEFT = actionCornerRegion;
        ActionCornerRegion actionCornerRegion2 = new ActionCornerRegion("TOP_RIGHT", 1);
        TOP_RIGHT = actionCornerRegion2;
        ActionCornerRegion actionCornerRegion3 = new ActionCornerRegion("BOTTOM_LEFT", 2);
        BOTTOM_LEFT = actionCornerRegion3;
        ActionCornerRegion actionCornerRegion4 = new ActionCornerRegion("BOTTOM_RIGHT", 3);
        BOTTOM_RIGHT = actionCornerRegion4;
        ActionCornerRegion[] actionCornerRegionArr = {actionCornerRegion, actionCornerRegion2, actionCornerRegion3, actionCornerRegion4};
        $VALUES = actionCornerRegionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(actionCornerRegionArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ActionCornerRegion valueOf(String str) {
        return (ActionCornerRegion) Enum.valueOf(ActionCornerRegion.class, str);
    }

    public static ActionCornerRegion[] values() {
        return (ActionCornerRegion[]) $VALUES.clone();
    }
}
