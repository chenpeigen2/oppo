package com.android.systemui.assist.ui;

import android.animation.ValueAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DefaultUiController$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ DefaultUiController f$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        DefaultUiController defaultUiController = this.f$0;
        int i = DefaultUiController.$r8$clinit;
        defaultUiController.setProgressInternal(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
