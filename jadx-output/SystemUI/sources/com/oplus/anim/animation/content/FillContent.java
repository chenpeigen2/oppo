package com.oplus.anim.animation.content;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.airbnb.lottie.animation.content.BaseStrokeContent$$ExternalSyntheticOutline0;
import com.oplus.anim.EffectiveAnimationDrawable;
import com.oplus.anim.EffectiveAnimationProperty;
import com.oplus.anim.L;
import com.oplus.anim.animation.LPaint;
import com.oplus.anim.animation.keyframe.BaseKeyframeAnimation;
import com.oplus.anim.animation.keyframe.ColorKeyframeAnimation;
import com.oplus.anim.animation.keyframe.DropShadowKeyframeAnimation;
import com.oplus.anim.animation.keyframe.IntegerKeyframeAnimation;
import com.oplus.anim.animation.keyframe.ValueCallbackKeyframeAnimation;
import com.oplus.anim.model.KeyPath;
import com.oplus.anim.model.layer.BaseLayer;
import com.oplus.anim.utils.MiscUtils;
import com.oplus.anim.value.EffectiveValueCallback;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class FillContent implements DrawingContent, BaseKeyframeAnimation.AnimationListener, KeyPathElementContent {
    public BaseKeyframeAnimation blurAnimation;
    public float blurMaskFilterRadius;
    public ColorKeyframeAnimation colorAnimation;
    public ValueCallbackKeyframeAnimation colorFilterAnimation;
    public DropShadowKeyframeAnimation dropShadowAnimation;
    public EffectiveAnimationDrawable effectiveDrawable;
    public boolean hidden;
    public BaseLayer layer;
    public String name;
    public IntegerKeyframeAnimation opacityAnimation;
    public LPaint paint;
    public Path path;
    public List paths;

    @Override // com.oplus.anim.model.KeyPathElement
    public final void addValueCallback(EffectiveValueCallback effectiveValueCallback, Object obj) {
        BaseLayer baseLayer = this.layer;
        DropShadowKeyframeAnimation dropShadowKeyframeAnimation = this.dropShadowAnimation;
        PointF pointF = EffectiveAnimationProperty.TRANSFORM_ANCHOR_POINT;
        if (obj == 1) {
            this.colorAnimation.setValueCallback(effectiveValueCallback);
            return;
        }
        if (obj == 4) {
            this.opacityAnimation.setValueCallback(effectiveValueCallback);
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
            baseLayer.addAnimation(this.colorFilterAnimation);
            return;
        }
        if (obj == EffectiveAnimationProperty.BLUR_RADIUS) {
            BaseKeyframeAnimation baseKeyframeAnimation = this.blurAnimation;
            if (baseKeyframeAnimation != null) {
                baseKeyframeAnimation.setValueCallback(effectiveValueCallback);
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation3 = new ValueCallbackKeyframeAnimation(effectiveValueCallback, null);
            this.blurAnimation = valueCallbackKeyframeAnimation3;
            valueCallbackKeyframeAnimation3.addUpdateListener(this);
            baseLayer.addAnimation(this.blurAnimation);
            return;
        }
        if (obj == 5 && dropShadowKeyframeAnimation != null) {
            dropShadowKeyframeAnimation.setColorCallback(effectiveValueCallback);
            return;
        }
        if (obj == EffectiveAnimationProperty.DROP_SHADOW_OPACITY && dropShadowKeyframeAnimation != null) {
            dropShadowKeyframeAnimation.setOpacityCallback(effectiveValueCallback);
            return;
        }
        if (obj == EffectiveAnimationProperty.DROP_SHADOW_DIRECTION && dropShadowKeyframeAnimation != null) {
            dropShadowKeyframeAnimation.setDirectionCallback(effectiveValueCallback);
            return;
        }
        if (obj == EffectiveAnimationProperty.DROP_SHADOW_DISTANCE && dropShadowKeyframeAnimation != null) {
            dropShadowKeyframeAnimation.setDistanceCallback(effectiveValueCallback);
        } else {
            if (obj != EffectiveAnimationProperty.DROP_SHADOW_RADIUS || dropShadowKeyframeAnimation == null) {
                return;
            }
            dropShadowKeyframeAnimation.setRadiusCallback(effectiveValueCallback);
        }
    }

    @Override // com.oplus.anim.animation.content.DrawingContent
    public final void draw(Canvas canvas, Matrix matrix, int i) {
        BlurMaskFilter blurMaskFilter;
        LPaint lPaint = this.paint;
        if (this.hidden) {
            return;
        }
        L.beginSection("FillContent#draw");
        int intValue = this.colorAnimation.getIntValue();
        int iM = (int) BaseStrokeContent$$ExternalSyntheticOutline0.m(i / 255.0f, ((Integer) this.opacityAnimation.getValue()).intValue(), 100.0f, 255.0f);
        PointF pointF = MiscUtils.pathFromDataCurrentPoint;
        int i2 = 0;
        lPaint.setColor((Math.max(0, Math.min(255, iM)) << 24) | (intValue & 16777215));
        ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation = this.colorFilterAnimation;
        if (valueCallbackKeyframeAnimation != null) {
            lPaint.setColorFilter((ColorFilter) valueCallbackKeyframeAnimation.getValue());
        }
        BaseKeyframeAnimation baseKeyframeAnimation = this.blurAnimation;
        if (baseKeyframeAnimation != null) {
            float fFloatValue = ((Float) baseKeyframeAnimation.getValue()).floatValue();
            if (fFloatValue == 0.0f) {
                lPaint.setMaskFilter(null);
            } else if (fFloatValue != this.blurMaskFilterRadius) {
                BaseLayer baseLayer = this.layer;
                if (baseLayer.blurMaskFilterRadius == fFloatValue) {
                    blurMaskFilter = baseLayer.blurMaskFilter;
                } else {
                    BlurMaskFilter blurMaskFilter2 = new BlurMaskFilter(fFloatValue / 2.0f, BlurMaskFilter.Blur.NORMAL);
                    baseLayer.blurMaskFilter = blurMaskFilter2;
                    baseLayer.blurMaskFilterRadius = fFloatValue;
                    blurMaskFilter = blurMaskFilter2;
                }
                lPaint.setMaskFilter(blurMaskFilter);
            }
            this.blurMaskFilterRadius = fFloatValue;
        }
        DropShadowKeyframeAnimation dropShadowKeyframeAnimation = this.dropShadowAnimation;
        if (dropShadowKeyframeAnimation != null) {
            dropShadowKeyframeAnimation.applyTo(lPaint);
        }
        this.path.reset();
        while (true) {
            int size = ((ArrayList) this.paths).size();
            Path path = this.path;
            if (i2 >= size) {
                canvas.drawPath(path, lPaint);
                L.endSection("FillContent#draw");
                return;
            } else {
                path.addPath(((PathContent) ((ArrayList) this.paths).get(i2)).getPath(), matrix);
                i2++;
            }
        }
    }

    @Override // com.oplus.anim.animation.content.DrawingContent
    public final void getBounds(RectF rectF, Matrix matrix, boolean z) {
        this.path.reset();
        int i = 0;
        while (true) {
            int size = ((ArrayList) this.paths).size();
            Path path = this.path;
            if (i >= size) {
                path.computeBounds(rectF, false);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                return;
            } else {
                path.addPath(((PathContent) ((ArrayList) this.paths).get(i)).getPath(), matrix);
                i++;
            }
        }
    }

    @Override // com.oplus.anim.animation.content.DrawingContent
    public String getName() {
        return this.name;
    }

    @Override // com.oplus.anim.animation.keyframe.BaseKeyframeAnimation.AnimationListener
    public final void onValueChanged() {
        this.effectiveDrawable.invalidateSelf();
    }

    @Override // com.oplus.anim.model.KeyPathElement
    public final void resolveKeyPath(KeyPath keyPath, int i, List list, KeyPath keyPath2) {
        MiscUtils.resolveKeyPath(keyPath, i, list, keyPath2, this);
    }

    @Override // com.oplus.anim.animation.content.Content
    public final void setContents(List list, List list2) {
        for (int i = 0; i < list2.size(); i++) {
            Content content = (Content) list2.get(i);
            if (content instanceof PathContent) {
                this.paths.add((PathContent) content);
            }
        }
    }
}
