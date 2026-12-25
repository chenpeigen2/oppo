package com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop;

import android.service.notification.StatusBarNotification;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class NotificationTopListManageImpl$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ NotificationTopListManageImpl f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        StatusBarNotification statusBarNotification = (StatusBarNotification) obj;
        return Boolean.valueOf(!this.f$0.isNotificationTop(statusBarNotification != null ? statusBarNotification.getPackageName() : null, statusBarNotification != null ? Integer.valueOf(statusBarNotification.getUid()) : null));
    }
}
