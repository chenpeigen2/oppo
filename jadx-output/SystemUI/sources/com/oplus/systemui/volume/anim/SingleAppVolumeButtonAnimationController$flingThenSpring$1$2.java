package com.oplus.systemui.volume.anim;

import android.graphics.Rect;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$IntRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SingleAppVolumeButtonAnimationController$flingThenSpring$1$2 implements DynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ Rect $draggableBounds;
    public /* synthetic */ float $endX;
    public /* synthetic */ Ref$FloatRef $endY;
    public /* synthetic */ Function2 $onFlingComplete;
    public /* synthetic */ Ref$IntRef $successCount;
    public /* synthetic */ float $targetX;
    public /* synthetic */ SingleAppVolumeButtonAnimationController this$0;

    @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        float f3 = this.$targetX;
        SingleAppVolumeButtonAnimationController singleAppVolumeButtonAnimationController = this.this$0;
        if (z) {
            return;
        }
        Ref$IntRef ref$IntRef = this.$successCount;
        Function2 function2 = this.$onFlingComplete;
        float f4 = this.$endX;
        Ref$FloatRef ref$FloatRef = this.$endY;
        int i = ref$IntRef.element + 1;
        ref$IntRef.element = i;
        if (i == 2 && function2 != null) {
            function2.invoke(Float.valueOf(f4), Float.valueOf(ref$FloatRef.element));
        }
        SpringAnimation springAnimation = new SpringAnimation(singleAppVolumeButtonAnimationController.view, DynamicAnimation.X, f3);
        Rect rect = this.$draggableBounds;
        SpringForce springForce = new SpringForce(f3);
        springForce.setStiffness(singleAppVolumeButtonAnimationController.springStiffness);
        springForce.setDampingRatio(singleAppVolumeButtonAnimationController.springDamping);
        springAnimation.setSpring(springForce);
        springAnimation.setMaxValue(rect.right);
        springAnimation.setMinValue(rect.left);
        springAnimation.setStartVelocity(f2);
        springAnimation.start();
        singleAppVolumeButtonAnimationController.springAnimationX = springAnimation;
    }
}
