package com.coui.appcompat.shadowedge;

import com.coui.appcompat.shadowedge.IShadowEdgeEffect;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class InnerShadowStylePresets {
    public static final InnerShadowStylePresets INSTANCE = new InnerShadowStylePresets();
    private static final InnerShadowStyleSpec SHADOW_STYLE_LIGHT_0 = new InnerShadowStyleSpec(new float[]{400.0f, 100.0f}, new float[]{1.0f, 1.0f, 1.0f}, new float[]{1.0f, 0.0f, 0.0f}, new float[]{0.0f, 20.0f}, new float[]{1.3f, 1.15f}, 120.0f, 4.0f, 0.9f, 20.0f, 4.0f, 0.7f);
    private static final InnerShadowStyleSpec SHADOW_STYLE_LIGHT_1 = new InnerShadowStyleSpec(new float[]{160.0f, 160.0f}, new float[]{1.0f, 1.0f, 1.0f}, new float[]{0.4f, 0.0f, 0.0f}, new float[]{0.0f, 20.0f}, new float[]{1.4f, 1.35f}, 140.0f, 4.0f, 0.9f, 20.0f, 4.0f, 0.7f);
    private static final InnerShadowStyleSpec SHADOW_STYLE_LIGHT_2 = new InnerShadowStyleSpec(new float[]{600.0f, 600.0f}, new float[]{1.0f, 1.0f, 1.0f}, new float[]{0.6f, 0.0f, 0.0f}, new float[]{0.0f, 10.0f}, new float[]{1.1f, 1.07f}, 86.0f, 4.0f, 0.7f, 1.0f, 1.0f, 0.0f);
    private static final InnerShadowStyleSpec SHADOW_STYLE_DARK_0 = new InnerShadowStyleSpec(new float[]{400.0f, 100.0f}, new float[]{1.0f, 1.0f, 1.0f}, new float[]{1.0f, 0.0f, 0.0f}, new float[]{0.0f, 20.0f}, new float[]{1.3f, 1.15f}, 120.0f, 4.0f, 0.9f, 20.0f, 4.0f, 0.7f);
    private static final InnerShadowStyleSpec SHADOW_STYLE_DARK_1 = new InnerShadowStyleSpec(new float[]{160.0f, 160.0f}, new float[]{1.0f, 1.0f, 1.0f}, new float[]{0.4f, 0.0f, 0.0f}, new float[]{0.0f, 20.0f}, new float[]{1.4f, 1.35f}, 140.0f, 4.0f, 0.9f, 20.0f, 4.0f, 0.7f);
    private static final InnerShadowStyleSpec SHADOW_STYLE_DARK_2 = new InnerShadowStyleSpec(new float[]{600.0f, 600.0f}, new float[]{1.0f, 1.0f, 1.0f}, new float[]{0.6f, 0.0f, 0.0f}, new float[]{0.0f, 10.0f}, new float[]{1.1f, 1.07f}, 86.0f, 4.0f, 0.7f, 1.0f, 1.0f, 0.0f);

    public final InnerShadowStyleSpec forShadowStyle(IShadowEdgeEffect.ShadowStyle shadowStyle, boolean z) {
        int iOrdinal = shadowStyle.ordinal();
        if (iOrdinal == 0) {
            return z ? SHADOW_STYLE_DARK_0 : SHADOW_STYLE_LIGHT_0;
        }
        if (iOrdinal == 1) {
            return z ? SHADOW_STYLE_DARK_1 : SHADOW_STYLE_LIGHT_1;
        }
        if (iOrdinal == 2) {
            return z ? SHADOW_STYLE_DARK_2 : SHADOW_STYLE_LIGHT_2;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public final InnerShadowStyleSpec getSHADOW_STYLE_DARK_0() {
        return SHADOW_STYLE_DARK_0;
    }

    public final InnerShadowStyleSpec getSHADOW_STYLE_DARK_1() {
        return SHADOW_STYLE_DARK_1;
    }

    public final InnerShadowStyleSpec getSHADOW_STYLE_DARK_2() {
        return SHADOW_STYLE_DARK_2;
    }

    public final InnerShadowStyleSpec getSHADOW_STYLE_LIGHT_0() {
        return SHADOW_STYLE_LIGHT_0;
    }

    public final InnerShadowStyleSpec getSHADOW_STYLE_LIGHT_1() {
        return SHADOW_STYLE_LIGHT_1;
    }

    public final InnerShadowStyleSpec getSHADOW_STYLE_LIGHT_2() {
        return SHADOW_STYLE_LIGHT_2;
    }
}
