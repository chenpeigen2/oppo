package com.oplus.anim.model.animatable;

import android.graphics.Path;
import com.oplus.anim.animation.keyframe.ShapeKeyframeAnimation;
import com.oplus.anim.model.content.ShapeData;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AnimatableShapeValue extends BaseAnimatableValue {
    @Override // com.oplus.anim.model.animatable.AnimatableValue
    public final ShapeKeyframeAnimation createAnimation() {
        ShapeKeyframeAnimation shapeKeyframeAnimation = new ShapeKeyframeAnimation(this.keyframes);
        ShapeData shapeData = new ShapeData();
        shapeData.curves = new ArrayList();
        VarHandle.storeStoreFence();
        shapeKeyframeAnimation.tempShapeData = shapeData;
        shapeKeyframeAnimation.tempPath = new Path();
        VarHandle.storeStoreFence();
        return shapeKeyframeAnimation;
    }

    @Override // com.oplus.anim.model.animatable.BaseAnimatableValue, com.oplus.anim.model.animatable.AnimatableValue
    public /* bridge */ /* synthetic */ List getKeyframes() {
        return super.getKeyframes();
    }
}
