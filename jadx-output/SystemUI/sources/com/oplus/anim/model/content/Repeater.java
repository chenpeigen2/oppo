package com.oplus.anim.model.content;

import android.graphics.Matrix;
import android.graphics.Path;
import com.oplus.anim.EffectiveAnimationComposition;
import com.oplus.anim.EffectiveAnimationDrawable;
import com.oplus.anim.animation.content.Content;
import com.oplus.anim.animation.content.RepeaterContent;
import com.oplus.anim.animation.keyframe.BaseKeyframeAnimation;
import com.oplus.anim.animation.keyframe.FloatKeyframeAnimation;
import com.oplus.anim.animation.keyframe.TransformKeyframeAnimation;
import com.oplus.anim.model.animatable.AnimatableFloatValue;
import com.oplus.anim.model.animatable.AnimatableTransform;
import com.oplus.anim.model.layer.BaseLayer;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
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

    @Override // com.oplus.anim.model.content.ContentModel
    public final Content toContent(EffectiveAnimationDrawable effectiveAnimationDrawable, EffectiveAnimationComposition effectiveAnimationComposition, BaseLayer baseLayer) {
        RepeaterContent repeaterContent = new RepeaterContent();
        repeaterContent.matrix = new Matrix();
        repeaterContent.path = new Path();
        repeaterContent.effectiveDrawable = effectiveAnimationDrawable;
        repeaterContent.layer = baseLayer;
        repeaterContent.name = getName();
        repeaterContent.hidden = this.hidden;
        BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation = getCopies().createAnimation();
        repeaterContent.copies = (FloatKeyframeAnimation) baseKeyframeAnimationCreateAnimation;
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation);
        baseKeyframeAnimationCreateAnimation.addUpdateListener(repeaterContent);
        BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation2 = getOffset().createAnimation();
        repeaterContent.offset = (FloatKeyframeAnimation) baseKeyframeAnimationCreateAnimation2;
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation2);
        baseKeyframeAnimationCreateAnimation2.addUpdateListener(repeaterContent);
        TransformKeyframeAnimation transformKeyframeAnimationCreateAnimation = getTransform().createAnimation();
        repeaterContent.transform = transformKeyframeAnimationCreateAnimation;
        transformKeyframeAnimationCreateAnimation.addAnimationsToLayer(baseLayer);
        transformKeyframeAnimationCreateAnimation.addListener(repeaterContent);
        VarHandle.storeStoreFence();
        return repeaterContent;
    }
}
