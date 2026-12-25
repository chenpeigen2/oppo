package com.oplus.systemui.statusbar.notification.stack;

import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationStackScrollLayoutExtImpl$runAfterExpansionAnimationFinished$runOnEnd$1 implements Runnable {
    public /* synthetic */ ExpandableNotificationRow $changedRow;
    public /* synthetic */ NotificationStackScrollLayoutExtImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.mPendingExpansionChangeRunnables.remove(this.$changedRow);
        this.$changedRow.onFinishedExpansionChange();
    }
}
