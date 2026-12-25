package com.oplus.systemui.notification.extbutton.mcs;

import android.app.Notification;
import android.service.notification.StatusBarNotification;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class NotificationExtButtonMcsBridge$$ExternalSyntheticLambda8 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Notification notification = ((StatusBarNotification) obj).getNotification();
        String channelId = notification != null ? notification.getChannelId() : null;
        return channelId == null ? "" : channelId;
    }
}
