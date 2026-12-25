package com.android.systemui.statusbar.notification.collection.render;

import com.android.internal.statusbar.NotificationVisibility;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface NotificationVisibilityProvider {
    NotificationVisibility.NotificationLocation getLocation(String str);

    NotificationVisibility obtain(NotificationEntry notificationEntry, boolean z);

    NotificationVisibility obtain(String str, boolean z);
}
