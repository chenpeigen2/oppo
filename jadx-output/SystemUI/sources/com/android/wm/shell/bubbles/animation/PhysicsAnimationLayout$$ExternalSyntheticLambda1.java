package com.android.wm.shell.bubbles.animation;

import android.view.View;
import androidx.dynamicanimation.animation.DynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class PhysicsAnimationLayout$$ExternalSyntheticLambda1 implements DynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ PhysicsAnimationLayout f$0;
    public /* synthetic */ View f$1;
    public /* synthetic */ DynamicAnimation.ViewProperty f$2;

    @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(DynamicAnimation dynamicAnimation, float f, float f2) {
        this.f$0.lambda$setUpAnimationForChild$1(this.f$1, this.f$2, dynamicAnimation, f, f2);
    }
}
