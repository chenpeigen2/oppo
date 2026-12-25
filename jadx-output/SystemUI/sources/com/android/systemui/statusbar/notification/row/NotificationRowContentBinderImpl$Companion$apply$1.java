package com.android.systemui.statusbar.notification.row;

import android.os.CancellationSignal;
import android.os.Trace;
import com.android.systemui.statusbar.notification.NotificationUtilsKt;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NotificationRowContentBinderImpl$Companion$apply$1 implements CancellationSignal.OnCancelListener {
    public /* synthetic */ NotificationEntry $entry;
    public /* synthetic */ NotificationRowContentBinderLogger $logger;
    public /* synthetic */ ExpandableNotificationRow $row;
    public /* synthetic */ NotificationRowContentBinderImpl.InflationTaskTracker $runningInflations;

    @Override // android.os.CancellationSignal.OnCancelListener
    public final void onCancel() {
        this.$logger.logAsyncTaskProgress(NotificationUtilsKt.getLogKeyNonNull(this.$entry), "apply cancelled");
        Trace.endAsyncSection("NotificationRowContentBinderImpl#apply", System.identityHashCode(this.$row));
        this.$runningInflations.cancelAll();
    }
}
