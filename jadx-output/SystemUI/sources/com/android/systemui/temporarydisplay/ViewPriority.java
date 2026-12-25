package com.android.systemui.temporarydisplay;

import com.android.systemui.dump.DumpHandler;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ViewPriority {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ViewPriority[] $VALUES;
    public static final ViewPriority CRITICAL;
    public static final ViewPriority NORMAL;

    static {
        ViewPriority viewPriority = new ViewPriority(DumpHandler.PRIORITY_ARG_NORMAL, 0);
        NORMAL = viewPriority;
        ViewPriority viewPriority2 = new ViewPriority(DumpHandler.PRIORITY_ARG_CRITICAL, 1);
        CRITICAL = viewPriority2;
        ViewPriority[] viewPriorityArr = {viewPriority, viewPriority2};
        $VALUES = viewPriorityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(viewPriorityArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ViewPriority valueOf(String str) {
        return (ViewPriority) Enum.valueOf(ViewPriority.class, str);
    }

    public static ViewPriority[] values() {
        return (ViewPriority[]) $VALUES.clone();
    }
}
