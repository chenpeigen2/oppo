package com.oplus.pantanal.seedling.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SeedlingIntentFlagEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SeedlingIntentFlagEnum[] $VALUES;
    private final String desc;
    private final int flag;
    public static final SeedlingIntentFlagEnum START = new SeedlingIntentFlagEnum("START", 0, 1, "开始");
    public static final SeedlingIntentFlagEnum END = new SeedlingIntentFlagEnum("END", 1, 2, "结束");

    private static final /* synthetic */ SeedlingIntentFlagEnum[] $values() {
        return new SeedlingIntentFlagEnum[]{START, END};
    }

    static {
        SeedlingIntentFlagEnum[] seedlingIntentFlagEnumArr$values = $values();
        $VALUES = seedlingIntentFlagEnumArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(seedlingIntentFlagEnumArr$values);
    }

    private SeedlingIntentFlagEnum(String str, int i, int i2, String str2) {
        this.flag = i2;
        this.desc = str2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static SeedlingIntentFlagEnum valueOf(String str) {
        return (SeedlingIntentFlagEnum) Enum.valueOf(SeedlingIntentFlagEnum.class, str);
    }

    public static SeedlingIntentFlagEnum[] values() {
        return (SeedlingIntentFlagEnum[]) $VALUES.clone();
    }

    public final String getDesc() {
        return this.desc;
    }

    public final int getFlag() {
        return this.flag;
    }
}
