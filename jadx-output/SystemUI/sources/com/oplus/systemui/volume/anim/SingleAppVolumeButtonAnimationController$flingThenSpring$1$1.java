package com.oplus.systemui.volume.anim;

import androidx.dynamicanimation.animation.DynamicAnimation;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SingleAppVolumeButtonAnimationController$flingThenSpring$1$1 implements DynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ float $flingAnimMaxX;
    public /* synthetic */ float $flingAnimMinX;
    public /* synthetic */ Ref$BooleanRef $yFlingStoppedByXBoundary;
    public /* synthetic */ SingleAppVolumeButtonAnimationController this$0;

    @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(DynamicAnimation dynamicAnimation, float f, float f2) {
        if (f >= this.$flingAnimMaxX || f <= this.$flingAnimMinX) {
            SingleAppVolumeButtonAnimationController.access$flingThenSpring$stopYFlingAndStartSpring(this.$yFlingStoppedByXBoundary, this.this$0);
        }
    }
}
