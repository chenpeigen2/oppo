package com.airbnb.lottie.model.content;

import android.graphics.Path;
import android.graphics.PathMeasure;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.CompoundTrimPathContent;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.PolystarContent;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.FloatKeyframeAnimation;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableValue;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PolystarShape implements ContentModel {
    public boolean hidden;
    public AnimatableFloatValue innerRadius;
    public AnimatableFloatValue innerRoundedness;
    public boolean isReversed;
    public String name;
    public AnimatableFloatValue outerRadius;
    public AnimatableFloatValue outerRoundedness;
    public AnimatableFloatValue points;
    public AnimatableValue position;
    public AnimatableFloatValue rotation;
    public Type type;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public enum Type {
        STAR(1),
        /* JADX INFO: Fake field, exist only in values array */
        POLYGON(2);

        private final int value;

        Type(int i) {
            this.value = i;
        }

        public static Type forValue(int i) {
            for (Type type : values()) {
                if (type.value == i) {
                    return type;
                }
            }
            return null;
        }
    }

    public AnimatableFloatValue getInnerRadius() {
        return this.innerRadius;
    }

    public AnimatableFloatValue getInnerRoundedness() {
        return this.innerRoundedness;
    }

    public String getName() {
        return this.name;
    }

    public AnimatableFloatValue getOuterRadius() {
        return this.outerRadius;
    }

    public AnimatableFloatValue getOuterRoundedness() {
        return this.outerRoundedness;
    }

    public AnimatableFloatValue getPoints() {
        return this.points;
    }

    public AnimatableValue getPosition() {
        return this.position;
    }

    public AnimatableFloatValue getRotation() {
        return this.rotation;
    }

    public Type getType() {
        return this.type;
    }

    @Override // com.airbnb.lottie.model.content.ContentModel
    public final Content toContent(LottieDrawable lottieDrawable, LottieComposition lottieComposition, BaseLayer baseLayer) {
        PolystarContent polystarContent = new PolystarContent();
        polystarContent.path = new Path();
        polystarContent.lastSegmentPath = new Path();
        polystarContent.lastSegmentPathMeasure = new PathMeasure();
        polystarContent.lastSegmentPosition = new float[2];
        polystarContent.trimPaths = new CompoundTrimPathContent();
        polystarContent.lottieDrawable = lottieDrawable;
        polystarContent.name = getName();
        Type type = getType();
        polystarContent.type = type;
        polystarContent.hidden = this.hidden;
        polystarContent.isReversed = this.isReversed;
        FloatKeyframeAnimation floatKeyframeAnimationCreateAnimation = getPoints().createAnimation();
        polystarContent.pointsAnimation = floatKeyframeAnimationCreateAnimation;
        BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation = getPosition().createAnimation();
        polystarContent.positionAnimation = baseKeyframeAnimationCreateAnimation;
        FloatKeyframeAnimation floatKeyframeAnimationCreateAnimation2 = getRotation().createAnimation();
        polystarContent.rotationAnimation = floatKeyframeAnimationCreateAnimation2;
        FloatKeyframeAnimation floatKeyframeAnimationCreateAnimation3 = getOuterRadius().createAnimation();
        polystarContent.outerRadiusAnimation = floatKeyframeAnimationCreateAnimation3;
        FloatKeyframeAnimation floatKeyframeAnimationCreateAnimation4 = getOuterRoundedness().createAnimation();
        polystarContent.outerRoundednessAnimation = floatKeyframeAnimationCreateAnimation4;
        Type type2 = Type.STAR;
        if (type == type2) {
            polystarContent.innerRadiusAnimation = getInnerRadius().createAnimation();
            polystarContent.innerRoundednessAnimation = getInnerRoundedness().createAnimation();
        } else {
            polystarContent.innerRadiusAnimation = null;
            polystarContent.innerRoundednessAnimation = null;
        }
        baseLayer.addAnimation(floatKeyframeAnimationCreateAnimation);
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation);
        baseLayer.addAnimation(floatKeyframeAnimationCreateAnimation2);
        baseLayer.addAnimation(floatKeyframeAnimationCreateAnimation3);
        baseLayer.addAnimation(floatKeyframeAnimationCreateAnimation4);
        if (type == type2) {
            baseLayer.addAnimation(polystarContent.innerRadiusAnimation);
            baseLayer.addAnimation(polystarContent.innerRoundednessAnimation);
        }
        floatKeyframeAnimationCreateAnimation.addUpdateListener(polystarContent);
        baseKeyframeAnimationCreateAnimation.addUpdateListener(polystarContent);
        floatKeyframeAnimationCreateAnimation2.addUpdateListener(polystarContent);
        floatKeyframeAnimationCreateAnimation3.addUpdateListener(polystarContent);
        floatKeyframeAnimationCreateAnimation4.addUpdateListener(polystarContent);
        if (type != type2) {
            VarHandle.storeStoreFence();
            return polystarContent;
        }
        polystarContent.innerRadiusAnimation.addUpdateListener(polystarContent);
        polystarContent.innerRoundednessAnimation.addUpdateListener(polystarContent);
        VarHandle.storeStoreFence();
        return polystarContent;
    }
}
