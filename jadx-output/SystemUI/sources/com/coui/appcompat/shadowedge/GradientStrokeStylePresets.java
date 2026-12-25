package com.coui.appcompat.shadowedge;

import com.coui.appcompat.shadowedge.IShadowEdgeEffect;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class GradientStrokeStylePresets {
    public static final GradientStrokeStylePresets INSTANCE = new GradientStrokeStylePresets();
    private static final GradientStrokeStyleSpec EDGE_STYLE_LIGHT_0 = new GradientStrokeStyleSpec(new float[]{400.0f, 100.0f}, new float[]{1.0f, 1.0f, 1.0f}, new float[]{2.0f, 6.0f}, new float[]{2.0f, 3.0f}, new float[]{0.7f, 1.0f}, new float[]{0.2f, 0.4f, 0.15f, 0.35f}, 0.0f, 4.0f, 0.8f);
    private static final GradientStrokeStyleSpec EDGE_STYLE_LIGHT_1 = new GradientStrokeStyleSpec(new float[]{160.0f, 160.0f}, new float[]{1.0f, 1.0f, 1.0f}, new float[]{2.0f, 6.0f}, new float[]{2.0f, 3.0f}, new float[]{0.7f, 1.0f}, new float[]{0.06f, 0.4f, 0.01f, 0.28f}, 0.0f, 4.0f, 0.8f);
    private static final GradientStrokeStyleSpec EDGE_STYLE_LIGHT_2 = new GradientStrokeStyleSpec(new float[]{600.0f, 200.0f}, new float[]{1.0f, 1.0f, 1.0f}, new float[]{2.0f, 8.0f}, new float[]{2.0f, 2.0f}, new float[]{0.7f, 0.6f}, new float[]{0.18f, 0.35f, 0.25f, 0.25f}, 0.0f, 4.0f, 0.8f);
    private static final GradientStrokeStyleSpec EDGE_STYLE_DARK_0 = new GradientStrokeStyleSpec(new float[]{400.0f, 100.0f}, new float[]{1.0f, 1.0f, 1.0f}, new float[]{2.0f, 6.0f}, new float[]{2.0f, 3.0f}, new float[]{0.7f, 1.0f}, new float[]{0.2f, 0.4f, 0.15f, 0.35f}, 0.0f, 4.0f, 0.8f);
    private static final GradientStrokeStyleSpec EDGE_STYLE_DARK_1 = new GradientStrokeStyleSpec(new float[]{160.0f, 160.0f}, new float[]{1.0f, 1.0f, 1.0f}, new float[]{2.0f, 6.0f}, new float[]{2.0f, 3.0f}, new float[]{0.7f, 1.0f}, new float[]{0.06f, 0.4f, 0.01f, 0.28f}, 0.0f, 4.0f, 0.8f);
    private static final GradientStrokeStyleSpec EDGE_STYLE_DARK_2 = new GradientStrokeStyleSpec(new float[]{600.0f, 200.0f}, new float[]{1.0f, 1.0f, 1.0f}, new float[]{2.0f, 8.0f}, new float[]{2.0f, 2.0f}, new float[]{0.7f, 0.6f}, new float[]{0.18f, 0.35f, 0.25f, 0.25f}, 0.0f, 4.0f, 0.8f);

    public final GradientStrokeStyleSpec forEdgeStyle(IShadowEdgeEffect.EdgeStyle edgeStyle, boolean z) {
        int iOrdinal = edgeStyle.ordinal();
        if (iOrdinal == 0) {
            return z ? EDGE_STYLE_DARK_0 : EDGE_STYLE_LIGHT_0;
        }
        if (iOrdinal == 1) {
            return z ? EDGE_STYLE_DARK_1 : EDGE_STYLE_LIGHT_1;
        }
        if (iOrdinal == 2) {
            return z ? EDGE_STYLE_DARK_2 : EDGE_STYLE_LIGHT_2;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public final GradientStrokeStyleSpec getEDGE_STYLE_DARK_0() {
        return EDGE_STYLE_DARK_0;
    }

    public final GradientStrokeStyleSpec getEDGE_STYLE_DARK_1() {
        return EDGE_STYLE_DARK_1;
    }

    public final GradientStrokeStyleSpec getEDGE_STYLE_DARK_2() {
        return EDGE_STYLE_DARK_2;
    }

    public final GradientStrokeStyleSpec getEDGE_STYLE_LIGHT_0() {
        return EDGE_STYLE_LIGHT_0;
    }

    public final GradientStrokeStyleSpec getEDGE_STYLE_LIGHT_1() {
        return EDGE_STYLE_LIGHT_1;
    }

    public final GradientStrokeStyleSpec getEDGE_STYLE_LIGHT_2() {
        return EDGE_STYLE_LIGHT_2;
    }
}
