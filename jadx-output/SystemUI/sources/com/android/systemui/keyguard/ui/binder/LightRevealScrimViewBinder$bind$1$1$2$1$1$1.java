package com.android.systemui.keyguard.ui.binder;

import android.animation.ValueAnimator;
import com.android.systemui.statusbar.LightRevealScrim;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LightRevealScrimViewBinder$bind$1$1$2$1$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ LightRevealScrim $revealScrim;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.$revealScrim.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
