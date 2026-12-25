package com.oplus.pantanal.seedling.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SeedlingCardSizeEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SeedlingCardSizeEnum[] $VALUES;
    public static final Companion Companion;
    private final String desc;
    private final int sizeCode;
    public static final SeedlingCardSizeEnum Unknown = new SeedlingCardSizeEnum("Unknown", 0, -1, "未知的，无效的卡片尺寸");
    public static final SeedlingCardSizeEnum TwoXTwo = new SeedlingCardSizeEnum("TwoXTwo", 1, 1, "2x2");
    public static final SeedlingCardSizeEnum TwoXFour = new SeedlingCardSizeEnum("TwoXFour", 2, 2, "2x4");
    public static final SeedlingCardSizeEnum FourXFour = new SeedlingCardSizeEnum("FourXFour", 3, 3, "4x4");
    public static final SeedlingCardSizeEnum OneXTwo = new SeedlingCardSizeEnum("OneXTwo", 4, 5, "1x2");
    public static final SeedlingCardSizeEnum WidgetOneXOne = new SeedlingCardSizeEnum("WidgetOneXOne", 5, 6, "widget_1x1");
    public static final SeedlingCardSizeEnum NXN = new SeedlingCardSizeEnum("NXN", 6, 1000, "自适应尺寸");

    private static final /* synthetic */ SeedlingCardSizeEnum[] $values() {
        return new SeedlingCardSizeEnum[]{Unknown, TwoXTwo, TwoXFour, FourXFour, OneXTwo, WidgetOneXOne, NXN};
    }

    static {
        SeedlingCardSizeEnum[] seedlingCardSizeEnumArr$values = $values();
        $VALUES = seedlingCardSizeEnumArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(seedlingCardSizeEnumArr$values);
        Companion = new Companion(null);
    }

    private SeedlingCardSizeEnum(String str, int i, int i2, String str2) {
        this.sizeCode = i2;
        this.desc = str2;
    }

    public static final SeedlingCardSizeEnum create(int i) {
        return Companion.create(i);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static SeedlingCardSizeEnum valueOf(String str) {
        return (SeedlingCardSizeEnum) Enum.valueOf(SeedlingCardSizeEnum.class, str);
    }

    public static SeedlingCardSizeEnum[] values() {
        return (SeedlingCardSizeEnum[]) $VALUES.clone();
    }

    public final String getDesc() {
        return this.desc;
    }

    public final int getSizeCode() {
        return this.sizeCode;
    }

    public final boolean isSupportSize() {
        return Unknown != this;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SeedlingCardSizeEnum create(int i) {
            SeedlingCardSizeEnum seedlingCardSizeEnum = SeedlingCardSizeEnum.TwoXTwo;
            if (i == seedlingCardSizeEnum.getSizeCode()) {
                return seedlingCardSizeEnum;
            }
            SeedlingCardSizeEnum seedlingCardSizeEnum2 = SeedlingCardSizeEnum.TwoXFour;
            if (i == seedlingCardSizeEnum2.getSizeCode()) {
                return seedlingCardSizeEnum2;
            }
            SeedlingCardSizeEnum seedlingCardSizeEnum3 = SeedlingCardSizeEnum.FourXFour;
            if (i == seedlingCardSizeEnum3.getSizeCode()) {
                return seedlingCardSizeEnum3;
            }
            SeedlingCardSizeEnum seedlingCardSizeEnum4 = SeedlingCardSizeEnum.OneXTwo;
            if (i == seedlingCardSizeEnum4.getSizeCode()) {
                return seedlingCardSizeEnum4;
            }
            SeedlingCardSizeEnum seedlingCardSizeEnum5 = SeedlingCardSizeEnum.WidgetOneXOne;
            if (i == seedlingCardSizeEnum5.getSizeCode()) {
                return seedlingCardSizeEnum5;
            }
            SeedlingCardSizeEnum seedlingCardSizeEnum6 = SeedlingCardSizeEnum.NXN;
            return i == seedlingCardSizeEnum6.getSizeCode() ? seedlingCardSizeEnum6 : SeedlingCardSizeEnum.Unknown;
        }

        private Companion() {
        }
    }
}
