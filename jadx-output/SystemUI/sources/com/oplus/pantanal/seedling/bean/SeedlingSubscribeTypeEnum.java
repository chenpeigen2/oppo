package com.oplus.pantanal.seedling.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SeedlingSubscribeTypeEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SeedlingSubscribeTypeEnum[] $VALUES;
    public static final Companion Companion;
    private final String desc;
    private final int typeCode;
    public static final SeedlingSubscribeTypeEnum Unknown = new SeedlingSubscribeTypeEnum("Unknown", 0, -1, "未知订阅");
    public static final SeedlingSubscribeTypeEnum User = new SeedlingSubscribeTypeEnum("User", 1, 1, "用户订阅");
    public static final SeedlingSubscribeTypeEnum Recommend = new SeedlingSubscribeTypeEnum("Recommend", 2, 2, "智慧大脑推荐");

    private static final /* synthetic */ SeedlingSubscribeTypeEnum[] $values() {
        return new SeedlingSubscribeTypeEnum[]{Unknown, User, Recommend};
    }

    static {
        SeedlingSubscribeTypeEnum[] seedlingSubscribeTypeEnumArr$values = $values();
        $VALUES = seedlingSubscribeTypeEnumArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(seedlingSubscribeTypeEnumArr$values);
        Companion = new Companion(null);
    }

    private SeedlingSubscribeTypeEnum(String str, int i, int i2, String str2) {
        this.typeCode = i2;
        this.desc = str2;
    }

    public static final SeedlingSubscribeTypeEnum create(int i) {
        return Companion.create(i);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static SeedlingSubscribeTypeEnum valueOf(String str) {
        return (SeedlingSubscribeTypeEnum) Enum.valueOf(SeedlingSubscribeTypeEnum.class, str);
    }

    public static SeedlingSubscribeTypeEnum[] values() {
        return (SeedlingSubscribeTypeEnum[]) $VALUES.clone();
    }

    public final String getDesc() {
        return this.desc;
    }

    public final int getTypeCode() {
        return this.typeCode;
    }

    public final boolean isSupportSubscribeType() {
        return Unknown != this;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SeedlingSubscribeTypeEnum create(int i) {
            SeedlingSubscribeTypeEnum seedlingSubscribeTypeEnum = SeedlingSubscribeTypeEnum.User;
            if (i == seedlingSubscribeTypeEnum.getTypeCode()) {
                return seedlingSubscribeTypeEnum;
            }
            SeedlingSubscribeTypeEnum seedlingSubscribeTypeEnum2 = SeedlingSubscribeTypeEnum.Recommend;
            return i == seedlingSubscribeTypeEnum2.getTypeCode() ? seedlingSubscribeTypeEnum2 : SeedlingSubscribeTypeEnum.Unknown;
        }

        private Companion() {
        }
    }
}
