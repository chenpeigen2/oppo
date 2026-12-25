package com.airbnb.lottie.model.content;

import android.graphics.Path;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.CompoundTrimPathContent;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.EllipseContent;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.PointKeyframeAnimation;
import com.airbnb.lottie.model.animatable.AnimatablePointValue;
import com.airbnb.lottie.model.animatable.AnimatableValue;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CircleShape implements ContentModel {
    public boolean hidden;
    public boolean isReversed;
    public String name;
    public AnimatableValue position;
    public AnimatablePointValue size;

    public String getName() {
        return this.name;
    }

    public AnimatableValue getPosition() {
        return this.position;
    }

    public AnimatablePointValue getSize() {
        return this.size;
    }

    @Override // com.airbnb.lottie.model.content.ContentModel
    public final Content toContent(LottieDrawable lottieDrawable, LottieComposition lottieComposition, BaseLayer baseLayer) {
        EllipseContent ellipseContent = new EllipseContent();
        ellipseContent.path = new Path();
        ellipseContent.trimPaths = new CompoundTrimPathContent();
        ellipseContent.name = getName();
        ellipseContent.lottieDrawable = lottieDrawable;
        BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation = getSize().createAnimation();
        ellipseContent.sizeAnimation = (PointKeyframeAnimation) baseKeyframeAnimationCreateAnimation;
        BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation2 = getPosition().createAnimation();
        ellipseContent.positionAnimation = baseKeyframeAnimationCreateAnimation2;
        ellipseContent.circleShape = this;
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation);
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation2);
        baseKeyframeAnimationCreateAnimation.addUpdateListener(ellipseContent);
        baseKeyframeAnimationCreateAnimation2.addUpdateListener(ellipseContent);
        VarHandle.storeStoreFence();
        return ellipseContent;
    }
}
