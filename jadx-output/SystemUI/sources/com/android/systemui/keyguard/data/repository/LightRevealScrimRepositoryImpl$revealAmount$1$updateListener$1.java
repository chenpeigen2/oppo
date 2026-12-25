package com.android.systemui.keyguard.data.repository;

import androidx.core.animation.Animator;
import androidx.core.animation.ValueAnimator;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LightRevealScrimRepositoryImpl$revealAmount$1$updateListener$1 implements Animator.AnimatorUpdateListener {
    public /* synthetic */ ProducerScope $$this$callbackFlow;
    public /* synthetic */ LightRevealScrimRepositoryImpl this$0;

    @Override // androidx.core.animation.Animator.AnimatorUpdateListener
    public final void onAnimationUpdate(Animator animator) {
        Float f = (Float) ((ValueAnimator) animator).getAnimatedValue();
        float fFloatValue = f.floatValue();
        this.$$this$callbackFlow.mo11133trySendJP2dKIU(f);
        if (fFloatValue <= 0.0f || fFloatValue >= 1.0f) {
            this.this$0.scrimLogger.d(LightRevealScrimRepositoryImpl.Companion.getTAG(), "revealAmount", f);
        }
    }
}
