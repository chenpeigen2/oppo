package com.coui.appcompat.shadowedge;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface IShadowEdgeEffect {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class EdgeStyle {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ EdgeStyle[] $VALUES;
        public static final EdgeStyle EDGE_STYLE_0;
        public static final EdgeStyle EDGE_STYLE_1;
        public static final EdgeStyle EDGE_STYLE_2;

        static {
            EdgeStyle edgeStyle = new EdgeStyle("EDGE_STYLE_0", 0);
            EDGE_STYLE_0 = edgeStyle;
            EdgeStyle edgeStyle2 = new EdgeStyle("EDGE_STYLE_1", 1);
            EDGE_STYLE_1 = edgeStyle2;
            EdgeStyle edgeStyle3 = new EdgeStyle("EDGE_STYLE_2", 2);
            EDGE_STYLE_2 = edgeStyle3;
            EdgeStyle[] edgeStyleArr = {edgeStyle, edgeStyle2, edgeStyle3};
            $VALUES = edgeStyleArr;
            $ENTRIES = EnumEntriesKt.enumEntries(edgeStyleArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static EdgeStyle valueOf(String str) {
            return (EdgeStyle) Enum.valueOf(EdgeStyle.class, str);
        }

        public static EdgeStyle[] values() {
            return (EdgeStyle[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ShadowStyle {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ShadowStyle[] $VALUES;
        public static final ShadowStyle SHADOW_STYLE_0;
        public static final ShadowStyle SHADOW_STYLE_1;
        public static final ShadowStyle SHADOW_STYLE_2;

        static {
            ShadowStyle shadowStyle = new ShadowStyle("SHADOW_STYLE_0", 0);
            SHADOW_STYLE_0 = shadowStyle;
            ShadowStyle shadowStyle2 = new ShadowStyle("SHADOW_STYLE_1", 1);
            SHADOW_STYLE_1 = shadowStyle2;
            ShadowStyle shadowStyle3 = new ShadowStyle("SHADOW_STYLE_2", 2);
            SHADOW_STYLE_2 = shadowStyle3;
            ShadowStyle[] shadowStyleArr = {shadowStyle, shadowStyle2, shadowStyle3};
            $VALUES = shadowStyleArr;
            $ENTRIES = EnumEntriesKt.enumEntries(shadowStyleArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static ShadowStyle valueOf(String str) {
            return (ShadowStyle) Enum.valueOf(ShadowStyle.class, str);
        }

        public static ShadowStyle[] values() {
            return (ShadowStyle[]) $VALUES.clone();
        }
    }

    IShadowEdgeEffect setAntiAliasing(float f);

    IShadowEdgeEffect setBusinessEdgeEnable(boolean z);

    IShadowEdgeEffect setBusinessShadowEnable(boolean z);

    IShadowEdgeEffect setCornerRadius(float f);

    IShadowEdgeEffect setCornerRadius(float f, float f2, float f3, float f4);

    IShadowEdgeEffect setCornerType(int i);

    IShadowEdgeEffect setDensity(float f);

    IShadowEdgeEffect setEdgeEnable(boolean z);

    IShadowEdgeEffect setEdgeSpec(GradientStrokeStyleSpec gradientStrokeStyleSpec);

    IShadowEdgeEffect setEdgeStyle(EdgeStyle edgeStyle);

    IShadowEdgeEffect setFadeAlpha(float f, float f2);

    IShadowEdgeEffect setFadeWidthScale(float f);

    IShadowEdgeEffect setIsDarkMode(boolean z);

    IShadowEdgeEffect setLineAlpha(float f);

    IShadowEdgeEffect setLineAngle(float f);

    IShadowEdgeEffect setLineWidth(float f);

    IShadowEdgeEffect setPosition(float f, float f2);

    IShadowEdgeEffect setResolution(float f, float f2);

    IShadowEdgeEffect setShadowEnable(boolean z);

    IShadowEdgeEffect setShadowSpec(InnerShadowStyleSpec innerShadowStyleSpec);

    IShadowEdgeEffect setShadowStyle(ShadowStyle shadowStyle);

    IShadowEdgeEffect setSize(float f, float f2);

    IShadowEdgeEffect setWeight(float f);
}
