package com.coui.appcompat.lockview;

import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.view.View;
import androidx.dynamicanimation.animation.FloatValueHolder;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
class LightEffectHelper {
    private static final float APPEAR_SPRING_RESPONSE = 0.3f;
    private static final float DEFAULT_ALPHA_VALUE = 255.0f;
    private static final float DEFAULT_DELAY_PERCENT = 0.6f;
    private static final float DEFAULT_SPRING_RESPONSE = 0.3f;
    private static final float DISAPPEAR_SPRING_RESPONSE = 0.6f;
    private LightEffectHelperCallback mCallback;
    private float mInnerLightAlpha;
    private COUISpringAnimation mInnerLightAnimator;
    private float mInnerLightRadius;
    private RadialGradient mInnerLightShader;
    private float mOuterLightAlpha;
    private COUISpringAnimation mOuterLightAnimator;
    private float mOuterLightRadiusEnd;
    private float mOuterLightRadiusStart;
    private RadialGradient mOuterLightShader;
    private final Matrix mRadialMatrix;
    private final View mTargetView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface LightEffectHelperCallback {
        default void onInnerLightUpdate(float f) {
        }
    }

    public LightEffectHelper(View view, float f, float f2, RadialGradient radialGradient, RadialGradient radialGradient2) {
        this.mTargetView = view;
        this.mRadialMatrix = new Matrix();
        this.mInnerLightRadius = f;
        this.mOuterLightRadiusStart = 0.6f * f2;
        this.mOuterLightRadiusEnd = f2;
        this.mInnerLightShader = radialGradient;
        this.mOuterLightShader = radialGradient2;
    }

    private void ensureLightEffectAnimator() {
        if (this.mInnerLightAnimator == null) {
            COUISpringForce cOUISpringForceM = ChildHelper$$ExternalSyntheticOutline0.m(0.0f, 0.3f);
            COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(new FloatValueHolder(this.mInnerLightAlpha));
            this.mInnerLightAnimator = cOUISpringAnimation;
            cOUISpringAnimation.setSpring(cOUISpringForceM);
            COUISpringAnimation cOUISpringAnimation2 = this.mInnerLightAnimator;
            LightEffectHelper$$ExternalSyntheticLambda0 lightEffectHelper$$ExternalSyntheticLambda0 = new LightEffectHelper$$ExternalSyntheticLambda0(0);
            lightEffectHelper$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            cOUISpringAnimation2.addUpdateListener(lightEffectHelper$$ExternalSyntheticLambda0);
        }
        if (this.mOuterLightAnimator == null) {
            COUISpringForce cOUISpringForceM2 = ChildHelper$$ExternalSyntheticOutline0.m(0.0f, 0.3f);
            COUISpringAnimation cOUISpringAnimation3 = new COUISpringAnimation(new FloatValueHolder(this.mOuterLightAlpha));
            this.mOuterLightAnimator = cOUISpringAnimation3;
            cOUISpringAnimation3.setSpring(cOUISpringForceM2);
            COUISpringAnimation cOUISpringAnimation4 = this.mOuterLightAnimator;
            LightEffectHelper$$ExternalSyntheticLambda0 lightEffectHelper$$ExternalSyntheticLambda02 = new LightEffectHelper$$ExternalSyntheticLambda0(1);
            lightEffectHelper$$ExternalSyntheticLambda02.f$0 = this;
            VarHandle.storeStoreFence();
            cOUISpringAnimation4.addUpdateListener(lightEffectHelper$$ExternalSyntheticLambda02);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureLightEffectAnimator$0(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        this.mInnerLightAlpha = f;
        LightEffectHelperCallback lightEffectHelperCallback = this.mCallback;
        if (lightEffectHelperCallback != null) {
            lightEffectHelperCallback.onInnerLightUpdate(f);
        }
        View view = this.mTargetView;
        if (view != null) {
            view.invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureLightEffectAnimator$1(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        this.mOuterLightAlpha = f;
        View view = this.mTargetView;
        if (view != null) {
            view.invalidate();
        }
    }

    public void drawLightEffect(Canvas canvas, float f, Path path, Paint paint, float f2, float f3) {
        if (paint == null || this.mInnerLightShader == null || this.mOuterLightShader == null) {
            return;
        }
        float f4 = this.mOuterLightRadiusEnd;
        float f5 = this.mOuterLightRadiusStart;
        float f6 = (((this.mOuterLightAlpha / 255.0f) * (f4 - f5)) + f5) / f4;
        this.mRadialMatrix.reset();
        this.mRadialMatrix.setScale(f6, f6, f2, f3);
        this.mOuterLightShader.setLocalMatrix(this.mRadialMatrix);
        paint.setShader(this.mOuterLightShader);
        paint.setAlpha((int) this.mOuterLightAlpha);
        paint.setBlendMode(BlendMode.LIGHTEN);
        canvas.drawPath(path, paint);
        this.mRadialMatrix.reset();
        this.mRadialMatrix.setScale(f, f, f2, f3);
        this.mInnerLightShader.setLocalMatrix(this.mRadialMatrix);
        paint.setShader(this.mInnerLightShader);
        paint.setAlpha((int) this.mInnerLightAlpha);
        canvas.drawCircle(f2, f3, this.mInnerLightRadius * f, paint);
    }

    public void executeLightEffectAnimator(boolean z) {
        ensureLightEffectAnimator();
        this.mInnerLightAnimator.animateToFinalPosition(z ? 255.0f : 0.0f);
        this.mOuterLightAnimator.getSpring().setResponse(z ? 0.3f : 0.6f);
        this.mOuterLightAnimator.animateToFinalPosition(z ? 255.0f : 0.0f);
    }

    public void setCallback(LightEffectHelperCallback lightEffectHelperCallback) {
        this.mCallback = lightEffectHelperCallback;
    }

    public void updateLightShaderConfig(float f, float f2, RadialGradient radialGradient, RadialGradient radialGradient2) {
        this.mInnerLightRadius = f;
        this.mOuterLightRadiusStart = 0.6f * f2;
        this.mOuterLightRadiusEnd = f2;
        this.mInnerLightShader = radialGradient;
        this.mOuterLightShader = radialGradient2;
    }

    public LightEffectHelper(View view) {
        this(view, 0.0f, 0.0f, null, null);
    }
}
