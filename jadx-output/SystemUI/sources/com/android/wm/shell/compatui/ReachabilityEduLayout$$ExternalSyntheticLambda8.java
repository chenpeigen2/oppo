package com.android.wm.shell.compatui;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ReachabilityEduLayout$$ExternalSyntheticLambda8 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ BiConsumer f$0;
    public /* synthetic */ FrameLayout.LayoutParams f$1;
    public /* synthetic */ View f$2;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ReachabilityEduLayout.lambda$marginAnimator$0(this.f$0, this.f$1, this.f$2, valueAnimator);
    }
}
