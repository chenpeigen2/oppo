package com.android.wm.shell.compatui.api.events;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class CompatUIExecutionContext {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CompatUIExecutionContext[] $VALUES;
    public static final CompatUIExecutionContext MAIN_THREAD = new CompatUIExecutionContext("MAIN_THREAD", 0);
    public static final CompatUIExecutionContext BACKGROUND = new CompatUIExecutionContext("BACKGROUND", 1);

    private static final /* synthetic */ CompatUIExecutionContext[] $values() {
        return new CompatUIExecutionContext[]{MAIN_THREAD, BACKGROUND};
    }

    static {
        CompatUIExecutionContext[] compatUIExecutionContextArr$values = $values();
        $VALUES = compatUIExecutionContextArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(compatUIExecutionContextArr$values);
    }

    private CompatUIExecutionContext(String str, int i) {
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static CompatUIExecutionContext valueOf(String str) {
        return (CompatUIExecutionContext) Enum.valueOf(CompatUIExecutionContext.class, str);
    }

    public static CompatUIExecutionContext[] values() {
        return (CompatUIExecutionContext[]) $VALUES.clone();
    }
}
