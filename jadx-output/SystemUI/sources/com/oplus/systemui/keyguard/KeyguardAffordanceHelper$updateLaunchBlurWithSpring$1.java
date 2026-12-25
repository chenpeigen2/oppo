package com.oplus.systemui.keyguard;

import com.oplus.systemui.keyguard.KeyguardAffordanceHelper;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardAffordanceHelper$updateLaunchBlurWithSpring$1 implements Runnable {
    public /* synthetic */ float $absTranslation;
    public /* synthetic */ KeyguardAffordanceHelper.LaunchBlurSpringMode $mode;
    public /* synthetic */ KeyguardAffordanceHelper this$0;

    @Override // java.lang.Runnable
    public final void run() {
        KeyguardAffordanceHelper.access$getOrCreateAndConfigLaunchBlurSpring(this.this$0, this.$mode).animateToFinalPosition(RangesKt___RangesKt.coerceIn(this.$absTranslation / this.this$0.getMaxDragDistancePx(), 0.0f, 1.0f));
    }
}
