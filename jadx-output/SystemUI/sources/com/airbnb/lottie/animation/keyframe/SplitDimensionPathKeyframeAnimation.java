package com.airbnb.lottie.animation.keyframe;

import android.graphics.PointF;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SplitDimensionPathKeyframeAnimation extends BaseKeyframeAnimation {
    public PointF point;
    public PointF pointWithCallbackValues;
    public FloatKeyframeAnimation xAnimation;
    public LottieValueCallback xValueCallback;
    public FloatKeyframeAnimation yAnimation;
    public LottieValueCallback yValueCallback;

    public final PointF getValue$1() {
        Float f;
        Keyframe currentKeyframe;
        Keyframe currentKeyframe2;
        FloatKeyframeAnimation floatKeyframeAnimation = this.yAnimation;
        FloatKeyframeAnimation floatKeyframeAnimation2 = this.xAnimation;
        Float f2 = null;
        if (this.xValueCallback == null || (currentKeyframe2 = floatKeyframeAnimation2.getCurrentKeyframe()) == null) {
            f = null;
        } else {
            Float f3 = currentKeyframe2.endFrame;
            LottieValueCallback lottieValueCallback = this.xValueCallback;
            float f4 = currentKeyframe2.startFrame;
            f = (Float) lottieValueCallback.getValueInternal(f4, f3 == null ? f4 : f3.floatValue(), (Float) currentKeyframe2.startValue, (Float) currentKeyframe2.endValue, floatKeyframeAnimation2.getInterpolatedCurrentKeyframeProgress(), floatKeyframeAnimation2.getLinearCurrentKeyframeProgress(), floatKeyframeAnimation2.getProgress());
        }
        if (this.yValueCallback != null && (currentKeyframe = floatKeyframeAnimation.getCurrentKeyframe()) != null) {
            Float f5 = currentKeyframe.endFrame;
            LottieValueCallback lottieValueCallback2 = this.yValueCallback;
            float f6 = currentKeyframe.startFrame;
            f2 = (Float) lottieValueCallback2.getValueInternal(f6, f5 == null ? f6 : f5.floatValue(), (Float) currentKeyframe.startValue, (Float) currentKeyframe.endValue, floatKeyframeAnimation.getInterpolatedCurrentKeyframeProgress(), floatKeyframeAnimation.getLinearCurrentKeyframeProgress(), floatKeyframeAnimation.getProgress());
        }
        PointF pointF = this.pointWithCallbackValues;
        if (f == null) {
            pointF.set(this.point.x, 0.0f);
        } else {
            pointF.set(f.floatValue(), 0.0f);
        }
        PointF pointF2 = this.pointWithCallbackValues;
        if (f2 == null) {
            pointF2.set(pointF2.x, this.point.y);
        } else {
            pointF2.set(pointF2.x, f2.floatValue());
        }
        return this.pointWithCallbackValues;
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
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

    public void setXValueCallback(LottieValueCallback lottieValueCallback) {
        LottieValueCallback lottieValueCallback2 = this.xValueCallback;
        if (lottieValueCallback2 != null) {
            lottieValueCallback2.setAnimation(null);
        }
        this.xValueCallback = lottieValueCallback;
        if (lottieValueCallback != null) {
            lottieValueCallback.setAnimation(this);
        }
    }

    public void setYValueCallback(LottieValueCallback lottieValueCallback) {
        LottieValueCallback lottieValueCallback2 = this.yValueCallback;
        if (lottieValueCallback2 != null) {
            lottieValueCallback2.setAnimation(null);
        }
        this.yValueCallback = lottieValueCallback;
        if (lottieValueCallback != null) {
            lottieValueCallback.setAnimation(this);
        }
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    public final /* bridge */ /* synthetic */ Object getValue(Keyframe keyframe, float f) {
        return getValue$1();
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    public PointF getValue() {
        return getValue$1();
    }
}
