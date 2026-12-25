package com.android.systemui;

import android.app.NotificationManager;
import android.content.Context;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class GuestSessionNotification {
    public final Context mContext;
    public final NotificationManager mNotificationManager;

    public GuestSessionNotification(Context context, NotificationManager notificationManager) {
        this.mContext = context;
        this.mNotificationManager = notificationManager;
    }
}
