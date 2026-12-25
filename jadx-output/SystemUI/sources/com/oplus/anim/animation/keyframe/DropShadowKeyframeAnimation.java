package com.oplus.anim.animation.keyframe;

import android.graphics.Color;
import com.oplus.anim.animation.LPaint;
import com.oplus.anim.animation.keyframe.BaseKeyframeAnimation;
import com.oplus.anim.model.layer.BaseLayer;
import com.oplus.anim.parser.DropShadowEffect;
import com.oplus.anim.value.EffectiveFrameInfo;
import com.oplus.anim.value.EffectiveValueCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DropShadowKeyframeAnimation implements BaseKeyframeAnimation.AnimationListener {
    public final ColorKeyframeAnimation color;
    public final FloatKeyframeAnimation direction;
    public final FloatKeyframeAnimation distance;
    public boolean isDirty = true;
    public final BaseKeyframeAnimation.AnimationListener listener;
    public final FloatKeyframeAnimation opacity;
    public final FloatKeyframeAnimation radius;

    public DropShadowKeyframeAnimation(BaseKeyframeAnimation.AnimationListener animationListener, BaseLayer baseLayer, DropShadowEffect dropShadowEffect) {
        this.listener = animationListener;
        BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation = dropShadowEffect.getColor().createAnimation();
        this.color = (ColorKeyframeAnimation) baseKeyframeAnimationCreateAnimation;
        baseKeyframeAnimationCreateAnimation.addUpdateListener(this);
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation);
        BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation2 = dropShadowEffect.getOpacity().createAnimation();
        this.opacity = (FloatKeyframeAnimation) baseKeyframeAnimationCreateAnimation2;
        baseKeyframeAnimationCreateAnimation2.addUpdateListener(this);
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation2);
        BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation3 = dropShadowEffect.getDirection().createAnimation();
        this.direction = (FloatKeyframeAnimation) baseKeyframeAnimationCreateAnimation3;
        baseKeyframeAnimationCreateAnimation3.addUpdateListener(this);
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation3);
        BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation4 = dropShadowEffect.getDistance().createAnimation();
        this.distance = (FloatKeyframeAnimation) baseKeyframeAnimationCreateAnimation4;
        baseKeyframeAnimationCreateAnimation4.addUpdateListener(this);
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation4);
        BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation5 = dropShadowEffect.getRadius().createAnimation();
        this.radius = (FloatKeyframeAnimation) baseKeyframeAnimationCreateAnimation5;
        baseKeyframeAnimationCreateAnimation5.addUpdateListener(this);
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation5);
    }

    public final void applyTo(LPaint lPaint) {
        if (this.isDirty) {
            this.isDirty = false;
            double dFloatValue = ((Float) this.direction.getValue()).floatValue() * 0.017453292519943295d;
            float fFloatValue = ((Float) this.distance.getValue()).floatValue();
            float fSin = ((float) Math.sin(dFloatValue)) * fFloatValue;
            float fCos = ((float) Math.cos(dFloatValue + 3.141592653589793d)) * fFloatValue;
            int iIntValue = ((Integer) this.color.getValue()).intValue();
            lPaint.setShadowLayer(((Float) this.radius.getValue()).floatValue(), fSin, fCos, Color.argb(Math.round(((Float) this.opacity.getValue()).floatValue()), Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue)));
        }
    }

    @Override // com.oplus.anim.animation.keyframe.BaseKeyframeAnimation.AnimationListener
    public final void onValueChanged() {
        this.isDirty = true;
        this.listener.onValueChanged();
    }

    public void setColorCallback(EffectiveValueCallback effectiveValueCallback) {
        this.color.setValueCallback(effectiveValueCallback);
    }

    public void setDirectionCallback(EffectiveValueCallback effectiveValueCallback) {
        this.direction.setValueCallback(effectiveValueCallback);
    }

    public void setDistanceCallback(EffectiveValueCallback effectiveValueCallback) {
        this.distance.setValueCallback(effectiveValueCallback);
    }

    public void setOpacityCallback(final EffectiveValueCallback effectiveValueCallback) {
        FloatKeyframeAnimation floatKeyframeAnimation = this.opacity;
        if (effectiveValueCallback == null) {
            floatKeyframeAnimation.setValueCallback(null);
        } else {
            floatKeyframeAnimation.setValueCallback(new EffectiveValueCallback() { // from class: com.oplus.anim.animation.keyframe.DropShadowKeyframeAnimation.1
                @Override // com.oplus.anim.value.EffectiveValueCallback
                public final Object getValue(EffectiveFrameInfo effectiveFrameInfo) {
                    Float f = (Float) effectiveValueCallback.getValue(effectiveFrameInfo);
                    if (f == null) {
                        return null;
                    }
                    return Float.valueOf(f.floatValue() * 2.55f);
                }
            });
        }
    }

    public void setRadiusCallback(EffectiveValueCallback effectiveValueCallback) {
        this.radius.setValueCallback(effectiveValueCallback);
    }
}
