package com.android.systemui.wmshell;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.coordinator.BubbleCoordinator;
import com.android.systemui.statusbar.notification.collection.notifcollection.DismissedByUserStats;
import com.android.systemui.wmshell.BubblesManager;
import java.util.Iterator;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BubblesManager$5$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BubblesManager.AnonymousClass5 f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ BubblesManager$5$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                BubblesManager.AnonymousClass5 anonymousClass5 = this.f$0;
                String str = (String) this.f$1;
                BubblesManager bubblesManager = anonymousClass5.this$0;
                NotificationEntry entry = bubblesManager.mCommonNotifCollection.getEntry(str);
                if (entry != null) {
                    Iterator it = bubblesManager.mCallbacks.iterator();
                    while (it.hasNext()) {
                        ((BubbleCoordinator.AnonymousClass3) it.next()).removeNotification(entry, new DismissedByUserStats(4, bubblesManager.mVisibilityProvider.obtain(entry, true)));
                    }
                    break;
                }
                break;
            case 1:
                BubblesManager.AnonymousClass5 anonymousClass52 = this.f$0;
                String str2 = (String) this.f$1;
                Iterator it2 = anonymousClass52.this$0.mCallbacks.iterator();
                while (it2.hasNext()) {
                    ((BubbleCoordinator.AnonymousClass3) it2.next()).this$0.mNotifFilter.invalidateList(str2);
                }
                break;
            case 2:
                BubblesManager.AnonymousClass5 anonymousClass53 = this.f$0;
                NotificationEntry entry2 = anonymousClass53.this$0.mCommonNotifCollection.getEntry((String) this.f$1);
                if (entry2 != null && entry2.getRow() != null) {
                    entry2.getRow().updateBubbleButton();
                    break;
                }
                break;
            case 3:
                BubblesManager.AnonymousClass5 anonymousClass54 = this.f$0;
                NotificationEntry entry3 = anonymousClass54.this$0.mCommonNotifCollection.getEntry((String) this.f$1);
                if (entry3 != null && entry3.getImportance() >= 4) {
                    entry3.interruption = true;
                    break;
                }
                break;
            case 4:
                BubblesManager.AnonymousClass5 anonymousClass55 = this.f$0;
                String str3 = (String) this.f$1;
                BubblesManager bubblesManager2 = anonymousClass55.this$0;
                NotificationEntry entry4 = bubblesManager2.mCommonNotifCollection.getEntry(str3);
                if (entry4 != null) {
                    bubblesManager2.onUserChangedBubble(entry4, false);
                    break;
                }
                break;
            default:
                ((Consumer) this.f$1).accept(Boolean.valueOf(this.f$0.this$0.mNotificationShadeWindowController.getPanelExpanded()));
                break;
        }
    }
}
