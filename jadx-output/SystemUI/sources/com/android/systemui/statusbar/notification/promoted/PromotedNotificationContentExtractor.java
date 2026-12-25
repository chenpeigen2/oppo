package com.android.systemui.statusbar.notification.promoted;

import android.app.Notification;
import android.content.Context;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.promoted.shared.model.PromotedNotificationContentModels;
import com.android.systemui.statusbar.notification.row.shared.ImageModelProvider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface PromotedNotificationContentExtractor {
    PromotedNotificationContentModels extractContent(NotificationEntry notificationEntry, Notification.Builder builder, int i, ImageModelProvider imageModelProvider, Context context, Context context2);
}
