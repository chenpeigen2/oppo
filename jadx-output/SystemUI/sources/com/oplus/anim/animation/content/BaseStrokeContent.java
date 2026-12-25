package com.oplus.anim.animation.content;

import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.RectF;
import com.oplus.anim.EffectiveAnimationDrawable;
import com.oplus.anim.EffectiveAnimationProperty;
import com.oplus.anim.L;
import com.oplus.anim.animation.LPaint;
import com.oplus.anim.animation.keyframe.BaseKeyframeAnimation;
import com.oplus.anim.animation.keyframe.DropShadowKeyframeAnimation;
import com.oplus.anim.animation.keyframe.FloatKeyframeAnimation;
import com.oplus.anim.animation.keyframe.IntegerKeyframeAnimation;
import com.oplus.anim.animation.keyframe.ValueCallbackKeyframeAnimation;
import com.oplus.anim.model.KeyPath;
import com.oplus.anim.model.animatable.AnimatableFloatValue;
import com.oplus.anim.model.animatable.AnimatableIntegerValue;
import com.oplus.anim.model.layer.BaseLayer;
import com.oplus.anim.utils.MiscUtils;
import com.oplus.anim.value.EffectiveValueCallback;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class BaseStrokeContent implements BaseKeyframeAnimation.AnimationListener, KeyPathElementContent, DrawingContent {
    public BaseKeyframeAnimation blurAnimation;
    public float blurMaskFilterRadius;
    public ValueCallbackKeyframeAnimation colorFilterAnimation;
    public final List dashPatternAnimations;
    public final FloatKeyframeAnimation dashPatternOffsetAnimation;
    public final float[] dashPatternValues;
    public final DropShadowKeyframeAnimation dropShadowAnimation;
    public final EffectiveAnimationDrawable effectiveDrawable;
    public final BaseLayer layer;
    public final IntegerKeyframeAnimation opacityAnimation;
    public final LPaint paint;
    public final FloatKeyframeAnimation widthAnimation;
    public final PathMeasure pm = new PathMeasure();
    public final Path path = new Path();
    public final Path trimPathPath = new Path();
    public final RectF rect = new RectF();
    public final List pathGroups = new ArrayList();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PathGroup {
        public final List paths = new ArrayList();
        public final TrimPathContent trimPath;

        public PathGroup(TrimPathContent trimPathContent) {
            this.trimPath = trimPathContent;
        }
    }

    public BaseStrokeContent(EffectiveAnimationDrawable effectiveAnimationDrawable, BaseLayer baseLayer, Paint.Cap cap, Paint.Join join, float f, AnimatableIntegerValue animatableIntegerValue, AnimatableFloatValue animatableFloatValue, List list, AnimatableFloatValue animatableFloatValue2) {
        LPaint lPaint = new LPaint(1);
        this.paint = lPaint;
        this.blurMaskFilterRadius = 0.0f;
        this.effectiveDrawable = effectiveAnimationDrawable;
        this.layer = baseLayer;
        lPaint.setStyle(Paint.Style.STROKE);
        lPaint.setStrokeCap(cap);
        lPaint.setStrokeJoin(join);
        lPaint.setStrokeMiter(f);
        this.opacityAnimation = (IntegerKeyframeAnimation) animatableIntegerValue.createAnimation();
        this.widthAnimation = (FloatKeyframeAnimation) animatableFloatValue.createAnimation();
        if (animatableFloatValue2 == null) {
            this.dashPatternOffsetAnimation = null;
        } else {
            this.dashPatternOffsetAnimation = (FloatKeyframeAnimation) animatableFloatValue2.createAnimation();
        }
        this.dashPatternAnimations = new ArrayList(list.size());
        this.dashPatternValues = new float[list.size()];
        for (int i = 0; i < list.size(); i++) {
            this.dashPatternAnimations.add(((AnimatableFloatValue) list.get(i)).createAnimation());
        }
        baseLayer.addAnimation(this.opacityAnimation);
        baseLayer.addAnimation(this.widthAnimation);
        for (int i2 = 0; i2 < ((ArrayList) this.dashPatternAnimations).size(); i2++) {
            baseLayer.addAnimation((BaseKeyframeAnimation) ((ArrayList) this.dashPatternAnimations).get(i2));
        }
        FloatKeyframeAnimation floatKeyframeAnimation = this.dashPatternOffsetAnimation;
        if (floatKeyframeAnimation != null) {
            baseLayer.addAnimation(floatKeyframeAnimation);
        }
        this.opacityAnimation.addUpdateListener(this);
        this.widthAnimation.addUpdateListener(this);
        for (int i3 = 0; i3 < list.size(); i3++) {
            ((BaseKeyframeAnimation) ((ArrayList) this.dashPatternAnimations).get(i3)).addUpdateListener(this);
        }
        FloatKeyframeAnimation floatKeyframeAnimation2 = this.dashPatternOffsetAnimation;
        if (floatKeyframeAnimation2 != null) {
            floatKeyframeAnimation2.addUpdateListener(this);
        }
        if (baseLayer.getBlurEffect() != null) {
            BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation = baseLayer.getBlurEffect().getBlurriness().createAnimation();
            this.blurAnimation = baseKeyframeAnimationCreateAnimation;
            baseKeyframeAnimationCreateAnimation.addUpdateListener(this);
            baseLayer.addAnimation(this.blurAnimation);
        }
        if (baseLayer.getDropShadowEffect() != null) {
            this.dropShadowAnimation = new DropShadowKeyframeAnimation(this, baseLayer, baseLayer.getDropShadowEffect());
        }
    }

    @Override // com.oplus.anim.model.KeyPathElement
    public void addValueCallback(EffectiveValueCallback effectiveValueCallback, Object obj) {
        PointF pointF = EffectiveAnimationProperty.TRANSFORM_ANCHOR_POINT;
        if (obj == 4) {
            this.opacityAnimation.setValueCallback(effectiveValueCallback);
            return;
        }
        if (obj == EffectiveAnimationProperty.STROKE_WIDTH) {
            this.widthAnimation.setValueCallback(effectiveValueCallback);
            return;
        }
        ColorFilter colorFilter = EffectiveAnimationProperty.COLOR_FILTER;
        BaseLayer baseLayer = this.layer;
        if (obj == colorFilter) {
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
        DropShadowKeyframeAnimation dropShadowKeyframeAnimation = this.dropShadowAnimation;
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

    /* JADX WARN: Removed duplicated region for block: B:84:0x0274  */
    @Override // com.oplus.anim.animation.content.DrawingContent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void draw(android.graphics.Canvas r21, android.graphics.Matrix r22, int r23) {
        /*
            Method dump skipped, instructions count: 800
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.anim.animation.content.BaseStrokeContent.draw(android.graphics.Canvas, android.graphics.Matrix, int):void");
    }

    @Override // com.oplus.anim.animation.content.DrawingContent
    public final void getBounds(RectF rectF, Matrix matrix, boolean z) {
        L.beginSection("StrokeContent#getBounds");
        this.path.reset();
        for (int i = 0; i < ((ArrayList) this.pathGroups).size(); i++) {
            PathGroup pathGroup = (PathGroup) ((ArrayList) this.pathGroups).get(i);
            for (int i2 = 0; i2 < ((ArrayList) pathGroup.paths).size(); i2++) {
                this.path.addPath(((PathContent) ((ArrayList) pathGroup.paths).get(i2)).getPath(), matrix);
            }
        }
        this.path.computeBounds(this.rect, false);
        float floatValue = this.widthAnimation.getFloatValue();
        RectF rectF2 = this.rect;
        float f = floatValue / 2.0f;
        rectF2.set(rectF2.left - f, rectF2.top - f, rectF2.right + f, rectF2.bottom + f);
        rectF.set(this.rect);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        L.endSection("StrokeContent#getBounds");
    }

    @Override // com.oplus.anim.animation.content.KeyPathElementContent, com.oplus.anim.animation.content.Content, com.oplus.anim.animation.content.DrawingContent
    public abstract /* synthetic */ String getName();

    @Override // com.oplus.anim.animation.keyframe.BaseKeyframeAnimation.AnimationListener
    public final void onValueChanged() {
        this.effectiveDrawable.invalidateSelf();
    }

    @Override // com.oplus.anim.model.KeyPathElement
    public final void resolveKeyPath(KeyPath keyPath, int i, List list, KeyPath keyPath2) {
        MiscUtils.resolveKeyPath(keyPath, i, list, keyPath2, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0055  */
    @Override // com.oplus.anim.animation.content.Content
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setContents(java.util.List r7, java.util.List r8) {
        /*
            r6 = this;
            java.util.ArrayList r7 = (java.util.ArrayList) r7
            int r0 = r7.size()
            int r0 = r0 + (-1)
            r1 = 0
            r2 = r1
        La:
            com.oplus.anim.model.content.ShapeTrimPath$Type r3 = com.oplus.anim.model.content.ShapeTrimPath.Type.INDIVIDUALLY
            if (r0 < 0) goto L24
            java.lang.Object r4 = r7.get(r0)
            com.oplus.anim.animation.content.Content r4 = (com.oplus.anim.animation.content.Content) r4
            boolean r5 = r4 instanceof com.oplus.anim.animation.content.TrimPathContent
            if (r5 == 0) goto L21
            com.oplus.anim.animation.content.TrimPathContent r4 = (com.oplus.anim.animation.content.TrimPathContent) r4
            com.oplus.anim.model.content.ShapeTrimPath$Type r5 = r4.getType()
            if (r5 != r3) goto L21
            r2 = r4
        L21:
            int r0 = r0 + (-1)
            goto La
        L24:
            if (r2 == 0) goto L29
            r2.addListener(r6)
        L29:
            int r7 = r8.size()
            int r7 = r7 + (-1)
        L2f:
            if (r7 < 0) goto L6a
            java.lang.Object r0 = r8.get(r7)
            com.oplus.anim.animation.content.Content r0 = (com.oplus.anim.animation.content.Content) r0
            boolean r4 = r0 instanceof com.oplus.anim.animation.content.TrimPathContent
            if (r4 == 0) goto L55
            r4 = r0
            com.oplus.anim.animation.content.TrimPathContent r4 = (com.oplus.anim.animation.content.TrimPathContent) r4
            com.oplus.anim.model.content.ShapeTrimPath$Type r5 = r4.getType()
            if (r5 != r3) goto L55
            if (r1 == 0) goto L4b
            java.util.List r0 = r6.pathGroups
            r0.add(r1)
        L4b:
            com.oplus.anim.animation.content.BaseStrokeContent$PathGroup r0 = new com.oplus.anim.animation.content.BaseStrokeContent$PathGroup
            r0.<init>(r4)
            r4.addListener(r6)
            r1 = r0
            goto L67
        L55:
            boolean r4 = r0 instanceof com.oplus.anim.animation.content.PathContent
            if (r4 == 0) goto L67
            if (r1 != 0) goto L60
            com.oplus.anim.animation.content.BaseStrokeContent$PathGroup r1 = new com.oplus.anim.animation.content.BaseStrokeContent$PathGroup
            r1.<init>(r2)
        L60:
            java.util.List r4 = r1.paths
            com.oplus.anim.animation.content.PathContent r0 = (com.oplus.anim.animation.content.PathContent) r0
            r4.add(r0)
        L67:
            int r7 = r7 + (-1)
            goto L2f
        L6a:
            if (r1 == 0) goto L71
            java.util.List r6 = r6.pathGroups
            r6.add(r1)
        L71:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.anim.animation.content.BaseStrokeContent.setContents(java.util.List, java.util.List):void");
    }
}
