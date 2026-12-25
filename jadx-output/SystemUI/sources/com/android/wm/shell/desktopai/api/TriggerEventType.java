package com.android.wm.shell.desktopai.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TriggerEventType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TriggerEventType[] $VALUES;
    public static final TriggerEventType HOTKEY = new TriggerEventType("HOTKEY", 0);
    public static final TriggerEventType SYSTEM = new TriggerEventType("SYSTEM", 1);

    private static final /* synthetic */ TriggerEventType[] $values() {
        return new TriggerEventType[]{HOTKEY, SYSTEM};
    }

    static {
        TriggerEventType[] triggerEventTypeArr$values = $values();
        $VALUES = triggerEventTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(triggerEventTypeArr$values);
    }

    private TriggerEventType(String str, int i) {
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static TriggerEventType valueOf(String str) {
        return (TriggerEventType) Enum.valueOf(TriggerEventType.class, str);
    }

    public static TriggerEventType[] values() {
        return (TriggerEventType[]) $VALUES.clone();
    }
}
