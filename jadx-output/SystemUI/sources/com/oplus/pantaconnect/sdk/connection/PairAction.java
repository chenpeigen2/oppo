package com.oplus.pantaconnect.sdk.connection;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PairAction {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PairAction[] $VALUES;
    public static final PairAction ACCEPT = new PairAction("ACCEPT", 0);
    public static final PairAction REJECT = new PairAction("REJECT", 1);
    public static final PairAction PIN_AUTH = new PairAction("PIN_AUTH", 2);
    public static final PairAction CUSTOMIZE_AUTH = new PairAction("CUSTOMIZE_AUTH", 3);

    private static final /* synthetic */ PairAction[] $values() {
        return new PairAction[]{ACCEPT, REJECT, PIN_AUTH, CUSTOMIZE_AUTH};
    }

    static {
        PairAction[] pairActionArr$values = $values();
        $VALUES = pairActionArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(pairActionArr$values);
    }

    private PairAction(String str, int i) {
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static PairAction valueOf(String str) {
        return (PairAction) Enum.valueOf(PairAction.class, str);
    }

    public static PairAction[] values() {
        return (PairAction[]) $VALUES.clone();
    }
}
