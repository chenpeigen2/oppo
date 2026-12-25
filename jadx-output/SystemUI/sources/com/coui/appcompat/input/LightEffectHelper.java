package com.coui.appcompat.input;

import android.graphics.Matrix;
import android.graphics.RadialGradient;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class LightEffectHelper {
    public LightEffectHelperCallback mCallback;
    public float mInnerLightAlpha;
    public COUISpringAnimation mInnerLightAnimator;
    public float mInnerLightRadius;
    public RadialGradient mInnerLightShader;
    public float mOuterLightAlpha;
    public COUISpringAnimation mOuterLightAnimator;
    public float mOuterLightRadiusEnd;
    public float mOuterLightRadiusStart;
    public RadialGradient mOuterLightShader;
    public Matrix mRadialMatrix;
    public COUILockScreenPwdInputLayout mTargetView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface LightEffectHelperCallback {
    }

    public void setCallback(LightEffectHelperCallback lightEffectHelperCallback) {
        this.mCallback = lightEffectHelperCallback;
    }
}
