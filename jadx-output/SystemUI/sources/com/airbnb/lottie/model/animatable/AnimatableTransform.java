package com.airbnb.lottie.model.animatable;

import android.graphics.Matrix;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.keyframe.FloatKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.TransformKeyframeAnimation;
import com.airbnb.lottie.model.content.ContentModel;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AnimatableTransform implements ContentModel {
    public final AnimatablePathValue anchorPoint;
    public boolean autoOrient;
    public final AnimatableFloatValue endOpacity;
    public final AnimatableIntegerValue opacity;
    public final AnimatableValue position;
    public final AnimatableFloatValue rotation;
    public final AnimatableScaleValue scale;
    public final AnimatableFloatValue skew;
    public final AnimatableFloatValue skewAngle;
    public final AnimatableFloatValue startOpacity;

    public AnimatableTransform(AnimatablePathValue animatablePathValue, AnimatableValue animatableValue, AnimatableScaleValue animatableScaleValue, AnimatableFloatValue animatableFloatValue, AnimatableIntegerValue animatableIntegerValue, AnimatableFloatValue animatableFloatValue2, AnimatableFloatValue animatableFloatValue3, AnimatableFloatValue animatableFloatValue4, AnimatableFloatValue animatableFloatValue5) {
        this.autoOrient = false;
        this.anchorPoint = animatablePathValue;
        this.position = animatableValue;
        this.scale = animatableScaleValue;
        this.rotation = animatableFloatValue;
        this.opacity = animatableIntegerValue;
        this.startOpacity = animatableFloatValue2;
        this.endOpacity = animatableFloatValue3;
        this.skew = animatableFloatValue4;
        this.skewAngle = animatableFloatValue5;
    }

    public final TransformKeyframeAnimation createAnimation() {
        TransformKeyframeAnimation transformKeyframeAnimation = new TransformKeyframeAnimation();
        transformKeyframeAnimation.matrix = new Matrix();
        transformKeyframeAnimation.anchorPoint = getAnchorPoint() == null ? null : getAnchorPoint().createAnimation();
        transformKeyframeAnimation.position = getPosition() == null ? null : getPosition().createAnimation();
        transformKeyframeAnimation.scale = getScale() == null ? null : getScale().createAnimation();
        transformKeyframeAnimation.rotation = getRotation() == null ? null : getRotation().createAnimation();
        FloatKeyframeAnimation floatKeyframeAnimationCreateAnimation = getSkew() == null ? null : getSkew().createAnimation();
        transformKeyframeAnimation.skew = floatKeyframeAnimationCreateAnimation;
        transformKeyframeAnimation.autoOrient = this.autoOrient;
        if (floatKeyframeAnimationCreateAnimation != null) {
            transformKeyframeAnimation.skewMatrix1 = new Matrix();
            transformKeyframeAnimation.skewMatrix2 = new Matrix();
            transformKeyframeAnimation.skewMatrix3 = new Matrix();
            transformKeyframeAnimation.skewValues = new float[9];
        } else {
            transformKeyframeAnimation.skewMatrix1 = null;
            transformKeyframeAnimation.skewMatrix2 = null;
            transformKeyframeAnimation.skewMatrix3 = null;
            transformKeyframeAnimation.skewValues = null;
        }
        transformKeyframeAnimation.skewAngle = getSkewAngle() == null ? null : getSkewAngle().createAnimation();
        if (getOpacity() != null) {
            transformKeyframeAnimation.opacity = getOpacity().createAnimation();
        }
        if (getStartOpacity() != null) {
            transformKeyframeAnimation.startOpacity = getStartOpacity().createAnimation();
        } else {
            transformKeyframeAnimation.startOpacity = null;
        }
        if (getEndOpacity() != null) {
            transformKeyframeAnimation.endOpacity = getEndOpacity().createAnimation();
        } else {
            transformKeyframeAnimation.endOpacity = null;
        }
        VarHandle.storeStoreFence();
        return transformKeyframeAnimation;
    }

    public AnimatablePathValue getAnchorPoint() {
        return this.anchorPoint;
    }

    public AnimatableFloatValue getEndOpacity() {
        return this.endOpacity;
    }

    public AnimatableIntegerValue getOpacity() {
        return this.opacity;
    }

    public AnimatableValue getPosition() {
        return this.position;
    }

    public AnimatableFloatValue getRotation() {
        return this.rotation;
    }

    public AnimatableScaleValue getScale() {
        return this.scale;
    }

    public AnimatableFloatValue getSkew() {
        return this.skew;
    }

    public AnimatableFloatValue getSkewAngle() {
        return this.skewAngle;
    }

    public AnimatableFloatValue getStartOpacity() {
        return this.startOpacity;
    }

    public void setAutoOrient(boolean z) {
        this.autoOrient = z;
    }

    @Override // com.airbnb.lottie.model.content.ContentModel
    public final Content toContent(LottieDrawable lottieDrawable, LottieComposition lottieComposition, BaseLayer baseLayer) {
        return null;
    }

    public AnimatableTransform() {
        this(null, null, null, null, null, null, null, null, null);
    }
}
