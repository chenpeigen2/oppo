package com.oplus.systemui.separate;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class HeaderTyTrackingGesture {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HeaderTyTrackingGesture[] $VALUES;
    public static final HeaderTyTrackingGesture COLLAPSING;
    public static final HeaderTyTrackingGesture EXPANDING;
    public static final HeaderTyTrackingGesture IDLE;

    static {
        HeaderTyTrackingGesture headerTyTrackingGesture = new HeaderTyTrackingGesture("IDLE", 0);
        IDLE = headerTyTrackingGesture;
        HeaderTyTrackingGesture headerTyTrackingGesture2 = new HeaderTyTrackingGesture("COLLAPSING", 1);
        COLLAPSING = headerTyTrackingGesture2;
        HeaderTyTrackingGesture headerTyTrackingGesture3 = new HeaderTyTrackingGesture("EXPANDING", 2);
        EXPANDING = headerTyTrackingGesture3;
        HeaderTyTrackingGesture[] headerTyTrackingGestureArr = {headerTyTrackingGesture, headerTyTrackingGesture2, headerTyTrackingGesture3};
        $VALUES = headerTyTrackingGestureArr;
        $ENTRIES = EnumEntriesKt.enumEntries(headerTyTrackingGestureArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static HeaderTyTrackingGesture valueOf(String str) {
        return (HeaderTyTrackingGesture) Enum.valueOf(HeaderTyTrackingGesture.class, str);
    }

    public static HeaderTyTrackingGesture[] values() {
        return (HeaderTyTrackingGesture[]) $VALUES.clone();
    }
}
