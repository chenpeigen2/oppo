package com.oplus.systemui.statusbar.util;

import android.content.Context;
import android.service.notification.StatusBarNotification;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class NotificationStatisticUtil$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                StatusBarNotification statusBarNotification = (StatusBarNotification) obj;
                if (NotificationStatisticUtil.sShownNotifications.remove(NotificationStatisticUtil.getNotificationKey(statusBarNotification)) && LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_NOTIFICATION, "NotificationStatisticUtil", "notification hide:" + NotificationStatisticUtil.getNotificationKey(statusBarNotification));
                }
                break;
            default:
                NotificationStatisticUtil.reportNotExportNotificationsInner((Context) obj, Boolean.TRUE);
                break;
        }
        return Unit.INSTANCE;
    }
}
