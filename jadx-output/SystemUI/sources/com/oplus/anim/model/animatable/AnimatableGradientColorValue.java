package com.oplus.anim.model.animatable;

import com.oplus.anim.animation.keyframe.BaseKeyframeAnimation;
import com.oplus.anim.animation.keyframe.GradientColorKeyframeAnimation;
import com.oplus.anim.model.content.GradientColor;
import com.oplus.anim.value.Keyframe;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AnimatableGradientColorValue extends BaseAnimatableValue {
    @Override // com.oplus.anim.model.animatable.AnimatableValue
    public final BaseKeyframeAnimation createAnimation() {
        List list = this.keyframes;
        GradientColorKeyframeAnimation gradientColorKeyframeAnimation = new GradientColorKeyframeAnimation(list);
        GradientColor gradientColor = (GradientColor) ((Keyframe) list.get(0)).startValue;
        int size = gradientColor != null ? gradientColor.getSize() : 0;
        gradientColorKeyframeAnimation.gradientColor = new GradientColor(new int[size], new float[size]);
        VarHandle.storeStoreFence();
        return gradientColorKeyframeAnimation;
    }

    @Override // com.oplus.anim.model.animatable.BaseAnimatableValue, com.oplus.anim.model.animatable.AnimatableValue
    public /* bridge */ /* synthetic */ List getKeyframes() {
        return super.getKeyframes();
    }
}
