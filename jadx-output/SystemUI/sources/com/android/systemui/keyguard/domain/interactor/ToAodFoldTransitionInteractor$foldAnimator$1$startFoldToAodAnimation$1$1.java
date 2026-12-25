package com.android.systemui.keyguard.domain.interactor;

import android.animation.ValueAnimator;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ToAodFoldTransitionInteractor$foldAnimator$1$startFoldToAodAnimation$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ ToAodFoldTransitionInteractor this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        KeyguardClockInteractor keyguardClockInteractor = this.this$0.keyguardClockInteractor;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        ClockController clock = keyguardClockInteractor.getClock();
        if (clock != null) {
            clock.getSmallClock().getAnimations().fold(animatedFraction);
            clock.getLargeClock().getAnimations().fold(animatedFraction);
        }
    }
}
