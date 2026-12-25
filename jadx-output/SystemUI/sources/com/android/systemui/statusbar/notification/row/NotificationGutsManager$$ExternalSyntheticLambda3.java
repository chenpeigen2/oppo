package com.android.systemui.statusbar.notification.row;

import android.app.NotificationChannel;
import android.content.Intent;
import android.os.RemoteException;
import android.service.notification.StatusBarNotification;
import com.android.systemui.statusbar.notification.row.NotificationInfo;
import com.android.systemui.statusbar.phone.StatusBarNotificationPresenter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationGutsManager$$ExternalSyntheticLambda3 implements NotificationInfo.OnFeedbackClickListener, NotificationInfo.OnSettingsClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationGutsManager f$0;
    public /* synthetic */ NotificationGuts f$1;
    public /* synthetic */ StatusBarNotification f$2;
    public /* synthetic */ ExpandableNotificationRow f$3;

    public /* synthetic */ NotificationGutsManager$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationInfo.OnFeedbackClickListener
    public void onClick(Intent intent) {
        switch (this.$r8$classId) {
            case 0:
                NotificationGutsManager notificationGutsManager = this.f$0;
                NotificationGuts notificationGuts = this.f$1;
                StatusBarNotification statusBarNotification = this.f$2;
                ExpandableNotificationRow expandableNotificationRow = this.f$3;
                notificationGuts.resetFalsingCheck();
                notificationGutsManager.mUiEventLogger.log(NotificationFeedbackEvent.NOTIFICATION_FEEDBACK_CONVERSATION, statusBarNotification.getInstanceId());
                notificationGutsManager.mNotificationActivityStarter.startNotificationGutsIntent(intent, statusBarNotification.getUid(), expandableNotificationRow);
                break;
            case 1:
                NotificationGutsManager notificationGutsManager2 = this.f$0;
                NotificationGuts notificationGuts2 = this.f$1;
                StatusBarNotification statusBarNotification2 = this.f$2;
                ExpandableNotificationRow expandableNotificationRow2 = this.f$3;
                notificationGuts2.resetFalsingCheck();
                notificationGutsManager2.mUiEventLogger.log(NotificationFeedbackEvent.NOTIFICATION_FEEDBACK_BUNDLE, statusBarNotification2.getInstanceId());
                notificationGutsManager2.mNotificationActivityStarter.startNotificationGutsIntent(intent, statusBarNotification2.getUid(), expandableNotificationRow2);
                break;
            case 2:
                NotificationGutsManager notificationGutsManager3 = this.f$0;
                NotificationGuts notificationGuts3 = this.f$1;
                StatusBarNotification statusBarNotification3 = this.f$2;
                ExpandableNotificationRow expandableNotificationRow3 = this.f$3;
                notificationGuts3.resetFalsingCheck();
                notificationGutsManager3.mNotificationActivityStarter.startNotificationGutsIntent(intent, statusBarNotification3.getUid(), expandableNotificationRow3);
                break;
            default:
                NotificationGutsManager notificationGutsManager4 = this.f$0;
                NotificationGuts notificationGuts4 = this.f$1;
                StatusBarNotification statusBarNotification4 = this.f$2;
                ExpandableNotificationRow expandableNotificationRow4 = this.f$3;
                notificationGuts4.resetFalsingCheck();
                notificationGutsManager4.mNotificationActivityStarter.startNotificationGutsIntent(intent, statusBarNotification4.getUid(), expandableNotificationRow4);
                break;
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationInfo.OnSettingsClickListener
    public void onClick(NotificationChannel notificationChannel, int i) {
        NotificationGutsManager notificationGutsManager = this.f$0;
        NotificationGuts notificationGuts = this.f$1;
        StatusBarNotification statusBarNotification = this.f$2;
        ExpandableNotificationRow expandableNotificationRow = this.f$3;
        notificationGutsManager.mMetricsLogger.action(205);
        notificationGuts.resetFalsingCheck();
        StatusBarNotificationPresenter.AnonymousClass2 anonymousClass2 = notificationGutsManager.mOnSettingsClickListener;
        String key = statusBarNotification.getKey();
        anonymousClass2.getClass();
        try {
            anonymousClass2.this$0.mBarService.onNotificationSettingsViewed(key);
        } catch (RemoteException unused) {
        }
        notificationGutsManager.mNotificationActivityStarter.startNotificationGutsIntent(new Intent("android.settings.NOTIFICATION_BUNDLES"), i, expandableNotificationRow);
    }
}
