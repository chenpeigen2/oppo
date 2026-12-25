package com.oplus.posteffect.params;

import android.graphics.RuntimeShader;
import com.oplus.posteffect.agsl.BlurDrawableShaderStrokeStringKt;
import com.oplus.posteffect.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class GradientStrokeLineParamsKt {
    private static final String TAG = "GradientStrokeParams";

    public static final void setGradientStrokeLineUniform(RuntimeShader runtimeShader, GradientStrokeLineParams gradientStrokeLineParams) {
        try {
            runtimeShader.setFloatUniform(BlurDrawableShaderStrokeStringKt.BLUR_DRAWABLE_SHADER_UNIFORM_GRADIENT_STROKE_EDGE_ARRAY, new float[]{gradientStrokeLineParams.getStrokeLineColor().red(), gradientStrokeLineParams.getStrokeLineColor().green(), gradientStrokeLineParams.getStrokeLineColor().blue(), gradientStrokeLineParams.getStrokeLineVerticalNearSolid(), gradientStrokeLineParams.getStrokeLineVerticalNearFade() + gradientStrokeLineParams.getStrokeLineVerticalNearSolid(), gradientStrokeLineParams.getStrokeLineVerticalFarSolid(), gradientStrokeLineParams.getStrokeLineVerticalFarFade() + gradientStrokeLineParams.getStrokeLineVerticalFarSolid(), gradientStrokeLineParams.getStrokeLineAlphaNear(), gradientStrokeLineParams.getStrokeLineAlphaFar(), gradientStrokeLineParams.getStrokeLineTransverseNearSolid(), gradientStrokeLineParams.getStrokeLineTransverseNearFade() + gradientStrokeLineParams.getStrokeLineTransverseNearSolid(), gradientStrokeLineParams.getStrokeLineTransverseFarSolid(), gradientStrokeLineParams.getStrokeLineTransverseFarFade() + gradientStrokeLineParams.getStrokeLineTransverseFarSolid(), gradientStrokeLineParams.getRatio(), gradientStrokeLineParams.getStrokeLinePow(), gradientStrokeLineParams.getStrokeLineMix()});
        } catch (Throwable th) {
            Log.e(TAG, "setGradientStrokeLineUniform fail. e=" + th);
        }
    }
}
