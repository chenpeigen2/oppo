package com.oplus.keyguard;

import android.animation.ValueAnimator;
import android.os.SystemClock;
import com.oplus.anim.EffectiveAnimationView;
import kotlin.jvm.internal.Ref$LongRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusLockIconViewControllerExImpl$updateFrameAnimation$1$2$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ Ref$LongRef $loopLastUpdateTime;
    public /* synthetic */ EffectiveAnimationView $view;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        Ref$LongRef ref$LongRef = this.$loopLastUpdateTime;
        if (jUptimeMillis - ref$LongRef.element >= 33) {
            ref$LongRef.element = jUptimeMillis;
            this.$view.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }
}
