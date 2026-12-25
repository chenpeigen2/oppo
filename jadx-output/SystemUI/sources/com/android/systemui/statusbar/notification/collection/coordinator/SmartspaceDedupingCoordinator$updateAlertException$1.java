package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.NotificationUtilsKt;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SmartspaceDedupingCoordinator$updateAlertException$1 implements Runnable {
    public /* synthetic */ NotificationEntry $entry;
    public /* synthetic */ TrackedSmartspaceTarget $target;
    public /* synthetic */ SmartspaceDedupingCoordinator this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.$target.setCancelTimeoutRunnable(null);
        this.$target.setShouldFilter(true);
        invalidateList("updateAlertException: " + NotificationUtilsKt.getLogKeyNonNull(this.$entry));
    }
}
