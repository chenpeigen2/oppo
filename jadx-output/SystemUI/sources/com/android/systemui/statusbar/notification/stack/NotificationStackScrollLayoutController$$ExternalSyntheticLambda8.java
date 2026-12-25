package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.statusbar.notification.init.NotificationsController;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class NotificationStackScrollLayoutController$$ExternalSyntheticLambda8 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ NotificationStackScrollLayoutController$$ExternalSyntheticLambda8(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                NotificationStackScrollLayoutController notificationStackScrollLayoutController = (NotificationStackScrollLayoutController) obj;
                boolean z = NotificationStackScrollLayoutController.DEBUG;
                NotificationStackScrollLayoutController$$ExternalSyntheticLambda8 notificationStackScrollLayoutController$$ExternalSyntheticLambda8 = new NotificationStackScrollLayoutController$$ExternalSyntheticLambda8(1);
                notificationStackScrollLayoutController$$ExternalSyntheticLambda8.f$0 = notificationStackScrollLayoutController;
                VarHandle.storeStoreFence();
                notificationStackScrollLayoutController.mView.postDelayed(notificationStackScrollLayoutController$$ExternalSyntheticLambda8, 200L);
                break;
            case 1:
                ((NotificationStackScrollLayoutController) obj).mShadeController.animateCollapseShade(0);
                break;
            default:
                ((NotificationsController) obj).resetUserExpandedStates();
                break;
        }
    }
}
