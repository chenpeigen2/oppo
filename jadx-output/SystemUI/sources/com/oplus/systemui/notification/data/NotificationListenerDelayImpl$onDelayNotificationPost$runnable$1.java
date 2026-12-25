package com.oplus.systemui.notification.data;

import android.service.notification.StatusBarNotification;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Log;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.NotificationListener;
import com.android.systemui.statusbar.notification.helper.NotificationApplyDelayHelper;
import com.android.systemui.statusbar.notification.helper.ReplacedNotificationRemoveHelper;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NotificationListenerDelayImpl$onDelayNotificationPost$runnable$1 implements Runnable {
    public /* synthetic */ boolean $isSeedlingAnimating;
    public /* synthetic */ List $notificationHandlers;
    public /* synthetic */ NotificationListener $notificationListener;
    public /* synthetic */ StatusBarNotification $sbn;
    public /* synthetic */ boolean $shouldReplacedByFluid;
    public /* synthetic */ NotificationListenerDelayImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        StatusBarNotification statusBarNotification = this.$sbn;
        boolean z = this.$isSeedlingAnimating;
        boolean z2 = this.$shouldReplacedByFluid;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("NotificationListenerDelayImpl-->", "SystemUi--Notification", KeyguardLogger$$ExternalSyntheticOutline0.m("onDelayNotificationPost delay execute for pkg: ", statusBarNotification.getPackageName(), ", isAnimating: ", z, ", shouldReplacedByFluid: "), z2);
        }
        ((NotificationApplyDelayHelper) this.this$0.getNotificationApplyDelayHelper().get()).removeNotificationApplyTask(this.$sbn.getKey());
        if (((NotificationApplyDelayHelper) this.this$0.getNotificationApplyDelayHelper().get()).isNotificationCardShow(this.$sbn)) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "NotificationListenerDelayImpl-->isNotificationCardShow, return");
                return;
            }
            return;
        }
        if (this.this$0.onInterceptNotificationPosted(this.$sbn, this.$notificationListener.getCurrentRanking(), this.$notificationHandlers)) {
            return;
        }
        if (this.$shouldReplacedByFluid) {
            ((ReplacedNotificationRemoveHelper) this.this$0.getReplacedNotificationRemoveHelper().get()).updateShowedNotificationData(this.$notificationHandlers, this.$sbn, this.$notificationListener);
        }
        Iterator it = this.$notificationHandlers.iterator();
        while (it.hasNext()) {
            try {
                ((NotificationListener.NotificationHandler) it.next()).onNotificationPosted(this.$sbn, this.$notificationListener.getCurrentRanking());
            } catch (IllegalArgumentException unused) {
                LogUtil.e$default(LogUtil.TAG_NOTIFICATION, "NotificationListenerDelayImpl", FileProvider$$ExternalSyntheticOutline0.m("ranking map is wrong, key: ", this.$sbn.getKey()), null, 8);
            }
        }
    }
}
