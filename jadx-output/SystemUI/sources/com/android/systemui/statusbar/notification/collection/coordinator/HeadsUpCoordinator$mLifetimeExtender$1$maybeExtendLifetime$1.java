package com.android.systemui.statusbar.notification.collection.coordinator;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class HeadsUpCoordinator$mLifetimeExtender$1$maybeExtendLifetime$1 implements Runnable {
    public /* synthetic */ NotificationEntry $entry;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ int $reason;
    public /* synthetic */ HeadsUpCoordinator this$0;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                HeadsUpCoordinator.access$checkForMismatchedEntry(this.this$0, "removeNotification timeout", this.$entry);
                this.this$0.mHeadsUpManager.removeNotification(this.$entry.getKey(), true, ActionsConstraints$$ExternalSyntheticOutline0.m(this.$reason, "cancel lifetime extension - extended for reason: ", ", isSticky: true"));
                break;
            default:
                HeadsUpCoordinator.access$checkForMismatchedEntry(this.this$0, "removeNotification execute", this.$entry);
                this.this$0.mHeadsUpManager.removeNotification(this.$entry.getKey(), false, ActionsConstraints$$ExternalSyntheticOutline0.m(this.$reason, "lifetime extension - extended for reason: ", ", isSticky: false"));
                break;
        }
    }
}
