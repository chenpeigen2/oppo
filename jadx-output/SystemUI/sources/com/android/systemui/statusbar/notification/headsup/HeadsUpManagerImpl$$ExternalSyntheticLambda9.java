package com.android.systemui.statusbar.notification.headsup;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class HeadsUpManagerImpl$$ExternalSyntheticLambda9 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ HeadsUpManagerImpl f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ HeadsUpManagerImpl.HeadsUpEntry f$4;

    public /* synthetic */ HeadsUpManagerImpl$$ExternalSyntheticLambda9(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                HeadsUpManagerImpl headsUpManagerImpl = this.f$0;
                String str = (String) this.f$1;
                String str2 = (String) this.f$2;
                boolean z = this.f$3;
                HeadsUpManagerImpl.HeadsUpEntry headsUpEntry = this.f$4;
                headsUpManagerImpl.mLogger.logRemoveEntry(str, str2, z);
                if (headsUpEntry != null) {
                    NotificationEntry notificationEntry = headsUpEntry.mEntry;
                    ExpandableNotificationRow expandableNotificationRow = notificationEntry.row;
                    if (expandableNotificationRow == null || !expandableNotificationRow.mLaunchAnimationRunning) {
                        notificationEntry.mIsDemoted = true;
                        headsUpManagerImpl.mHeadsUpEntryMap.remove(str);
                        headsUpManagerImpl.onEntryRemoved(headsUpEntry, str2);
                        headsUpEntry.cancelAutoRemovalCallbacks(str2.concat(" => removeEntry"));
                        break;
                    }
                }
                break;
            case 1:
                HeadsUpManagerImpl headsUpManagerImpl2 = this.f$0;
                String str3 = (String) this.f$1;
                HeadsUpManagerImpl.HeadsUpEntry headsUpEntry2 = this.f$4;
                String str4 = (String) this.f$2;
                boolean z2 = this.f$3;
                headsUpManagerImpl2.mLogger.logUnpinEntry(str3);
                headsUpManagerImpl2.setEntryPinned(headsUpEntry2, PinnedStatus.NotPinned, str4 + " => unpinAll");
                headsUpEntry2.updateEntry("unpinAll", false);
                if (z2) {
                    headsUpEntry2.mEntry.getClass();
                    break;
                }
                break;
            default:
                HeadsUpManagerImpl headsUpManagerImpl3 = this.f$0;
                NotificationEntry notificationEntry2 = (NotificationEntry) this.f$1;
                boolean z3 = this.f$3;
                HeadsUpManagerImpl.HeadsUpEntry headsUpEntry3 = this.f$4;
                PinnedStatus pinnedStatus = (PinnedStatus) this.f$2;
                headsUpManagerImpl3.mLogger.logShowNotification(notificationEntry2, z3);
                headsUpManagerImpl3.mHeadsUpEntryMap.put(notificationEntry2.getKey(), headsUpEntry3);
                headsUpManagerImpl3.onEntryAdded(headsUpEntry3, pinnedStatus);
                headsUpManagerImpl3.updateNotificationInternal(notificationEntry2.getKey(), pinnedStatus);
                notificationEntry2.interruption = true;
                break;
        }
    }
}
