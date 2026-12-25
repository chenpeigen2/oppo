package com.android.systemui.statusbar.notification.row.icon;

import android.app.Notification;
import android.content.Context;
import android.graphics.drawable.Drawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface BridgedIconProvider {
    Drawable getBridgedIcon(Context context, Notification.BridgedNotificationMetadata bridgedNotificationMetadata);
}
