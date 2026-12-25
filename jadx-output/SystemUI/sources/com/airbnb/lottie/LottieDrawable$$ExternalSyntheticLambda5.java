package com.airbnb.lottie;

import android.animation.ValueAnimator;
import com.airbnb.lottie.model.layer.CompositionLayer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class LottieDrawable$$ExternalSyntheticLambda5 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ LottieDrawable f$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        LottieDrawable lottieDrawable = this.f$0;
        if (lottieDrawable.getAsyncUpdatesEnabled()) {
            lottieDrawable.invalidateSelf();
            return;
        }
        CompositionLayer compositionLayer = lottieDrawable.compositionLayer;
        if (compositionLayer != null) {
            compositionLayer.setProgress(lottieDrawable.animator.getAnimatedValueAbsolute());
        }
    }
}
