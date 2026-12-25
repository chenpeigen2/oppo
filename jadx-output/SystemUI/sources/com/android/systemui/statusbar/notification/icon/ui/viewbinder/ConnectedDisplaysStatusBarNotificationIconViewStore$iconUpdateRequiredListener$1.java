package com.android.systemui.statusbar.notification.icon.ui.viewbinder;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.icon.IconManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ConnectedDisplaysStatusBarNotificationIconViewStore$iconUpdateRequiredListener$1 implements IconManager.OnIconUpdateRequiredListener {
    public /* synthetic */ ConnectedDisplaysStatusBarNotificationIconViewStore this$0;

    @Override // com.android.systemui.statusbar.notification.icon.IconManager.OnIconUpdateRequiredListener
    public final void onIconUpdateRequired(NotificationEntry notificationEntry) {
        ConnectedDisplaysStatusBarNotificationIconViewStore.access$updateIconView(this.this$0, notificationEntry.getKey());
    }
}
