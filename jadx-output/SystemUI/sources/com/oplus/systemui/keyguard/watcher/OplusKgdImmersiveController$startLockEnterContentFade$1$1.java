package com.oplus.systemui.keyguard.watcher;

import android.animation.ValueAnimator;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKgdImmersiveController$startLockEnterContentFade$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ int $myToken;
    public /* synthetic */ Function1 $setAlpha;
    public /* synthetic */ OplusKgdImmersiveController this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        if (this.$myToken == this.this$0.lockEnterContentFadeToken) {
            this.$setAlpha.invoke(Float.valueOf(RangesKt___RangesKt.coerceIn(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f, 1.0f)));
        }
    }
}
