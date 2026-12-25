package com.oplus.systemui.keyguard.gradientmask.view;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class GradientBlurImageView$ensureAnimation$1$2 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ GradientBlurImageView this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        if (z) {
            return;
        }
        GradientBlurImageView gradientBlurImageView = this.this$0;
        gradientBlurImageView.setVisibility((f <= 0.0f || !gradientBlurImageView.isAvailable) ? 8 : 0);
    }
}
