package com.oplus.anim.model.content;

import android.graphics.Path;
import android.graphics.RectF;
import com.oplus.anim.EffectiveAnimationComposition;
import com.oplus.anim.EffectiveAnimationDrawable;
import com.oplus.anim.animation.content.CompoundTrimPathContent;
import com.oplus.anim.animation.content.Content;
import com.oplus.anim.animation.content.RectangleContent;
import com.oplus.anim.animation.keyframe.BaseKeyframeAnimation;
import com.oplus.anim.animation.keyframe.FloatKeyframeAnimation;
import com.oplus.anim.model.animatable.AnimatableFloatValue;
import com.oplus.anim.model.animatable.AnimatablePointValue;
import com.oplus.anim.model.animatable.AnimatableValue;
import com.oplus.anim.model.layer.BaseLayer;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class RectangleShape implements ContentModel {
    public AnimatableFloatValue cornerRadius;
    public boolean hidden;
    public String name;
    public AnimatableValue position;
    public AnimatablePointValue size;

    public AnimatableFloatValue getCornerRadius() {
        return this.cornerRadius;
    }

    public String getName() {
        return this.name;
    }

    public AnimatableValue getPosition() {
        return this.position;
    }

    public AnimatableValue getSize() {
        return this.size;
    }

    @Override // com.oplus.anim.model.content.ContentModel
    public final Content toContent(EffectiveAnimationDrawable effectiveAnimationDrawable, EffectiveAnimationComposition effectiveAnimationComposition, BaseLayer baseLayer) {
        RectangleContent rectangleContent = new RectangleContent();
        rectangleContent.path = new Path();
        rectangleContent.rect = new RectF();
        rectangleContent.trimPaths = new CompoundTrimPathContent();
        rectangleContent.roundedCornersAnimation = null;
        rectangleContent.name = getName();
        rectangleContent.hidden = this.hidden;
        rectangleContent.effectiveDrawable = effectiveAnimationDrawable;
        BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation = getPosition().createAnimation();
        rectangleContent.positionAnimation = baseKeyframeAnimationCreateAnimation;
        BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation2 = getSize().createAnimation();
        rectangleContent.sizeAnimation = baseKeyframeAnimationCreateAnimation2;
        BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation3 = getCornerRadius().createAnimation();
        rectangleContent.cornerRadiusAnimation = (FloatKeyframeAnimation) baseKeyframeAnimationCreateAnimation3;
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation);
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation2);
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation3);
        baseKeyframeAnimationCreateAnimation.addUpdateListener(rectangleContent);
        baseKeyframeAnimationCreateAnimation2.addUpdateListener(rectangleContent);
        baseKeyframeAnimationCreateAnimation3.addUpdateListener(rectangleContent);
        VarHandle.storeStoreFence();
        return rectangleContent;
    }

    public final String toString() {
        return "RectangleShape{position=" + this.position + ", size=" + this.size + '}';
    }
}
