package com.oplus.systemui.aod.common;

import com.android.systemui.DependencyEx;
import com.android.systemui.statusbar.LockScreenNotificationDispatcher;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class NotificationManager$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ NotificationManager f$0;

    @Override // java.lang.Runnable
    public final void run() {
        NotificationManager notificationManager = this.f$0;
        StringBuilder sb = new StringBuilder("registerAsSystemService: mIsNeedShowNotification=");
        sb.append(notificationManager.mIsNeedShowNotification);
        sb.append(",mIsNeedShowSurface=");
        sb.append(notificationManager.mIsNeedShowSurface);
        sb.append("notification manager ");
        sb.append(notificationManager);
        sb.append(", mNotificationService ");
        AodNotificationListenerService aodNotificationListenerService = notificationManager.mNotificationService;
        sb.append(aodNotificationListenerService);
        LogUtil.i(LogUtil.TAG_AOD, "NotificationManager", sb.toString());
        if (!notificationManager.mIsNeedShowNotification && !notificationManager.mIsNeedShowSurface && !notificationManager.mIsNeedUpdateStatistic) {
            LogUtil.i(LogUtil.TAG_AOD, "NotificationManager", "mIsNeedShowNotification and mIsNeedShowSurface is false return");
            return;
        }
        if (notificationManager.mIsRegister) {
            aodNotificationListenerService.mListeners = notificationManager.mListeners;
            LogUtil.i(LogUtil.TAG_AOD, "NotificationManager", "the service is register return");
            return;
        }
        try {
            LogUtil.i(LogUtil.TAG_AOD, "NotificationManager", "register Notification service Observer");
            aodNotificationListenerService.mListeners = notificationManager.mListeners;
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, "AodNotificationListenerService", "registering aod notification observer");
            }
            ((LockScreenNotificationDispatcher) DependencyEx.sDependency.getDependency(LockScreenNotificationDispatcher.class)).registerObserver(aodNotificationListenerService.aodNotificationObserver);
            notificationManager.mIsRegister = true;
        } catch (Exception unused) {
            LogUtil.w(LogUtil.TAG_AOD, "NotificationManager", "register Notification RemoteException");
        }
    }
}
