package com.oplus.systemui.notification.interruption.fullscreenbanner;

import android.animation.ValueAnimator;
import android.view.animation.Interpolator;
import com.oplusos.systemui.common.util.ThreadManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class FullScreenBannerHelper$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ FullScreenBannerHelper f$0;
    public /* synthetic */ Runnable[] f$1;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        FullScreenBannerHelper fullScreenBannerHelper = this.f$0;
        Runnable[] runnableArr = this.f$1;
        Interpolator interpolator = FullScreenBannerHelper.INTERPOLATOR_BANNER_MOVE;
        if (valueAnimator.getAnimatedFraction() <= 0.8f || !fullScreenBannerHelper.mShouldDoCallBackInMidAnimation) {
            return;
        }
        if (runnableArr.length != 0) {
            for (Runnable runnable : runnableArr) {
                ThreadManager.getInstance().getThreadHandler().post(runnable);
            }
        }
        fullScreenBannerHelper.mShouldDoCallBackInMidAnimation = false;
    }
}
