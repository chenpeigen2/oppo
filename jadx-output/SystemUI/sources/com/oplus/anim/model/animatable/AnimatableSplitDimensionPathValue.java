package com.oplus.anim.model.animatable;

import android.graphics.PointF;
import com.oplus.anim.animation.keyframe.BaseKeyframeAnimation;
import com.oplus.anim.animation.keyframe.FloatKeyframeAnimation;
import com.oplus.anim.animation.keyframe.SplitDimensionPathKeyframeAnimation;
import com.oplus.anim.value.Keyframe;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AnimatableSplitDimensionPathValue implements AnimatableValue {
    public AnimatableFloatValue animatableXDimension;
    public AnimatableFloatValue animatableYDimension;

    @Override // com.oplus.anim.model.animatable.AnimatableValue
    public final BaseKeyframeAnimation createAnimation() {
        BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation = this.animatableXDimension.createAnimation();
        BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation2 = this.animatableYDimension.createAnimation();
        SplitDimensionPathKeyframeAnimation splitDimensionPathKeyframeAnimation = new SplitDimensionPathKeyframeAnimation(Collections.EMPTY_LIST);
        splitDimensionPathKeyframeAnimation.point = new PointF();
        splitDimensionPathKeyframeAnimation.pointWithCallbackValues = new PointF();
        splitDimensionPathKeyframeAnimation.xAnimation = (FloatKeyframeAnimation) baseKeyframeAnimationCreateAnimation;
        splitDimensionPathKeyframeAnimation.yAnimation = (FloatKeyframeAnimation) baseKeyframeAnimationCreateAnimation2;
        splitDimensionPathKeyframeAnimation.setProgress(splitDimensionPathKeyframeAnimation.getProgress());
        VarHandle.storeStoreFence();
        return splitDimensionPathKeyframeAnimation;
    }

    @Override // com.oplus.anim.model.animatable.AnimatableValue
    public List<Keyframe> getKeyframes() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // com.oplus.anim.model.animatable.AnimatableValue
    public final boolean isStatic() {
        return this.animatableXDimension.isStatic() && this.animatableYDimension.isStatic();
    }
}
