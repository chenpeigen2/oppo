package com.android.systemui.statusbar.notification.row;

import android.os.RemoteException;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationGutsManager$$ExternalSyntheticLambda11 implements View.OnClickListener {
    public /* synthetic */ NotificationGutsManager f$0;
    public /* synthetic */ StatusBarNotification f$1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        NotificationGutsManager notificationGutsManager = this.f$0;
        StatusBarNotification statusBarNotification = this.f$1;
        notificationGutsManager.getClass();
        try {
            notificationGutsManager.mNotificationManager.setCanBePromoted(statusBarNotification.getPackageName(), statusBarNotification.getUid(), false, true);
            notificationGutsManager.mPackageDemotionInteractor.onPackageDemoted(statusBarNotification.getPackageName(), statusBarNotification.getUid());
            notificationGutsManager.mUiEventLogger.log(NotificationControlsEvent.NOTIFICATION_DEMOTION_COMMIT);
        } catch (RemoteException e) {
            Log.e("NotificationGutsManager", "Couldn't revoke live update permission", e);
        }
    }
}
