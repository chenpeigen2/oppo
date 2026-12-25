package com.android.wm.shell.splitscreen;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class CloseTaskResult {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CloseTaskResult[] $VALUES;
    public static final CloseTaskResult NOT_ACTIVE = new CloseTaskResult("NOT_ACTIVE", 0);
    public static final CloseTaskResult DIVIDER_FLINGING = new CloseTaskResult("DIVIDER_FLINGING", 1);
    public static final CloseTaskResult PENDING_DISMISS = new CloseTaskResult("PENDING_DISMISS", 2);
    public static final CloseTaskResult NO_TASK_INFO = new CloseTaskResult("NO_TASK_INFO", 3);
    public static final CloseTaskResult NO_STAGE = new CloseTaskResult("NO_STAGE", 4);
    public static final CloseTaskResult STAGE_POSITION_UNKNOWN = new CloseTaskResult("STAGE_POSITION_UNKNOWN", 5);
    public static final CloseTaskResult CLOSED_TASK_SPLIT_REMAINED = new CloseTaskResult("CLOSED_TASK_SPLIT_REMAINED", 6);
    public static final CloseTaskResult CLOSED_TASK_SPLIT_DISMISSED = new CloseTaskResult("CLOSED_TASK_SPLIT_DISMISSED", 7);

    private static final /* synthetic */ CloseTaskResult[] $values() {
        return new CloseTaskResult[]{NOT_ACTIVE, DIVIDER_FLINGING, PENDING_DISMISS, NO_TASK_INFO, NO_STAGE, STAGE_POSITION_UNKNOWN, CLOSED_TASK_SPLIT_REMAINED, CLOSED_TASK_SPLIT_DISMISSED};
    }

    static {
        CloseTaskResult[] closeTaskResultArr$values = $values();
        $VALUES = closeTaskResultArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(closeTaskResultArr$values);
    }

    private CloseTaskResult(String str, int i) {
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static CloseTaskResult valueOf(String str) {
        return (CloseTaskResult) Enum.valueOf(CloseTaskResult.class, str);
    }

    public static CloseTaskResult[] values() {
        return (CloseTaskResult[]) $VALUES.clone();
    }
}
