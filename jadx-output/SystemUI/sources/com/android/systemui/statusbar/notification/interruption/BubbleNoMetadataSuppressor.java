package com.android.systemui.statusbar.notification.interruption;

import android.app.Notification;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BubbleNoMetadataSuppressor extends VisualInterruptionFilter {
    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionFilter
    public boolean shouldSuppress(NotificationEntry notificationEntry) {
        Notification.BubbleMetadata bubbleMetadata = notificationEntry.getBubbleMetadata();
        return !((bubbleMetadata == null || (bubbleMetadata.getIntent() == null && bubbleMetadata.getShortcutId() == null)) ? false : true);
    }
}
