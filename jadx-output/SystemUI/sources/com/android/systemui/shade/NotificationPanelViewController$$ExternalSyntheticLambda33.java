package com.android.systemui.shade;

import android.animation.ValueAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationPanelViewController$$ExternalSyntheticLambda33 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ NotificationPanelViewController f$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f$0.setOverExpansionInternal(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
