package com.android.systemui.biometrics;

import android.animation.ValueAnimator;
import android.util.Log;
import android.view.WindowManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AuthContainerView$$ExternalSyntheticLambda7 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ AuthContainerView f$0;
    public /* synthetic */ boolean f$1;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        AuthContainerView authContainerView = this.f$0;
        if (this.f$1) {
            return;
        }
        if (authContainerView.mWindowManager == null || authContainerView.getViewRootImpl() == null) {
            Log.w("AuthContainerView", "skip updateViewLayout() for dim animation.");
            return;
        }
        WindowManager.LayoutParams layoutParams = authContainerView.getViewRootImpl().mWindowAttributes;
        layoutParams.dimAmount = (1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue()) * authContainerView.mBackgroundDimAcount;
        authContainerView.mWindowManager.updateViewLayout(authContainerView, layoutParams);
    }
}
