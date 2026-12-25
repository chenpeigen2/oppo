package com.oplus.systemui.notification.icon;

import android.service.notification.StatusBarNotification;
import com.android.internal.statusbar.StatusBarIcon;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface SharedIconManager {
    void clearEntry(String str);

    Object getSharedNotificationIcon(NotificationEntry notificationEntry, boolean z, Continuation continuation);

    Object getSharedStatusBarIcon(StatusBarNotification statusBarNotification, StatusBarIcon statusBarIcon, Continuation continuation);
}
