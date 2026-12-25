package com.oplus.anim.model.content;

import com.oplus.anim.EffectiveAnimationComposition;
import com.oplus.anim.EffectiveAnimationDrawable;
import com.oplus.anim.animation.content.Content;
import com.oplus.anim.animation.content.RoundedCornersContent;
import com.oplus.anim.animation.keyframe.BaseKeyframeAnimation;
import com.oplus.anim.model.animatable.AnimatableFloatValue;
import com.oplus.anim.model.animatable.AnimatableValue;
import com.oplus.anim.model.layer.BaseLayer;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class RoundedCorners implements ContentModel {
    public AnimatableFloatValue cornerRadius;
    public String name;

    public AnimatableValue getCornerRadius() {
        return this.cornerRadius;
    }

    public String getName() {
        return this.name;
    }

    @Override // com.oplus.anim.model.content.ContentModel
    public final Content toContent(EffectiveAnimationDrawable effectiveAnimationDrawable, EffectiveAnimationComposition effectiveAnimationComposition, BaseLayer baseLayer) {
        RoundedCornersContent roundedCornersContent = new RoundedCornersContent();
        roundedCornersContent.lottieDrawable = effectiveAnimationDrawable;
        roundedCornersContent.name = getName();
        BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation = getCornerRadius().createAnimation();
        roundedCornersContent.roundedCorners = baseKeyframeAnimationCreateAnimation;
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation);
        baseKeyframeAnimationCreateAnimation.addUpdateListener(roundedCornersContent);
        VarHandle.storeStoreFence();
        return roundedCornersContent;
    }
}
