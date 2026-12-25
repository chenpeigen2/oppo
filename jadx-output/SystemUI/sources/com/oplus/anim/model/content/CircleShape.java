package com.oplus.anim.model.content;

import android.graphics.Path;
import com.oplus.anim.EffectiveAnimationComposition;
import com.oplus.anim.EffectiveAnimationDrawable;
import com.oplus.anim.animation.content.CompoundTrimPathContent;
import com.oplus.anim.animation.content.Content;
import com.oplus.anim.animation.content.EllipseContent;
import com.oplus.anim.animation.keyframe.BaseKeyframeAnimation;
import com.oplus.anim.animation.keyframe.PointKeyframeAnimation;
import com.oplus.anim.model.animatable.AnimatablePointValue;
import com.oplus.anim.model.animatable.AnimatableValue;
import com.oplus.anim.model.layer.BaseLayer;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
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

    @Override // com.oplus.anim.model.content.ContentModel
    public final Content toContent(EffectiveAnimationDrawable effectiveAnimationDrawable, EffectiveAnimationComposition effectiveAnimationComposition, BaseLayer baseLayer) {
        EllipseContent ellipseContent = new EllipseContent();
        ellipseContent.path = new Path();
        ellipseContent.trimPaths = new CompoundTrimPathContent();
        ellipseContent.name = getName();
        ellipseContent.effectiveDrawable = effectiveAnimationDrawable;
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
