package com.oplus.materialsdk.uxcolor.color;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class MaterialStyle {
    public static final /* synthetic */ MaterialStyle[] $VALUES;
    public static final MaterialStyle CONTENT;

    static {
        MaterialStyle materialStyle = new MaterialStyle("CONTENT", 0);
        CONTENT = materialStyle;
        $VALUES = new MaterialStyle[]{materialStyle, new MaterialStyle("EXPRESSIVE", 1), new MaterialStyle("FIDELITY", 2), new MaterialStyle("FRUIT_SALAD", 3), new MaterialStyle("MONOCHROME", 4), new MaterialStyle("NEUTRAL", 5), new MaterialStyle("RAINBOW", 6), new MaterialStyle("TONAL_SPOT", 7), new MaterialStyle("VIBRANT", 8)};
    }

    public static MaterialStyle valueOf(String str) {
        return (MaterialStyle) Enum.valueOf(MaterialStyle.class, str);
    }

    public static MaterialStyle[] values() {
        return (MaterialStyle[]) $VALUES.clone();
    }
}
