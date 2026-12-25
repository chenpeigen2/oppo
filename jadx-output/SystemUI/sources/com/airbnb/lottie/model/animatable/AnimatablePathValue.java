package com.airbnb.lottie.model.animatable;

import android.graphics.PathMeasure;
import android.graphics.PointF;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.PathKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.PointKeyframeAnimation;
import com.airbnb.lottie.value.Keyframe;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AnimatablePathValue implements AnimatableValue {
    public List keyframes;

    @Override // com.airbnb.lottie.model.animatable.AnimatableValue
    public final BaseKeyframeAnimation createAnimation() {
        boolean zIsStatic = ((Keyframe) ((ArrayList) this.keyframes).get(0)).isStatic();
        List list = this.keyframes;
        if (zIsStatic) {
            return new PointKeyframeAnimation(list);
        }
        PathKeyframeAnimation pathKeyframeAnimation = new PathKeyframeAnimation(list);
        pathKeyframeAnimation.point = new PointF();
        pathKeyframeAnimation.pos = new float[2];
        pathKeyframeAnimation.tangent = new float[2];
        pathKeyframeAnimation.pathMeasure = new PathMeasure();
        VarHandle.storeStoreFence();
        return pathKeyframeAnimation;
    }

    @Override // com.airbnb.lottie.model.animatable.AnimatableValue
    public List<Keyframe> getKeyframes() {
        return this.keyframes;
    }

    @Override // com.airbnb.lottie.model.animatable.AnimatableValue
    public final boolean isStatic() {
        return ((ArrayList) this.keyframes).size() == 1 && ((Keyframe) ((ArrayList) this.keyframes).get(0)).isStatic();
    }
}
