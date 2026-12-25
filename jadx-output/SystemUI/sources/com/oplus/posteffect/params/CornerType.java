package com.oplus.posteffect.params;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class CornerType {
    public static final /* synthetic */ CornerType[] $VALUES;
    public static final CornerType CONIC;
    public static final CornerType FULL;
    public static final CornerType G2;
    public static final CornerType NONE;

    static {
        CornerType cornerType = new CornerType("NONE", 0);
        NONE = cornerType;
        CornerType cornerType2 = new CornerType("FULL", 1);
        FULL = cornerType2;
        CornerType cornerType3 = new CornerType("CONIC", 2);
        CONIC = cornerType3;
        CornerType cornerType4 = new CornerType("G2", 3);
        G2 = cornerType4;
        $VALUES = new CornerType[]{cornerType, cornerType2, cornerType3, cornerType4};
    }

    public static CornerType valueOf(String str) {
        return (CornerType) Enum.valueOf(CornerType.class, str);
    }

    public static CornerType[] values() {
        return (CornerType[]) $VALUES.clone();
    }
}
