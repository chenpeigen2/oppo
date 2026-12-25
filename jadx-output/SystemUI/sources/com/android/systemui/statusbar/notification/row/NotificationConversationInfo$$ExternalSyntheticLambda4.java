package com.android.systemui.statusbar.notification.row;

import android.app.NotificationChannel;
import android.os.RemoteException;
import android.service.notification.StatusBarNotification;
import android.view.View;
import com.android.systemui.statusbar.phone.StatusBarNotificationPresenter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationConversationInfo$$ExternalSyntheticLambda4 implements View.OnClickListener {
    public /* synthetic */ NotificationConversationInfo f$0;
    public /* synthetic */ int f$1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        NotificationConversationInfo notificationConversationInfo = this.f$0;
        int i = this.f$1;
        NotificationGutsManager$$ExternalSyntheticLambda2 notificationGutsManager$$ExternalSyntheticLambda2 = notificationConversationInfo.mOnSettingsClickListener;
        NotificationChannel notificationChannel = notificationConversationInfo.mNotificationChannel;
        NotificationGutsManager notificationGutsManager = notificationGutsManager$$ExternalSyntheticLambda2.f$0;
        NotificationGuts notificationGuts = notificationGutsManager$$ExternalSyntheticLambda2.f$1;
        StatusBarNotification statusBarNotification = notificationGutsManager$$ExternalSyntheticLambda2.f$2;
        String str = notificationGutsManager$$ExternalSyntheticLambda2.f$3;
        ExpandableNotificationRow expandableNotificationRow = notificationGutsManager$$ExternalSyntheticLambda2.f$4;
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
    }
}
