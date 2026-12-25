package com.android.systemui.statusbar.notification.row;

import android.app.NotificationChannel;
import android.os.RemoteException;
import android.service.notification.StatusBarNotification;
import com.android.systemui.statusbar.notification.row.NotificationInfo;
import com.android.systemui.statusbar.phone.StatusBarNotificationPresenter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationGutsManager$$ExternalSyntheticLambda2 implements NotificationInfo.OnSettingsClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationGutsManager f$0;
    public /* synthetic */ NotificationGuts f$1;
    public /* synthetic */ StatusBarNotification f$2;
    public /* synthetic */ String f$3;
    public /* synthetic */ ExpandableNotificationRow f$4;

    public /* synthetic */ NotificationGutsManager$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationInfo.OnSettingsClickListener
    public void onClick(NotificationChannel notificationChannel, int i) {
        switch (this.$r8$classId) {
            case 1:
                NotificationGutsManager notificationGutsManager = this.f$0;
                NotificationGuts notificationGuts = this.f$1;
                StatusBarNotification statusBarNotification = this.f$2;
                String str = this.f$3;
                ExpandableNotificationRow expandableNotificationRow = this.f$4;
                notificationGutsManager.mMetricsLogger.action(205);
                notificationGuts.resetFalsingCheck();
                StatusBarNotificationPresenter.AnonymousClass2 anonymousClass2 = notificationGutsManager.mOnSettingsClickListener;
                String key = statusBarNotification.getKey();
                anonymousClass2.getClass();
                try {
                    anonymousClass2.this$0.mBarService.onNotificationSettingsViewed(key);
                } catch (RemoteException unused) {
                }
                notificationGutsManager.startAppNotificationSettingsActivity(str, i, notificationChannel, expandableNotificationRow);
                break;
            default:
                NotificationGutsManager notificationGutsManager2 = this.f$0;
                NotificationGuts notificationGuts2 = this.f$1;
                StatusBarNotification statusBarNotification2 = this.f$2;
                String str2 = this.f$3;
                ExpandableNotificationRow expandableNotificationRow2 = this.f$4;
                notificationGutsManager2.mMetricsLogger.action(205);
                notificationGuts2.resetFalsingCheck();
                StatusBarNotificationPresenter.AnonymousClass2 anonymousClass22 = notificationGutsManager2.mOnSettingsClickListener;
                String key2 = statusBarNotification2.getKey();
                anonymousClass22.getClass();
                try {
                    anonymousClass22.this$0.mBarService.onNotificationSettingsViewed(key2);
                } catch (RemoteException unused2) {
                }
                notificationGutsManager2.startAppNotificationSettingsActivity(str2, i, notificationChannel, expandableNotificationRow2);
                break;
        }
    }
}
