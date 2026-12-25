package com.oplus.systemui.volume.anim;

import android.graphics.Rect;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SingleAppVolumeButtonAnimationController$flingThenSpring$2$1 implements DynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ Rect $draggableBounds;
    public /* synthetic */ float $endX;
    public /* synthetic */ Ref$FloatRef $endY;
    public /* synthetic */ float $flingAnimMaxY;
    public /* synthetic */ float $flingAnimMinY;
    public /* synthetic */ Function2 $onFlingComplete;
    public /* synthetic */ Ref$IntRef $successCount;
    public /* synthetic */ Ref$BooleanRef $yFlingStoppedByXBoundary;
    public /* synthetic */ SingleAppVolumeButtonAnimationController this$0;

    @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        SingleAppVolumeButtonAnimationController singleAppVolumeButtonAnimationController = this.this$0;
        if (!z || this.$yFlingStoppedByXBoundary.element) {
            float fCoerceIn = RangesKt___RangesKt.coerceIn(f, this.$flingAnimMinY, this.$flingAnimMaxY);
            Ref$FloatRef ref$FloatRef = this.$endY;
            ref$FloatRef.element = fCoerceIn;
            Ref$IntRef ref$IntRef = this.$successCount;
            Function2 function2 = this.$onFlingComplete;
            float f3 = this.$endX;
            int i = ref$IntRef.element + 1;
            ref$IntRef.element = i;
            if (i == 2 && function2 != null) {
                function2.invoke(Float.valueOf(f3), Float.valueOf(ref$FloatRef.element));
            }
            SpringAnimation springAnimation = new SpringAnimation(singleAppVolumeButtonAnimationController.view, DynamicAnimation.Y, fCoerceIn);
            Rect rect = this.$draggableBounds;
            SpringForce springForce = new SpringForce(fCoerceIn);
            springForce.setStiffness(singleAppVolumeButtonAnimationController.springStiffness);
            springForce.setDampingRatio(singleAppVolumeButtonAnimationController.springDamping);
            springAnimation.setSpring(springForce);
            springAnimation.setMaxValue(rect.bottom);
            springAnimation.setMinValue(rect.top);
            springAnimation.setStartVelocity(f2);
            springAnimation.start();
            singleAppVolumeButtonAnimationController.springAnimationY = springAnimation;
        }
    }
}
