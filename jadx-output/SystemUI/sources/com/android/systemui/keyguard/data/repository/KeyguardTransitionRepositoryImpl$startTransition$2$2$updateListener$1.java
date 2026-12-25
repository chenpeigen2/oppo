package com.android.systemui.keyguard.data.repository;

import android.animation.ValueAnimator;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.shared.model.TransitionInfo;
import com.android.systemui.keyguard.shared.model.TransitionState;
import com.android.systemui.keyguard.shared.model.TransitionStep;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardTransitionRepositoryImpl$startTransition$2$2$updateListener$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ TransitionInfo $info;
    public /* synthetic */ KeyguardTransitionRepositoryImpl this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        KeyguardState from = this.$info.getFrom();
        KeyguardState keyguardState = KeyguardState.LOCKSCREEN;
        if ((from != keyguardState || this.$info.getTo() != KeyguardState.GONE) && (this.$info.getFrom() != KeyguardState.DOZING || this.$info.getTo() != keyguardState)) {
            this.this$0.emitTransition(new TransitionStep(this.$info, ((Float) valueAnimator.getAnimatedValue()).floatValue(), TransitionState.RUNNING), false);
            return;
        }
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        if (fFloatValue < 0.05f || fFloatValue > 0.95f) {
            this.this$0.emitTransition(new TransitionStep(this.$info, fFloatValue, TransitionState.RUNNING), false);
        }
    }
}
