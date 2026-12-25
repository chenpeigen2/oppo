package com.airbnb.lottie.model.content;

import android.graphics.Matrix;
import android.graphics.Path;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.RepeaterContent;
import com.airbnb.lottie.animation.keyframe.FloatKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.TransformKeyframeAnimation;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class Repeater implements ContentModel {
    public AnimatableFloatValue copies;
    public boolean hidden;
    public String name;
    public AnimatableFloatValue offset;
    public AnimatableTransform transform;

    public AnimatableFloatValue getCopies() {
        return this.copies;
    }

    public String getName() {
        return this.name;
    }

    public AnimatableFloatValue getOffset() {
        return this.offset;
    }

    public AnimatableTransform getTransform() {
        return this.transform;
    }

    @Override // com.airbnb.lottie.model.content.ContentModel
    public final Content toContent(LottieDrawable lottieDrawable, LottieComposition lottieComposition, BaseLayer baseLayer) {
        RepeaterContent repeaterContent = new RepeaterContent();
        repeaterContent.matrix = new Matrix();
        repeaterContent.path = new Path();
        repeaterContent.lottieDrawable = lottieDrawable;
        repeaterContent.layer = baseLayer;
        repeaterContent.name = getName();
        repeaterContent.hidden = this.hidden;
        FloatKeyframeAnimation floatKeyframeAnimationCreateAnimation = getCopies().createAnimation();
        repeaterContent.copies = floatKeyframeAnimationCreateAnimation;
        baseLayer.addAnimation(floatKeyframeAnimationCreateAnimation);
        floatKeyframeAnimationCreateAnimation.addUpdateListener(repeaterContent);
        FloatKeyframeAnimation floatKeyframeAnimationCreateAnimation2 = getOffset().createAnimation();
        repeaterContent.offset = floatKeyframeAnimationCreateAnimation2;
        baseLayer.addAnimation(floatKeyframeAnimationCreateAnimation2);
        floatKeyframeAnimationCreateAnimation2.addUpdateListener(repeaterContent);
        TransformKeyframeAnimation transformKeyframeAnimationCreateAnimation = getTransform().createAnimation();
        repeaterContent.transform = transformKeyframeAnimationCreateAnimation;
        transformKeyframeAnimationCreateAnimation.addAnimationsToLayer(baseLayer);
        transformKeyframeAnimationCreateAnimation.addListener(repeaterContent);
        VarHandle.storeStoreFence();
        return repeaterContent;
    }
}
