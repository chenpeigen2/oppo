package com.android.wm.shell.pip2.tv;

import android.animation.ValueAnimator;
import android.graphics.Rect;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class TvPipTransition$$ExternalSyntheticLambda7 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ TvPipTransition f$0;
    public /* synthetic */ Rect f$1;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f$0.lambda$startEnterAnimation$1(this.f$1, valueAnimator);
    }
}
