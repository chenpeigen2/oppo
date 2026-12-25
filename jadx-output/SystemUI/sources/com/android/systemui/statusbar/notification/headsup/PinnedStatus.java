package com.android.systemui.statusbar.notification.headsup;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PinnedStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PinnedStatus[] $VALUES;
    public static final PinnedStatus NotPinned;
    public static final PinnedStatus PinnedBySystem;
    public static final PinnedStatus PinnedByUser;
    private final boolean isPinned;

    static {
        PinnedStatus pinnedStatus = new PinnedStatus("NotPinned", 0, false);
        NotPinned = pinnedStatus;
        PinnedStatus pinnedStatus2 = new PinnedStatus("PinnedBySystem", 1, true);
        PinnedBySystem = pinnedStatus2;
        PinnedStatus pinnedStatus3 = new PinnedStatus("PinnedByUser", 2, true);
        PinnedByUser = pinnedStatus3;
        PinnedStatus[] pinnedStatusArr = {pinnedStatus, pinnedStatus2, pinnedStatus3};
        $VALUES = pinnedStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pinnedStatusArr);
    }

    public PinnedStatus(String str, int i, boolean z) {
        this.isPinned = z;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static PinnedStatus valueOf(String str) {
        return (PinnedStatus) Enum.valueOf(PinnedStatus.class, str);
    }

    public static PinnedStatus[] values() {
        return (PinnedStatus[]) $VALUES.clone();
    }

    public final boolean isPinned() {
        return this.isPinned;
    }
}
