package com.oplus.anim.model.content;

import android.graphics.Path;
import com.oplus.anim.EffectiveAnimationComposition;
import com.oplus.anim.EffectiveAnimationDrawable;
import com.oplus.anim.animation.content.CompoundTrimPathContent;
import com.oplus.anim.animation.content.Content;
import com.oplus.anim.animation.content.PolystarContent;
import com.oplus.anim.animation.keyframe.BaseKeyframeAnimation;
import com.oplus.anim.animation.keyframe.FloatKeyframeAnimation;
import com.oplus.anim.model.animatable.AnimatableFloatValue;
import com.oplus.anim.model.animatable.AnimatableValue;
import com.oplus.anim.model.layer.BaseLayer;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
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

    @Override // com.oplus.anim.model.content.ContentModel
    public final Content toContent(EffectiveAnimationDrawable effectiveAnimationDrawable, EffectiveAnimationComposition effectiveAnimationComposition, BaseLayer baseLayer) {
        PolystarContent polystarContent = new PolystarContent();
        polystarContent.path = new Path();
        polystarContent.trimPaths = new CompoundTrimPathContent();
        polystarContent.effectiveDrawable = effectiveAnimationDrawable;
        polystarContent.name = getName();
        Type type = getType();
        polystarContent.type = type;
        polystarContent.hidden = this.hidden;
        polystarContent.isReversed = this.isReversed;
        BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation = getPoints().createAnimation();
        polystarContent.pointsAnimation = (FloatKeyframeAnimation) baseKeyframeAnimationCreateAnimation;
        BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation2 = getPosition().createAnimation();
        polystarContent.positionAnimation = baseKeyframeAnimationCreateAnimation2;
        BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation3 = getRotation().createAnimation();
        polystarContent.rotationAnimation = (FloatKeyframeAnimation) baseKeyframeAnimationCreateAnimation3;
        BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation4 = getOuterRadius().createAnimation();
        polystarContent.outerRadiusAnimation = (FloatKeyframeAnimation) baseKeyframeAnimationCreateAnimation4;
        BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation5 = getOuterRoundedness().createAnimation();
        polystarContent.outerRoundednessAnimation = (FloatKeyframeAnimation) baseKeyframeAnimationCreateAnimation5;
        Type type2 = Type.STAR;
        if (type == type2) {
            polystarContent.innerRadiusAnimation = (FloatKeyframeAnimation) getInnerRadius().createAnimation();
            polystarContent.innerRoundednessAnimation = (FloatKeyframeAnimation) getInnerRoundedness().createAnimation();
        } else {
            polystarContent.innerRadiusAnimation = null;
            polystarContent.innerRoundednessAnimation = null;
        }
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation);
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation2);
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation3);
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation4);
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation5);
        if (type == type2) {
            baseLayer.addAnimation(polystarContent.innerRadiusAnimation);
            baseLayer.addAnimation(polystarContent.innerRoundednessAnimation);
        }
        baseKeyframeAnimationCreateAnimation.addUpdateListener(polystarContent);
        baseKeyframeAnimationCreateAnimation2.addUpdateListener(polystarContent);
        baseKeyframeAnimationCreateAnimation3.addUpdateListener(polystarContent);
        baseKeyframeAnimationCreateAnimation4.addUpdateListener(polystarContent);
        baseKeyframeAnimationCreateAnimation5.addUpdateListener(polystarContent);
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
