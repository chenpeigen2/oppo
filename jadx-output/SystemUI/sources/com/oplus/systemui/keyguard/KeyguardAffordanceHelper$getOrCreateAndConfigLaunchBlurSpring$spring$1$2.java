package com.oplus.systemui.keyguard;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyguardAffordanceHelper$getOrCreateAndConfigLaunchBlurSpring$spring$1$2 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ KeyguardAffordanceHelper this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        this.this$0.currentLaunchBlurRatio = RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
    }
}
