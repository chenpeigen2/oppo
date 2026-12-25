package com.oplus.posteffect.params;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class EdgeType {
    public static final /* synthetic */ EdgeType[] $VALUES;
    public static final EdgeType OVERLAY;

    static {
        EdgeType edgeType = new EdgeType("OVERLAY", 0);
        OVERLAY = edgeType;
        $VALUES = new EdgeType[]{edgeType, new EdgeType("PLUSLIGHTER", 1)};
    }

    public static EdgeType valueOf(String str) {
        return (EdgeType) Enum.valueOf(EdgeType.class, str);
    }

    public static EdgeType[] values() {
        return (EdgeType[]) $VALUES.clone();
    }
}
