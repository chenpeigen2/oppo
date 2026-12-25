package com.oplus.systemui.shade;

import android.animation.ValueAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NotificationPanelViewControllerExImp$createHeadUpSpringBackAnimation$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ NotificationPanelViewControllerExImp this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.this$0.ambientState.getExt().setHeadTrackingHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
        NotificationPanelViewControllerExImp notificationPanelViewControllerExImp = this.this$0;
        notificationPanelViewControllerExImp.setScaleForZoom(notificationPanelViewControllerExImp.ambientState.getTrackedHeadsUpRow(), this.this$0.ambientState.getExt().getHeadTrackingHeight(), this.this$0.ambientState.getExt().getMaxHeadsUpPullHeight());
        this.this$0.notificationStackScrollLayoutController.getView().requestChildrenUpdate$1();
    }
}
