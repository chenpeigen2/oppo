package com.android.systemui.statusbar.notification.collection.coordinator;

import android.util.ArrayMap;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifLifetimeExtender;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class HeadsUpCoordinator$mLifetimeExtender$1 implements NotifLifetimeExtender {
    public /* synthetic */ HeadsUpCoordinator this$0;

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifLifetimeExtender
    public final void cancelLifetimeExtension(NotificationEntry notificationEntry) {
        Runnable runnableRemove = this.this$0.getMNotifsExtendingLifetime().remove(notificationEntry);
        if (runnableRemove != null) {
            runnableRemove.run();
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifLifetimeExtender
    public String getName() {
        return "HeadsUpCoordinator";
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifLifetimeExtender
    public final boolean maybeExtendLifetime(NotificationEntry notificationEntry, int i) {
        HeadsUpCoordinator headsUpCoordinator = this.this$0;
        HeadsUpCoordinator.access$checkForMismatchedEntry(headsUpCoordinator, "maybeExtendLifetime", notificationEntry);
        if (headsUpCoordinator.mHeadsUpManager.canRemoveImmediately(notificationEntry.getKey())) {
            return false;
        }
        if (headsUpCoordinator.mHeadsUpManager.isSticky(notificationEntry.getKey())) {
            long earliestRemovalTime = headsUpCoordinator.mHeadsUpManager.getEarliestRemovalTime(notificationEntry.getKey());
            ArrayMap<NotificationEntry, Runnable> mNotifsExtendingLifetime = headsUpCoordinator.getMNotifsExtendingLifetime();
            DelayableExecutor delayableExecutor = headsUpCoordinator.mExecutor;
            HeadsUpCoordinator$mLifetimeExtender$1$maybeExtendLifetime$1 headsUpCoordinator$mLifetimeExtender$1$maybeExtendLifetime$1 = new HeadsUpCoordinator$mLifetimeExtender$1$maybeExtendLifetime$1(0);
            headsUpCoordinator$mLifetimeExtender$1$maybeExtendLifetime$1.this$0 = headsUpCoordinator;
            headsUpCoordinator$mLifetimeExtender$1$maybeExtendLifetime$1.$entry = notificationEntry;
            headsUpCoordinator$mLifetimeExtender$1$maybeExtendLifetime$1.$reason = i;
            VarHandle.storeStoreFence();
            mNotifsExtendingLifetime.put(notificationEntry, delayableExecutor.executeDelayed(headsUpCoordinator$mLifetimeExtender$1$maybeExtendLifetime$1, earliestRemovalTime));
        } else {
            DelayableExecutor delayableExecutor2 = headsUpCoordinator.mExecutor;
            HeadsUpCoordinator$mLifetimeExtender$1$maybeExtendLifetime$1 headsUpCoordinator$mLifetimeExtender$1$maybeExtendLifetime$12 = new HeadsUpCoordinator$mLifetimeExtender$1$maybeExtendLifetime$1(1);
            headsUpCoordinator$mLifetimeExtender$1$maybeExtendLifetime$12.this$0 = headsUpCoordinator;
            headsUpCoordinator$mLifetimeExtender$1$maybeExtendLifetime$12.$entry = notificationEntry;
            headsUpCoordinator$mLifetimeExtender$1$maybeExtendLifetime$12.$reason = i;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor2).execute(headsUpCoordinator$mLifetimeExtender$1$maybeExtendLifetime$12);
            headsUpCoordinator.getMNotifsExtendingLifetime().put(notificationEntry, null);
        }
        return true;
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifLifetimeExtender
    public void setCallback(NotifLifetimeExtender.OnEndLifetimeExtensionCallback onEndLifetimeExtensionCallback) {
        this.this$0.mEndLifetimeExtension = onEndLifetimeExtensionCallback;
    }
}
