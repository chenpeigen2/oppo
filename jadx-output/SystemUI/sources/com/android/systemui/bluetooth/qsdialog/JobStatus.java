package com.android.systemui.bluetooth.qsdialog;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class JobStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ JobStatus[] $VALUES;
    public static final JobStatus CANCELLED;
    public static final JobStatus FINISHED;

    static {
        JobStatus jobStatus = new JobStatus("FINISHED", 0);
        FINISHED = jobStatus;
        JobStatus jobStatus2 = new JobStatus("CANCELLED", 1);
        CANCELLED = jobStatus2;
        JobStatus[] jobStatusArr = {jobStatus, jobStatus2};
        $VALUES = jobStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(jobStatusArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static JobStatus valueOf(String str) {
        return (JobStatus) Enum.valueOf(JobStatus.class, str);
    }

    public static JobStatus[] values() {
        return (JobStatus[]) $VALUES.clone();
    }
}
