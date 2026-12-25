package com.oplus.keyguard.config;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class LegacyClockType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LegacyClockType[] $VALUES;
    private final int type;
    public static final LegacyClockType MAGAZINE = new LegacyClockType("MAGAZINE", 0, 0);
    public static final LegacyClockType GRAFFITI = new LegacyClockType("GRAFFITI", 1, 1);

    private static final /* synthetic */ LegacyClockType[] $values() {
        return new LegacyClockType[]{MAGAZINE, GRAFFITI};
    }

    static {
        LegacyClockType[] legacyClockTypeArr$values = $values();
        $VALUES = legacyClockTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(legacyClockTypeArr$values);
    }

    private LegacyClockType(String str, int i, int i2) {
        this.type = i2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static LegacyClockType valueOf(String str) {
        return (LegacyClockType) Enum.valueOf(LegacyClockType.class, str);
    }

    public static LegacyClockType[] values() {
        return (LegacyClockType[]) $VALUES.clone();
    }

    public final int getType() {
        return this.type;
    }
}
