package com.oplus.systemui.qs.base.temporarilyinfo;

import android.animation.ValueAnimator;
import android.view.ViewGroup;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class TemporarilyInfoManager$animateShow$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ TemporarilyInfoView $localShownTextView;
    public /* synthetic */ TemporarilyInfoManager this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        TemporarilyInfoView temporarilyInfoView = this.$localShownTextView;
        if (temporarilyInfoView != null) {
            temporarilyInfoView.setAlpha(fFloatValue);
            return;
        }
        ViewGroup statusBarContainerView = this.this$0.getStatusBarContainerView();
        if (statusBarContainerView != null) {
            statusBarContainerView.setTransitionAlpha(fFloatValue);
        }
        ViewGroup qsQuickEntranceContainerView = this.this$0.getQsQuickEntranceContainerView();
        if (qsQuickEntranceContainerView != null) {
            qsQuickEntranceContainerView.setTransitionAlpha(fFloatValue);
        }
        ViewGroup privacyContainerView = this.this$0.getPrivacyContainerView();
        if (privacyContainerView != null) {
            privacyContainerView.setTransitionAlpha(fFloatValue);
        }
    }
}
