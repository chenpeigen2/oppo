package com.android.wm.shell.common.split;

import android.animation.ValueAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SplitLayout$$ExternalSyntheticLambda9 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ SplitLayout f$0;
    public /* synthetic */ boolean f$1;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f$0.lambda$flingDividerPosition$8(this.f$1, valueAnimator);
    }
}
