package com.oplus.anim.animation.content;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.PointF;
import com.oplus.anim.EffectiveAnimationProperty;
import com.oplus.anim.animation.LPaint;
import com.oplus.anim.animation.keyframe.ColorKeyframeAnimation;
import com.oplus.anim.animation.keyframe.ValueCallbackKeyframeAnimation;
import com.oplus.anim.model.layer.BaseLayer;
import com.oplus.anim.value.EffectiveValueCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class StrokeContent extends BaseStrokeContent {
    public ColorKeyframeAnimation colorAnimation;
    public ValueCallbackKeyframeAnimation colorFilterAnimation;
    public boolean hidden;
    public BaseLayer layer;
    public String name;

    @Override // com.oplus.anim.animation.content.BaseStrokeContent, com.oplus.anim.model.KeyPathElement
    public final void addValueCallback(EffectiveValueCallback effectiveValueCallback, Object obj) {
        BaseLayer baseLayer = this.layer;
        ColorKeyframeAnimation colorKeyframeAnimation = this.colorAnimation;
        super.addValueCallback(effectiveValueCallback, obj);
        PointF pointF = EffectiveAnimationProperty.TRANSFORM_ANCHOR_POINT;
        if (obj == 2) {
            colorKeyframeAnimation.setValueCallback(effectiveValueCallback);
            return;
        }
        if (obj == EffectiveAnimationProperty.COLOR_FILTER) {
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation = this.colorFilterAnimation;
            if (valueCallbackKeyframeAnimation != null) {
                baseLayer.removeAnimation(valueCallbackKeyframeAnimation);
            }
            if (effectiveValueCallback == null) {
                this.colorFilterAnimation = null;
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation2 = new ValueCallbackKeyframeAnimation(effectiveValueCallback, null);
            this.colorFilterAnimation = valueCallbackKeyframeAnimation2;
            valueCallbackKeyframeAnimation2.addUpdateListener(this);
            baseLayer.addAnimation(colorKeyframeAnimation);
        }
    }

    @Override // com.oplus.anim.animation.content.BaseStrokeContent, com.oplus.anim.animation.content.DrawingContent
    public final void draw(Canvas canvas, Matrix matrix, int i) {
        if (this.hidden) {
            return;
        }
        int intValue = this.colorAnimation.getIntValue();
        LPaint lPaint = this.paint;
        lPaint.setColor(intValue);
        ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation = this.colorFilterAnimation;
        if (valueCallbackKeyframeAnimation != null) {
            lPaint.setColorFilter((ColorFilter) valueCallbackKeyframeAnimation.getValue());
        }
        super.draw(canvas, matrix, i);
    }

    @Override // com.oplus.anim.animation.content.BaseStrokeContent, com.oplus.anim.animation.content.KeyPathElementContent, com.oplus.anim.animation.content.Content, com.oplus.anim.animation.content.DrawingContent
    public String getName() {
        return this.name;
    }
}
