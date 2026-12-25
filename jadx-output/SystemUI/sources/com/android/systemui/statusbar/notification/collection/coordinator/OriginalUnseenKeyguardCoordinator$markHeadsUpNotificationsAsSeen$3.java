package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class OriginalUnseenKeyguardCoordinator$markHeadsUpNotificationsAsSeen$3 implements Consumer {
    public /* synthetic */ OriginalUnseenKeyguardCoordinator this$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.this$0.unseenNotifications.remove((NotificationEntry) obj);
    }
}
