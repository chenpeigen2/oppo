package com.oplus.keyguard;

import android.animation.ValueAnimator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class VFXController$stopAnim$1 implements Runnable {
    public /* synthetic */ String $animation;
    public /* synthetic */ VFXController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        ValueAnimator valueAnimator;
        KeyguardVFXController$$ExternalSyntheticOutline0.m("stopAnim ", this.$animation, "KeyguardVFXController");
        if (!Intrinsics.areEqual(this.$animation, KeyguardVFXController.ANIMATION_URA) || (valueAnimator = this.this$0.mUnLockRippleAnimator) == null) {
            return;
        }
        valueAnimator.cancel();
    }
}
