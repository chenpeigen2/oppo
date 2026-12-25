package com.android.wm.shell.bubbles.animation;

import androidx.dynamicanimation.animation.DynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StackAnimationController$$ExternalSyntheticLambda2 implements DynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ StackAnimationController f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Runnable[] f$2;

    @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        this.f$0.lambda$springFirstBubbleWithStackFollowing$2(this.f$1, this.f$2, dynamicAnimation, z, f, f2);
    }
}
