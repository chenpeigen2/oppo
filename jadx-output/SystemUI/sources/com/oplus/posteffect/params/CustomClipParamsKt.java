package com.oplus.posteffect.params;

import android.graphics.RuntimeShader;
import com.oplus.posteffect.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class CustomClipParamsKt {
    public static final String ENABLE_CLIP_SHAPE = "enable_clip_shape";
    public static final String ENABLE_CLIP_SHAPE_STRING_HEAD_UNIFORMS = "\nuniform int enable_clip_shape;\n\n";
    private static final String TAG = "CustomClipParams";

    public static final void setCustomClipUniform(RuntimeShader runtimeShader, CustomClip customClip) {
        if (customClip != null) {
            if ((customClip.isValid() ? customClip : null) != null) {
                try {
                    if (Log.DEBUG) {
                        Log.d(TAG, "setCustomClipUniform:" + customClip);
                    }
                    runtimeShader.setIntUniform(ENABLE_CLIP_SHAPE, customClip.getClipShaderParams().getEnableClipShape() ? 1 : 0);
                    runtimeShader.setFloatUniform(customClip.getClipShaderParams().getShaderParamName(), customClip.getClipShaderParams().getParamsArray());
                } catch (Throwable th) {
                    Log.e(TAG, "setCustomClipUniform fail params:" + customClip + ". e=" + th);
                }
            }
        }
    }
}
