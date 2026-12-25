package com.android.systemui.statusbar.phone;

import com.android.systemui.statusbar.notification.collection.NotifCollection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class StatusBarNotificationActivityStarter$$ExternalSyntheticLambda5 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StatusBarNotificationActivityStarter f$0;
    public /* synthetic */ NotifCollection.FutureDismissal f$1;

    public /* synthetic */ StatusBarNotificationActivityStarter$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                StatusBarNotificationActivityStarter statusBarNotificationActivityStarter = this.f$0;
                NotifCollection.FutureDismissal futureDismissal = this.f$1;
                if (!((StatusBarNotificationPresenter) statusBarNotificationActivityStarter.mPresenter).isCollapsing()) {
                    futureDismissal.run();
                    break;
                } else {
                    statusBarNotificationActivityStarter.mShadeController.addPostCollapseAction(futureDismissal);
                    break;
                }
            default:
                StatusBarNotificationActivityStarter statusBarNotificationActivityStarter2 = this.f$0;
                NotifCollection.FutureDismissal futureDismissal2 = this.f$1;
                if (!((StatusBarNotificationPresenter) statusBarNotificationActivityStarter2.mPresenter).isCollapsing()) {
                    futureDismissal2.run();
                    break;
                } else {
                    statusBarNotificationActivityStarter2.mShadeController.addPostCollapseAction(futureDismissal2);
                    break;
                }
        }
    }
}
