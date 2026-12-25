package com.android.keyguard;

import android.animation.ValueAnimator;
import android.opengl.GLSurfaceView;
import android.util.MathUtils;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import com.android.app.animation.Interpolators;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class KeyguardPINView$$ExternalSyntheticLambda1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ KeyguardPINView f$0;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        KeyguardPINView keyguardPINView = this.f$0;
        int i = KeyguardPINView.$r8$clinit;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        Interpolator interpolator = Interpolators.STANDARD_DECELERATE;
        Interpolator interpolator2 = Interpolators.LEGACY_DECELERATE;
        float interpolation = ((PathInterpolator) interpolator).getInterpolation(animatedFraction);
        View view = keyguardPINView.mBouncerMessageArea;
        float f = keyguardPINView.mYTrans;
        view.setTranslationY(f - (f * interpolation));
        keyguardPINView.mBouncerMessageArea.setAlpha(interpolation);
        int i2 = 0;
        while (true) {
            View[][] viewArr = keyguardPINView.mViews;
            if (i2 >= viewArr.length) {
                return;
            }
            for (GLSurfaceView gLSurfaceView : viewArr[i2]) {
                if (gLSurfaceView != 0) {
                    float interpolation2 = ((PathInterpolator) interpolator2).getInterpolation(MathUtils.constrain((animatedFraction - (i2 * 0.075f)) / (1.0f - (keyguardPINView.mViews.length * 0.075f)), 0.0f, 1.0f));
                    boolean z = gLSurfaceView instanceof NumPadAnimationListener;
                    if (!z) {
                        gLSurfaceView.setAlpha(interpolation2);
                    }
                    float f2 = (keyguardPINView.mYTransOffset * i2) + keyguardPINView.mYTrans;
                    gLSurfaceView.setTranslationY(f2 - (f2 * interpolation));
                    if (z) {
                        ((NumPadAnimationListener) gLSurfaceView).setProgress(interpolation2);
                    }
                }
            }
            i2++;
        }
    }
}
