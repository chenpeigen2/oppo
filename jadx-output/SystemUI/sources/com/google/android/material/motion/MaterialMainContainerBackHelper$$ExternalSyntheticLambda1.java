package com.google.android.material.motion;

import android.animation.ValueAnimator;
import com.google.android.material.internal.ClippableRoundedCornerLayout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MaterialMainContainerBackHelper$$ExternalSyntheticLambda1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ ClippableRoundedCornerLayout f$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f$0.updateCornerRadii((float[]) valueAnimator.getAnimatedValue());
    }
}
