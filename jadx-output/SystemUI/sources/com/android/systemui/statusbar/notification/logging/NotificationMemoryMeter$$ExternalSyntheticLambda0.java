package com.android.systemui.statusbar.notification.logging;

import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class NotificationMemoryMeter$$ExternalSyntheticLambda0 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        NotificationEntry notificationEntry = (NotificationEntry) obj;
        NotificationMemoryMeter notificationMemoryMeter = NotificationMemoryMeter.INSTANCE;
        String packageName = notificationEntry.getSbn().getPackageName();
        int uid = notificationEntry.getSbn().getUid();
        NotificationObjectUsage notificationObjectUsageNotificationMemoryUse = NotificationMemoryMeter.INSTANCE.notificationMemoryUse(notificationEntry.getSbn().getNotification(), new HashSet<>());
        List<NotificationViewUsage> viewUsage = NotificationMemoryViewWalker.INSTANCE.getViewUsage(notificationEntry.getRow());
        packageName.getClass();
        return new NotificationMemoryUsage(packageName, uid, NotificationUtils.logKey(notificationEntry.getSbn().getKey()), notificationEntry.getSbn().getNotification(), notificationObjectUsageNotificationMemoryUse, viewUsage);
    }
}
