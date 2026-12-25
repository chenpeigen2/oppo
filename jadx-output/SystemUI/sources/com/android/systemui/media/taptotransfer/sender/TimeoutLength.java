package com.android.systemui.media.taptotransfer.sender;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TimeoutLength {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TimeoutLength[] $VALUES;
    public static final TimeoutLength DEFAULT;
    public static final TimeoutLength LONG;

    static {
        TimeoutLength timeoutLength = new TimeoutLength("DEFAULT", 0);
        DEFAULT = timeoutLength;
        TimeoutLength timeoutLength2 = new TimeoutLength("LONG", 1);
        LONG = timeoutLength2;
        TimeoutLength[] timeoutLengthArr = {timeoutLength, timeoutLength2};
        $VALUES = timeoutLengthArr;
        $ENTRIES = EnumEntriesKt.enumEntries(timeoutLengthArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static TimeoutLength valueOf(String str) {
        return (TimeoutLength) Enum.valueOf(TimeoutLength.class, str);
    }

    public static TimeoutLength[] values() {
        return (TimeoutLength[]) $VALUES.clone();
    }
}
