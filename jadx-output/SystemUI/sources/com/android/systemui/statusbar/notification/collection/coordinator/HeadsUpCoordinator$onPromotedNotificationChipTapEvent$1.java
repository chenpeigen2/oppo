package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.NotificationUtilsKt;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.coordinator.HeadsUpCoordinator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class HeadsUpCoordinator$onPromotedNotificationChipTapEvent$1 implements Runnable {
    public /* synthetic */ NotificationEntry $entry;
    public /* synthetic */ HeadsUpCoordinator.PostedEntry $posted;
    public /* synthetic */ HeadsUpCoordinator this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.getMPostedEntries().put(this.$entry.getKey(), this.$posted);
        invalidateList("onPromotedNotificationChipTapEvent: " + NotificationUtilsKt.getLogKeyNonNull(this.$entry));
    }
}
