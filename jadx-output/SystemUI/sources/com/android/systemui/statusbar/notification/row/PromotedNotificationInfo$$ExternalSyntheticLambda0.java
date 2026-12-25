package com.android.systemui.statusbar.notification.row;

import android.os.RemoteException;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PromotedNotificationInfo$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public /* synthetic */ PromotedNotificationInfo f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ StatusBarNotification f$2;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PromotedNotificationInfo promotedNotificationInfo = this.f$0;
        String str = this.f$1;
        StatusBarNotification statusBarNotification = this.f$2;
        int i = PromotedNotificationInfo.$r8$clinit;
        try {
            promotedNotificationInfo.mNotificationManager.setCanBePromoted(str, statusBarNotification.getUid(), false, true);
            promotedNotificationInfo.mPackageDemotionInteractor.onPackageDemoted(str, statusBarNotification.getUid());
            promotedNotificationInfo.mGutsContainer.closeControls(view, true);
            promotedNotificationInfo.mUiEventLogger.logWithInstanceId(NotificationControlsEvent.NOTIFICATION_DEMOTION_COMMIT, statusBarNotification.getUid(), str, statusBarNotification.getInstanceId());
        } catch (RemoteException e) {
            Log.e("PromotedNotifInfoGuts", "Couldn't revoke live update permission", e);
        }
    }
}
