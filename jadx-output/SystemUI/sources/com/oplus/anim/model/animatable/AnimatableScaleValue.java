package com.oplus.anim.model.animatable;

import com.oplus.anim.animation.keyframe.BaseKeyframeAnimation;
import com.oplus.anim.animation.keyframe.ScaleKeyframeAnimation;
import com.oplus.anim.value.ScaleXY;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AnimatableScaleValue extends BaseAnimatableValue {
    @Override // com.oplus.anim.model.animatable.AnimatableValue
    public final BaseKeyframeAnimation createAnimation() {
        ScaleKeyframeAnimation scaleKeyframeAnimation = new ScaleKeyframeAnimation(this.keyframes);
        scaleKeyframeAnimation.scaleXY = new ScaleXY();
        VarHandle.storeStoreFence();
        return scaleKeyframeAnimation;
    }

    @Override // com.oplus.anim.model.animatable.BaseAnimatableValue, com.oplus.anim.model.animatable.AnimatableValue
    public /* bridge */ /* synthetic */ List getKeyframes() {
        return super.getKeyframes();
    }
}
