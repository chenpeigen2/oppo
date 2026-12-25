package com.oplus.systemui.keyguard;

import android.animation.ValueAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardAffordanceHelper$fling$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ KeyguardAffordanceHelper this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.this$0.mTranslation = ((Float) valueAnimator.getAnimatedValue()).floatValue();
    }
}
