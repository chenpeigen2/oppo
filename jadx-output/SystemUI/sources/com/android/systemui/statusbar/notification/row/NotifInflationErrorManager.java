package com.android.systemui.statusbar.notification.row;

import android.os.RemoteException;
import android.service.notification.StatusBarNotification;
import androidx.collection.ArraySet;
import com.android.systemui.statusbar.notification.CustomViewMemorySizeExceededException;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.coordinator.PreparationCoordinator;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class NotifInflationErrorManager {
    public final ArraySet mErroredNotifs = new ArraySet(0);
    public final List mListeners = new ArrayList();

    public final void clearInflationError(NotificationEntry notificationEntry) {
        String key = notificationEntry.getKey();
        ArraySet arraySet = this.mErroredNotifs;
        if (arraySet.contains(key)) {
            arraySet.remove(notificationEntry.getKey());
            for (int i = 0; i < ((ArrayList) this.mListeners).size(); i++) {
                ((PreparationCoordinator.AnonymousClass4) ((ArrayList) this.mListeners).get(i)).this$0.mNotifInflationErrorFilter.invalidateList("onNotifInflationErrorCleared for " + NotificationUtils.logKey(notificationEntry));
            }
        }
    }

    public final void setInflationError(NotificationEntry notificationEntry, Exception exc) {
        this.mErroredNotifs.add(notificationEntry.getKey());
        for (int i = 0; i < ((ArrayList) this.mListeners).size(); i++) {
            PreparationCoordinator preparationCoordinator = ((PreparationCoordinator.AnonymousClass4) ((ArrayList) this.mListeners).get(i)).this$0;
            PreparationCoordinator.AnonymousClass2 anonymousClass2 = preparationCoordinator.mNotifInflationErrorFilter;
            if ((exc instanceof CustomViewMemorySizeExceededException) && notificationEntry.containsCustomViews()) {
                notificationEntry.getSbn().getNotification().lightenPayload();
                preparationCoordinator.mNotifErrorManager.clearInflationError(notificationEntry);
                preparationCoordinator.mNotifCollectionListener.onEntryUpdated(notificationEntry);
                anonymousClass2.invalidateList("reinflate for MemorySizeExceeded for " + NotificationUtils.logKey(notificationEntry));
            } else {
                preparationCoordinator.mViewBarn.removeViewForEntry(notificationEntry);
                preparationCoordinator.mInflationStates.put(notificationEntry, -1);
                try {
                    StatusBarNotification sbn = notificationEntry.getSbn();
                    preparationCoordinator.mStatusBarService.onNotificationError(sbn.getPackageName(), sbn.getTag(), sbn.getId(), sbn.getUid(), sbn.getInitialPid(), exc.getMessage(), sbn.getUser().getIdentifier());
                } catch (RemoteException unused) {
                }
                anonymousClass2.invalidateList("onNotifInflationError for " + NotificationUtils.logKey(notificationEntry));
            }
        }
    }
}
