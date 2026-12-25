package com.android.systemui.statusbar.phone;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.wmshell.BubblesManager;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StatusBarNotificationActivityStarter$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StatusBarNotificationActivityStarter f$0;
    public /* synthetic */ NotificationEntry f$1;

    public /* synthetic */ StatusBarNotificationActivityStarter$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                StatusBarNotificationActivityStarter statusBarNotificationActivityStarter = this.f$0;
                NotificationEntry notificationEntry = this.f$1;
                Optional optional = statusBarNotificationActivityStarter.mBubblesManagerOptional;
                StatusBarNotificationActivityStarter$$ExternalSyntheticLambda6 statusBarNotificationActivityStarter$$ExternalSyntheticLambda6 = new StatusBarNotificationActivityStarter$$ExternalSyntheticLambda6();
                statusBarNotificationActivityStarter$$ExternalSyntheticLambda6.f$0 = notificationEntry;
                VarHandle.storeStoreFence();
                optional.ifPresent(statusBarNotificationActivityStarter$$ExternalSyntheticLambda6);
                statusBarNotificationActivityStarter.mHeadsUpManager.removeNotification(notificationEntry.getKey(), true, "onNotificationBubbleIconClicked");
                break;
            default:
                StatusBarNotificationActivityStarter statusBarNotificationActivityStarter2 = this.f$0;
                NotificationEntry notificationEntry2 = this.f$1;
                BubblesManager bubblesManager = (BubblesManager) statusBarNotificationActivityStarter2.mBubblesManagerOptional.get();
                bubblesManager.mBubbles.expandStackAndSelectBubble(bubblesManager.notifToBubbleEntry(notificationEntry2));
                statusBarNotificationActivityStarter2.mShadeController.collapseShade();
                break;
        }
    }
}
