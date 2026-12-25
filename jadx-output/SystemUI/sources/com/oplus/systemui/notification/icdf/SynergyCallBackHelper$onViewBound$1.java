package com.oplus.systemui.notification.icdf;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SynergyCallBackHelper$onViewBound$1 implements Runnable {
    public /* synthetic */ NotificationEntry $entry;
    public /* synthetic */ boolean $onGoing;
    public /* synthetic */ boolean $pinned;
    public /* synthetic */ int $state;
    public /* synthetic */ SynergyCallBackHelper this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.getIcdfNotificationHelper().onAddNotification(this.$entry, this.$state, this.$pinned, this.$onGoing, null);
        SynergyCallBackHelper.access$updateRanking(this.this$0);
    }
}
