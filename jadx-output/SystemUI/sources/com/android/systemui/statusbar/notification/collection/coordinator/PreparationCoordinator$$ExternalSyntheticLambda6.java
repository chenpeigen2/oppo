package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.inflation.NotifInflater;
import com.android.systemui.statusbar.notification.collection.render.NotifViewController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class PreparationCoordinator$$ExternalSyntheticLambda6 implements NotifInflater.InflationCallback {
    public /* synthetic */ PreparationCoordinator f$0;

    @Override // com.android.systemui.statusbar.notification.collection.inflation.NotifInflater.InflationCallback
    public final void onInflationFinished(NotificationEntry notificationEntry, NotifViewController notifViewController) {
        PreparationCoordinator preparationCoordinator = this.f$0;
        preparationCoordinator.mLogger.logNotifInflated(notificationEntry);
        preparationCoordinator.mInflatingNotifs.remove(notificationEntry);
        preparationCoordinator.mViewBarn.registerViewForEntry(notificationEntry, notifViewController);
        preparationCoordinator.mInflationStatesHelper.putEntryInflationState(notificationEntry, ((Integer) preparationCoordinator.mInflationStates.get(notificationEntry)).intValue());
        preparationCoordinator.mInflationStates.put(notificationEntry, 1);
        preparationCoordinator.mBindEventManager.notifyViewBound(notificationEntry);
        preparationCoordinator.mNotifInflatingFilter.invalidateList("onInflationFinished for " + NotificationUtils.logKey(notificationEntry));
    }
}
