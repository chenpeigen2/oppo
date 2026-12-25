package com.oplus.posteffect.params;

import android.graphics.RuntimeShader;
import com.oplus.posteffect.agsl.BlurDrawableShaderOpticsStringKt;
import com.oplus.posteffect.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class OpticsParamsKt {
    private static final String TAG = "OpticsParams";

    public static final void setOpticsUniform(RuntimeShader runtimeShader, OpticsParams opticsParams) {
        try {
            runtimeShader.setFloatUniform(BlurDrawableShaderOpticsStringKt.BLUR_DRAWABLE_SHADER_UNIFORM_OPTICS_ARRAY, new float[]{opticsParams.getColor().red(), opticsParams.getColor().green(), opticsParams.getColor().blue(), opticsParams.getAlpha(), opticsParams.getOffsetX(), opticsParams.getOffsetY(), opticsParams.getScaleX(), opticsParams.getScaleY(), opticsParams.getWidth(), 0.0f, 0.0f, 0.0f});
        } catch (Throwable th) {
            Log.e(TAG, "setInnerShadowUniform fail. e=" + th);
        }
    }
}
