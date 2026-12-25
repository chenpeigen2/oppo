package com.android.systemui.statusbar.notification.row.icon;

import android.content.Context;
import android.service.notification.StatusBarNotification;
import java.util.Collection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface NotificationIconStyleProvider {
    void purgeCache(Collection<String> collection);

    boolean shouldShowAppIcon(StatusBarNotification statusBarNotification, Context context);
}
