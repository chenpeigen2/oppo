package com.oplus.keyguard.color;

import androidx.core.graphics.ColorUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class MixColorShaderConfig {
    public static final String CONFIG_FOR_BLEND_LAYERS = "BLEND_LAYERS";
    public static final String CONFIG_FOR_HIGHLIGHT_STROKE = "HIGHLIGHT_STROKE";
    public static final MixColorShaderConfig INSTANCE = new MixColorShaderConfig();
    private static final String MIX_COLOR_AREA_A = "A-Bright";
    private static final String MIX_COLOR_AREA_B = "B-Middle";
    private static final String MIX_COLOR_AREA_C = "C-Dark";
    private static final String TAG = "MixColorShaderConfig";

    public final Integer getBrightPanormicBottomColor(float f, boolean z, boolean z2) {
        if (z) {
            return Integer.valueOf(z2 ? ColorUtils.blendARGB(-2145773030, -1722131878, OplusKeyguardColorUtil.ensureGradient(f)) : ColorUtils.blendARGB(-2145773030, 1717197402, OplusKeyguardColorUtil.ensureGradient(f)));
        }
        return Integer.valueOf(z2 ? ColorUtils.blendARGB(-1088808422, 1717197402, OplusKeyguardColorUtil.ensureGradient(f)) : ColorUtils.blendARGB(-1088808422, -1722131878, OplusKeyguardColorUtil.ensureGradient(f)));
    }

    public final Integer getBrightPanormicTopColor(float f, boolean z, boolean z2) {
        if (z) {
            return Integer.valueOf(z2 ? ColorUtils.blendARGB(-2144128205, 1296319556, OplusKeyguardColorUtil.ensureGradient(f)) : ColorUtils.blendARGB(-2144128205, 1715749956, OplusKeyguardColorUtil.ensureGradient(f)));
        }
        return Integer.valueOf(z2 ? ColorUtils.blendARGB(1714631475, 1715749956, OplusKeyguardColorUtil.ensureGradient(f)) : ColorUtils.blendARGB(1714631475, 1296319556, OplusKeyguardColorUtil.ensureGradient(f)));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.oplus.keyguard.color.ShaderConfig getMixColorShaderConfig(int r19, float r20, int[] r21, com.oplus.keyguard.color.IMixColoringListener r22, android.graphics.Rect r23) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.keyguard.color.MixColorShaderConfig.getMixColorShaderConfig(int, float, int[], com.oplus.keyguard.color.IMixColoringListener, android.graphics.Rect):com.oplus.keyguard.color.ShaderConfig");
    }
}
