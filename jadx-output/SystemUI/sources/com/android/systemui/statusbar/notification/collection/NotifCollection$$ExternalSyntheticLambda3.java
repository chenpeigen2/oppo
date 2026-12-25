package com.android.systemui.statusbar.notification.collection;

import android.os.RemoteException;
import com.android.systemui.statusbar.notification.collection.notifcollection.DismissedByUserStats;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class NotifCollection$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ NotifCollection f$0;
    public /* synthetic */ NotificationEntry f$1;
    public /* synthetic */ DismissedByUserStats f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ int f$5;

    @Override // java.lang.Runnable
    public final void run() {
        NotifCollection notifCollection = this.f$0;
        NotificationEntry notificationEntry = this.f$1;
        DismissedByUserStats dismissedByUserStats = this.f$2;
        boolean z = this.f$3;
        int i = this.f$4;
        int i2 = this.f$5;
        try {
            notifCollection.mStatusBarService.onNotificationClear(notificationEntry.getSbn().getPackageName(), notificationEntry.getSbn().getUser().getIdentifier(), notificationEntry.getSbn().getKey(), dismissedByUserStats.dismissalSurface, 1, dismissedByUserStats.notificationVisibility, z);
        } catch (RemoteException e) {
            notifCollection.mLogger.logRemoteExceptionOnNotificationClear(notificationEntry, i, i2, e);
        }
    }
}
