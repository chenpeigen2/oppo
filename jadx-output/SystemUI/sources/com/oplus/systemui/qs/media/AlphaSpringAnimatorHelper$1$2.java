package com.oplus.systemui.qs.media;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AlphaSpringAnimatorHelper$1$2 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ AlphaSpringAnimatorHelper this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        AlphaSpringAnimatorHelper alphaSpringAnimatorHelper = this.this$0;
        alphaSpringAnimatorHelper.currentAlphaProgress = RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
        AlphaSpringAnimatorHelper.access$updateLottieViewAlpha(alphaSpringAnimatorHelper);
    }
}
