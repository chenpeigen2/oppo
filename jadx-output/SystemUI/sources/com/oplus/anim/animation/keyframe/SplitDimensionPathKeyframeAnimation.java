package com.oplus.anim.animation.keyframe;

import android.graphics.PointF;
import com.oplus.anim.animation.keyframe.BaseKeyframeAnimation;
import com.oplus.anim.value.EffectiveValueCallback;
import com.oplus.anim.value.Keyframe;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SplitDimensionPathKeyframeAnimation extends BaseKeyframeAnimation {
    public PointF point;
    public PointF pointWithCallbackValues;
    public FloatKeyframeAnimation xAnimation;
    public EffectiveValueCallback xValueCallback;
    public FloatKeyframeAnimation yAnimation;
    public EffectiveValueCallback yValueCallback;

    public final PointF getValue(float f) {
        float f2;
        Float f3;
        Keyframe currentKeyframe;
        Keyframe currentKeyframe2;
        FloatKeyframeAnimation floatKeyframeAnimation = this.yAnimation;
        FloatKeyframeAnimation floatKeyframeAnimation2 = this.xAnimation;
        Float f4 = null;
        if (this.xValueCallback == null || (currentKeyframe2 = floatKeyframeAnimation2.getCurrentKeyframe()) == null) {
            f2 = f;
            f3 = null;
        } else {
            float interpolatedCurrentKeyframeProgress = floatKeyframeAnimation2.getInterpolatedCurrentKeyframeProgress();
            Float f5 = currentKeyframe2.endFrame;
            EffectiveValueCallback effectiveValueCallback = this.xValueCallback;
            float f6 = currentKeyframe2.startFrame;
            f2 = f;
            f3 = (Float) effectiveValueCallback.getValueInternal(f6, f5 == null ? f6 : f5.floatValue(), (Float) currentKeyframe2.startValue, (Float) currentKeyframe2.endValue, f2, f, interpolatedCurrentKeyframeProgress);
        }
        if (this.yValueCallback != null && (currentKeyframe = floatKeyframeAnimation.getCurrentKeyframe()) != null) {
            float interpolatedCurrentKeyframeProgress2 = floatKeyframeAnimation.getInterpolatedCurrentKeyframeProgress();
            Float f7 = currentKeyframe.endFrame;
            EffectiveValueCallback effectiveValueCallback2 = this.yValueCallback;
            float f8 = currentKeyframe.startFrame;
            f4 = (Float) effectiveValueCallback2.getValueInternal(f8, f7 == null ? f8 : f7.floatValue(), (Float) currentKeyframe.startValue, (Float) currentKeyframe.endValue, f2, f2, interpolatedCurrentKeyframeProgress2);
        }
        PointF pointF = this.pointWithCallbackValues;
        if (f3 == null) {
            pointF.set(this.point.x, 0.0f);
        } else {
            pointF.set(f3.floatValue(), 0.0f);
        }
        PointF pointF2 = this.pointWithCallbackValues;
        if (f4 == null) {
            pointF2.set(pointF2.x, this.point.y);
        } else {
            pointF2.set(pointF2.x, f4.floatValue());
        }
        return this.pointWithCallbackValues;
    }

    @Override // com.oplus.anim.animation.keyframe.BaseKeyframeAnimation
    public void setProgress(float f) {
        FloatKeyframeAnimation floatKeyframeAnimation = this.xAnimation;
        floatKeyframeAnimation.setProgress(f);
        FloatKeyframeAnimation floatKeyframeAnimation2 = this.yAnimation;
        floatKeyframeAnimation2.setProgress(f);
        this.point.set(((Float) floatKeyframeAnimation.getValue()).floatValue(), ((Float) floatKeyframeAnimation2.getValue()).floatValue());
        for (int i = 0; i < ((ArrayList) this.listeners).size(); i++) {
            ((BaseKeyframeAnimation.AnimationListener) ((ArrayList) this.listeners).get(i)).onValueChanged();
        }
    }

    public void setXValueCallback(EffectiveValueCallback effectiveValueCallback) {
        EffectiveValueCallback effectiveValueCallback2 = this.xValueCallback;
        if (effectiveValueCallback2 != null) {
            effectiveValueCallback2.setAnimation(null);
        }
        this.xValueCallback = effectiveValueCallback;
        if (effectiveValueCallback != null) {
            effectiveValueCallback.setAnimation(this);
        }
    }

    public void setYValueCallback(EffectiveValueCallback effectiveValueCallback) {
        EffectiveValueCallback effectiveValueCallback2 = this.yValueCallback;
        if (effectiveValueCallback2 != null) {
            effectiveValueCallback2.setAnimation(null);
        }
        this.yValueCallback = effectiveValueCallback;
        if (effectiveValueCallback != null) {
            effectiveValueCallback.setAnimation(this);
        }
    }

    @Override // com.oplus.anim.animation.keyframe.BaseKeyframeAnimation
    public final /* bridge */ /* synthetic */ Object getValue(Keyframe keyframe, float f) {
        return getValue(f);
    }

    @Override // com.oplus.anim.animation.keyframe.BaseKeyframeAnimation
    public PointF getValue() {
        return getValue(0.0f);
    }
}
