package com.android.systemui.statusbar.notification.row;

import android.os.RemoteException;
import android.util.Log;
import com.android.systemui.statusbar.notification.collection.EntryAdapter;
import com.android.systemui.statusbar.notification.row.NotificationConversationInfo;
import com.android.systemui.wmshell.BubblesManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationConversationInfo$$ExternalSyntheticLambda5 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ NotificationConversationInfo$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((NotificationConversationInfo) obj).mEntryAdapter.onImportanceChanged();
                break;
            default:
                NotificationConversationInfo.UpdateChannelRunnable updateChannelRunnable = (NotificationConversationInfo.UpdateChannelRunnable) obj;
                BubblesManager bubblesManager = (BubblesManager) updateChannelRunnable.this$0.mBubblesManagerOptional.get();
                EntryAdapter entryAdapter = updateChannelRunnable.this$0.mEntryAdapter;
                bubblesManager.getClass();
                if (entryAdapter.getSbn() == null || entryAdapter.getSbn().getNotification().getBubbleMetadata() != null) {
                    try {
                        bubblesManager.mBarService.onNotificationBubbleChanged(entryAdapter.getKey(), true, 2);
                    } catch (RemoteException e) {
                        Log.e("Bubbles", e.getMessage());
                    }
                    bubblesManager.mShadeController.collapseShade(true);
                    break;
                }
                break;
        }
    }
}
