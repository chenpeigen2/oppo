package com.airbnb.lottie.model.content;

import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.CompoundTrimPathContent;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.RectangleContent;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.FloatKeyframeAnimation;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatablePointValue;
import com.airbnb.lottie.model.animatable.AnimatableValue;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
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

    @Override // com.airbnb.lottie.model.content.ContentModel
    public final Content toContent(LottieDrawable lottieDrawable, LottieComposition lottieComposition, BaseLayer baseLayer) {
        RectangleContent rectangleContent = new RectangleContent();
        rectangleContent.path = new Path();
        rectangleContent.rect = new RectF();
        rectangleContent.trimPaths = new CompoundTrimPathContent();
        rectangleContent.roundedCornersAnimation = null;
        rectangleContent.name = getName();
        rectangleContent.hidden = this.hidden;
        rectangleContent.lottieDrawable = lottieDrawable;
        BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation = getPosition().createAnimation();
        rectangleContent.positionAnimation = baseKeyframeAnimationCreateAnimation;
        BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation2 = getSize().createAnimation();
        rectangleContent.sizeAnimation = baseKeyframeAnimationCreateAnimation2;
        FloatKeyframeAnimation floatKeyframeAnimationCreateAnimation = getCornerRadius().createAnimation();
        rectangleContent.cornerRadiusAnimation = floatKeyframeAnimationCreateAnimation;
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation);
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation2);
        baseLayer.addAnimation(floatKeyframeAnimationCreateAnimation);
        baseKeyframeAnimationCreateAnimation.addUpdateListener(rectangleContent);
        baseKeyframeAnimationCreateAnimation2.addUpdateListener(rectangleContent);
        floatKeyframeAnimationCreateAnimation.addUpdateListener(rectangleContent);
        VarHandle.storeStoreFence();
        return rectangleContent;
    }

    public final String toString() {
        return "RectangleShape{position=" + this.position + ", size=" + this.size + '}';
    }
}
