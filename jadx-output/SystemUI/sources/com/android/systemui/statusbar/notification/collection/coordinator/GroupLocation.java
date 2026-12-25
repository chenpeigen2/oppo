package com.android.systemui.statusbar.notification.collection.coordinator;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class GroupLocation {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GroupLocation[] $VALUES;
    public static final GroupLocation Bundle;
    public static final GroupLocation Child;
    public static final GroupLocation Detached;
    public static final GroupLocation Isolated;
    public static final GroupLocation Summary;

    static {
        GroupLocation groupLocation = new GroupLocation("Detached", 0);
        Detached = groupLocation;
        GroupLocation groupLocation2 = new GroupLocation("Isolated", 1);
        Isolated = groupLocation2;
        GroupLocation groupLocation3 = new GroupLocation("Summary", 2);
        Summary = groupLocation3;
        GroupLocation groupLocation4 = new GroupLocation("Child", 3);
        Child = groupLocation4;
        GroupLocation groupLocation5 = new GroupLocation("Bundle", 4);
        Bundle = groupLocation5;
        GroupLocation[] groupLocationArr = {groupLocation, groupLocation2, groupLocation3, groupLocation4, groupLocation5};
        $VALUES = groupLocationArr;
        $ENTRIES = EnumEntriesKt.enumEntries(groupLocationArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static GroupLocation valueOf(String str) {
        return (GroupLocation) Enum.valueOf(GroupLocation.class, str);
    }

    public static GroupLocation[] values() {
        return (GroupLocation[]) $VALUES.clone();
    }
}
