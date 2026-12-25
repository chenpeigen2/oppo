package com.oplus.systemui.aod.common;

import android.os.Trace;
import android.service.notification.StatusBarNotification;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.common.NotificationManager;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class AodNotificationListenerService$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ AodNotificationListenerService f$0;
    public /* synthetic */ StatusBarNotification f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ int f$4;

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        long j2;
        int i;
        AodNotificationListenerService aodNotificationListenerService = this.f$0;
        StatusBarNotification statusBarNotification = this.f$1;
        boolean z = this.f$2;
        int i2 = this.f$3;
        int i3 = this.f$4;
        long j3 = 8;
        Trace.traceBegin(8L, "onReceiveNotification");
        StatusBarNotification[] activeNotifications = aodNotificationListenerService.getActiveNotifications();
        int i4 = 0;
        if (statusBarNotification != null) {
            ArrayList arrayList = aodNotificationListenerService.mListeners;
            int size = arrayList.size();
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                int i5 = i4 + 1;
                NotificationManager.NotificationListener notificationListener = (NotificationManager.NotificationListener) obj;
                if (z || i2 != 2 || i3 == aodNotificationListenerService.mTurns) {
                    j2 = j3;
                    if (LogUtil.getNormalDebug()) {
                        StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i3, "onAodReceiveNotification: [ notification turn：", ", notification: ");
                        sbM.append(statusBarNotification.getPackageName());
                        sbM.append(", postTime is: ");
                        i = i5;
                        sbM.append(statusBarNotification.getPostTime());
                        sbM.append(", shouldShow: ");
                        sbM.append(z);
                        sbM.append("]");
                        LogUtil.d(LogUtil.TAG_AOD, "AodNotificationListenerService", sbM.toString());
                    } else {
                        i = i5;
                    }
                    notificationListener.onReceiveNotification(activeNotifications, statusBarNotification, z);
                } else {
                    if (LogUtil.getNormalDebug()) {
                        StringBuilder sb = new StringBuilder("onAodReceiveNotification: remove notification ");
                        sb.append(statusBarNotification.getPackageName());
                        sb.append(", postTime: ");
                        j2 = j3;
                        sb.append(statusBarNotification.getPostTime());
                        sb.append(", turn: ");
                        sb.append(i3);
                        LogUtil.d(LogUtil.TAG_AOD, "AodNotificationListenerService", sb.toString());
                    } else {
                        j2 = j3;
                    }
                    notificationListener.onRemoveNotification(activeNotifications, statusBarNotification);
                    i = i5;
                }
                i4 = i;
                j3 = j2;
            }
            j = j3;
        } else {
            j = 8;
            if (LogUtil.getNormalDebug()) {
                MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(i3, "onAodReceiveNotification: received null notifications, turn: ", LogUtil.TAG_AOD, "AodNotificationListenerService");
            }
            ArrayList arrayList2 = aodNotificationListenerService.mListeners;
            int size2 = arrayList2.size();
            while (i4 < size2) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                ((NotificationManager.NotificationListener) obj2).onReceiveNotification(activeNotifications, null, z);
            }
        }
        Trace.traceEnd(j);
    }
}
