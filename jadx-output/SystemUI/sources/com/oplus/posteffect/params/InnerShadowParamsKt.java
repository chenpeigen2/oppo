package com.oplus.posteffect.params;

import android.graphics.RuntimeShader;
import com.oplus.posteffect.agsl.BlurDrawableShaderInnerShadowStringKt;
import com.oplus.posteffect.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class InnerShadowParamsKt {
    private static final String TAG = "InnerShadowParams";

    public static final void setInnerShadowUniform(RuntimeShader runtimeShader, InnerShadowParams innerShadowParams) {
        try {
            runtimeShader.setFloatUniform(BlurDrawableShaderInnerShadowStringKt.BLUR_DRAWABLE_SHADER_UNIFORM_INNER_SHADOW_ARRAY, new float[]{innerShadowParams.getShadowColor().red(), innerShadowParams.getShadowColor().green(), innerShadowParams.getShadowColor().blue(), innerShadowParams.getOffsetShadowMaxAlpha(), innerShadowParams.getOffsetShadowMinAlpha(), innerShadowParams.getNoOffsetShadowAlpha(), innerShadowParams.getOffsetShadowRange(), innerShadowParams.getOffsetShadowX(), innerShadowParams.getOffsetShadowY(), innerShadowParams.getOffsetShadowScaleX(), innerShadowParams.getOffsetShadowScaleY(), innerShadowParams.getOffsetShadowPow(), innerShadowParams.getOffsetShadowMix(), innerShadowParams.getNoOffsetShadowRange(), innerShadowParams.getNoOffsetShadowPow(), innerShadowParams.getNoOffsetShadowMix()});
        } catch (Throwable th) {
            Log.e(TAG, "setInnerShadowUniform fail. e=" + th);
        }
    }
}
