package com.oplus.keyguard.color;

import java.util.Arrays;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ShaderConfig {
    private final Map<String, Object> colorSceneConfig;
    private final float[] scaleAndTranslations;
    private final StrokeConfig shaderHighlightStrokeConfig;
    private final ShaderLayersConfig shaderLayersConfig;
    public final int targetGradientColor;

    public ShaderConfig(ShaderLayersConfig shaderLayersConfig, int i, float[] fArr, StrokeConfig strokeConfig, Map<String, ? extends Object> map) {
        this.shaderLayersConfig = shaderLayersConfig;
        this.targetGradientColor = i;
        this.scaleAndTranslations = fArr;
        this.shaderHighlightStrokeConfig = strokeConfig;
        this.colorSceneConfig = map;
    }

    public final ShaderLayersConfig component1() {
        return this.shaderLayersConfig;
    }

    public final float[] component3() {
        return this.scaleAndTranslations;
    }

    public final StrokeConfig component4() {
        return this.shaderHighlightStrokeConfig;
    }

    public final Map<String, Object> component5() {
        return this.colorSceneConfig;
    }

    public final ShaderConfig copy(ShaderLayersConfig shaderLayersConfig, int i, float[] fArr, StrokeConfig strokeConfig, Map<String, ? extends Object> map) {
        return new ShaderConfig(shaderLayersConfig, i, fArr, strokeConfig, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!ShaderConfig.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        ShaderConfig shaderConfig = (ShaderConfig) obj;
        return this.targetGradientColor == shaderConfig.targetGradientColor && Intrinsics.areEqual(this.shaderLayersConfig, shaderConfig.shaderLayersConfig) && Arrays.equals(this.scaleAndTranslations, shaderConfig.scaleAndTranslations) && Intrinsics.areEqual(this.shaderHighlightStrokeConfig, shaderConfig.shaderHighlightStrokeConfig) && Intrinsics.areEqual(this.colorSceneConfig, shaderConfig.colorSceneConfig);
    }

    public final Map<String, Object> getColorSceneConfig() {
        return this.colorSceneConfig;
    }

    public final float[] getScaleAndTranslations() {
        return this.scaleAndTranslations;
    }

    public final StrokeConfig getShaderHighlightStrokeConfig() {
        return this.shaderHighlightStrokeConfig;
    }

    public final ShaderLayersConfig getShaderLayersConfig() {
        return this.shaderLayersConfig;
    }

    public final int getTargetGradientColor() {
        return this.targetGradientColor;
    }

    public final int hashCode() {
        this.shaderLayersConfig.hashCode();
        Arrays.hashCode(this.scaleAndTranslations);
        this.shaderHighlightStrokeConfig.hashCode();
        throw null;
    }

    public String toString() {
        return "ShaderConfig(shaderLayersConfig=" + this.shaderLayersConfig + ", targetGradientColor=" + this.targetGradientColor + ", scaleAndTranslations=" + Arrays.toString(this.scaleAndTranslations) + ", shaderHighlightStrokeConfig=" + this.shaderHighlightStrokeConfig + ", colorSceneConfig=" + this.colorSceneConfig + ")";
    }
}
