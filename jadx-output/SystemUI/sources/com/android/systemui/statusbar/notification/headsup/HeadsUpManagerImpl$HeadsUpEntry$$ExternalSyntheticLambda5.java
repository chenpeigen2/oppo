package com.android.systemui.statusbar.notification.headsup;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.util.concurrency.ExecutorImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class HeadsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda5 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ HeadsUpManagerImpl.HeadsUpEntry f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ HeadsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ExpandableNotificationRow expandableNotificationRow;
        switch (this.$r8$classId) {
            case 0:
                HeadsUpManagerImpl.HeadsUpEntry headsUpEntry = this.f$0;
                NotificationEntry notificationEntry = (NotificationEntry) this.f$1;
                boolean zBooleanValue = ((Boolean) headsUpEntry.this$0.mTrackingHeadsUp.getValue()).booleanValue();
                HeadsUpManagerImpl headsUpManagerImpl = headsUpEntry.this$0;
                if (!zBooleanValue) {
                    if (headsUpManagerImpl.mVisualStabilityProvider.isReorderingAllowed || ((expandableNotificationRow = notificationEntry.row) != null && expandableNotificationRow.showingPulsing())) {
                        headsUpEntry.this$0.removeEntry(notificationEntry.getKey(), "createRemoveRunnable");
                        break;
                    }
                } else {
                    headsUpManagerImpl.mEntriesToRemoveAfterExpand.add(notificationEntry);
                    headsUpEntry.this$0.mLogger.logRemoveEntryAfterExpand(notificationEntry);
                    break;
                }
                break;
            default:
                HeadsUpManagerImpl.HeadsUpEntry headsUpEntry2 = this.f$0;
                String str = (String) this.f$1;
                ExecutorImpl.ExecutionToken executionToken = headsUpEntry2.mCancelRemoveRunnable;
                boolean z = executionToken != null;
                if (z) {
                    executionToken.run();
                    headsUpEntry2.mCancelRemoveRunnable = null;
                }
                if (z) {
                    headsUpEntry2.this$0.mLogger.logAutoRemoveCanceled(headsUpEntry2.mEntry, str);
                    break;
                }
                break;
        }
    }
}
