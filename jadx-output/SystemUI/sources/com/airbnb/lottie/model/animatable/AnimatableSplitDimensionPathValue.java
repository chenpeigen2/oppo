package com.airbnb.lottie.model.animatable;

import android.graphics.PointF;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.FloatKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.SplitDimensionPathKeyframeAnimation;
import com.airbnb.lottie.value.Keyframe;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AnimatableSplitDimensionPathValue implements AnimatableValue {
    public AnimatableFloatValue animatableXDimension;
    public AnimatableFloatValue animatableYDimension;

    @Override // com.airbnb.lottie.model.animatable.AnimatableValue
    public final BaseKeyframeAnimation createAnimation() {
        FloatKeyframeAnimation floatKeyframeAnimationCreateAnimation = this.animatableXDimension.createAnimation();
        FloatKeyframeAnimation floatKeyframeAnimationCreateAnimation2 = this.animatableYDimension.createAnimation();
        SplitDimensionPathKeyframeAnimation splitDimensionPathKeyframeAnimation = new SplitDimensionPathKeyframeAnimation(Collections.EMPTY_LIST);
        splitDimensionPathKeyframeAnimation.point = new PointF();
        splitDimensionPathKeyframeAnimation.pointWithCallbackValues = new PointF();
        splitDimensionPathKeyframeAnimation.xAnimation = floatKeyframeAnimationCreateAnimation;
        splitDimensionPathKeyframeAnimation.yAnimation = floatKeyframeAnimationCreateAnimation2;
        splitDimensionPathKeyframeAnimation.setProgress(splitDimensionPathKeyframeAnimation.getProgress());
        VarHandle.storeStoreFence();
        return splitDimensionPathKeyframeAnimation;
    }

    @Override // com.airbnb.lottie.model.animatable.AnimatableValue
    public List<Keyframe> getKeyframes() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // com.airbnb.lottie.model.animatable.AnimatableValue
    public final boolean isStatic() {
        return this.animatableXDimension.isStatic() && this.animatableYDimension.isStatic();
    }
}
