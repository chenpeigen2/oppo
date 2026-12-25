package com.oplus.systemui.notification.lockscreen.notification;

import android.util.Log;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class CapsuleNotificationContainerView$showCapsule$6$2 implements Runnable {
    public /* synthetic */ CapsuleNotificationCardView $hiddenView;
    public /* synthetic */ CapsuleNotificationCardView $shownView;
    public /* synthetic */ CapsuleNotificationContainerView this$0;

    @Override // java.lang.Runnable
    public final void run() {
        CapsuleNotificationContainerView capsuleNotificationContainerView = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "CapsuleNotificationContainerView-->".concat("showCapsule step3 finishedPrepareTransform:" + capsuleNotificationContainerView.parentItemView));
        }
        this.$hiddenView.setVisibility(8);
        this.$shownView.updateColor();
        this.this$0.currentView = this.$shownView;
        this.this$0.handlePendingTaskIfNeed();
        CapsuleNotificationContainerView capsuleNotificationContainerView2 = this.this$0;
        CapsuleNotificationCardView capsuleNotificationCardView = this.$hiddenView;
        this.$shownView.clearAnimBlur();
        capsuleNotificationCardView.setVisibility(8);
        capsuleNotificationContainerView2.removeView(capsuleNotificationCardView);
    }
}
