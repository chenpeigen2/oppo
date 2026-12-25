package com.oplus.keyguard.color;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface IMixColoringListener {
    float[] getScaleAndTranslations();

    StrokeConfig getShaderHighlightStrokeConfig();

    ShaderLayersConfig getShaderLayersConfig();

    int getTargetGradientColor();
}
