package com.android.systemui.statusbar.notification.stack;

import com.android.internal.jank.InteractionJankMonitor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class NotificationStackScrollLayout$$ExternalSyntheticLambda4 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationStackScrollLayout f$0;

    public /* synthetic */ NotificationStackScrollLayout$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        NotificationStackScrollLayout notificationStackScrollLayout = this.f$0;
        switch (i) {
            case 0:
                int i2 = NotificationStackScrollLayout.$r8$clinit;
                notificationStackScrollLayout.animateScroll();
                break;
            case 1:
                notificationStackScrollLayout.mFlingAfterUpEvent = false;
                InteractionJankMonitor.getInstance().end(2);
                NotificationStackScrollLayoutController notificationStackScrollLayoutController = notificationStackScrollLayout.mController;
                if (notificationStackScrollLayoutController != null && notificationStackScrollLayoutController.getExt() != null) {
                    notificationStackScrollLayout.mController.getExt().endScrollNotificationList(true);
                }
                notificationStackScrollLayout.setFinishScrollingCallback(null);
                notificationStackScrollLayout.tryResetOverscrollTop();
                break;
            case 2:
                notificationStackScrollLayout.mExt.setOverScrollerInterpolatorOverride(null);
                notificationStackScrollLayout.setFinishScrollingCallback(null);
                notificationStackScrollLayout.tryResetOverscrollTop();
                break;
            default:
                notificationStackScrollLayout.mExt.setOverScrollerInterpolatorOverride(null);
                notificationStackScrollLayout.setFinishScrollingCallback(null);
                notificationStackScrollLayout.tryResetOverscrollTop();
                break;
        }
    }
}
