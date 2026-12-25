package com.android.wm.shell.shared.startingsurface;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import com.android.wm.shell.shared.startingsurface.SplashScreenExitAnimationUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class SplashScreenExitAnimationUtils$$ExternalSyntheticLambda1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ int f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ ViewGroup f$2;
    public /* synthetic */ float f$3;
    public /* synthetic */ float f$4;
    public /* synthetic */ int f$5;
    public /* synthetic */ int f$6;
    public /* synthetic */ SplashScreenExitAnimationUtils.RadialVanishAnimation f$7;
    public /* synthetic */ SplashScreenExitAnimationUtils.ShiftUpAnimation f$8;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        SplashScreenExitAnimationUtils.lambda$createRadialVanishSlideUpAnimator$0(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, this.f$8, valueAnimator);
    }
}
