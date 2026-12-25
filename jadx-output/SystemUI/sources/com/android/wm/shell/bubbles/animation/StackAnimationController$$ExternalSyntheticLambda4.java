package com.android.wm.shell.bubbles.animation;

import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringForce;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StackAnimationController$$ExternalSyntheticLambda4 implements DynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ StackAnimationController f$0;
    public /* synthetic */ DynamicAnimation.ViewProperty f$1;
    public /* synthetic */ SpringForce f$2;
    public /* synthetic */ Float f$3;
    public /* synthetic */ float f$4;
    public /* synthetic */ float f$5;

    @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        this.f$0.lambda$flingThenSpringFirstBubbleWithStackFollowing$0(this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, dynamicAnimation, z, f, f2);
    }
}
