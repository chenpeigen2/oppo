package com.oplus.systemui.plugins.qs.util;

import android.animation.ValueAnimator;
import android.util.Property;
import com.oplus.systemui.plugins.qs.OplusQSRootView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class PropertyAnimator$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ Property f$0;
    public /* synthetic */ OplusQSRootView f$1;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f$0.set(this.f$1, (Float) valueAnimator.getAnimatedValue());
    }
}
