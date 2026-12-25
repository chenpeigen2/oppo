package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.NotificationUtilsKt;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.coordinator.HeadsUpCoordinator$mActionPressListener$1;
import com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class HeadsUpCoordinator$mOnHeadsUpChangedListener$1 implements OnHeadsUpChangedListener {
    public /* synthetic */ HeadsUpCoordinator this$0;

    @Override // com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener
    public final void onHeadsUpAnimatingAwayEnded(NotificationEntry notificationEntry) {
        HeadsUpCoordinator headsUpCoordinator = this.this$0;
        DelayableExecutor delayableExecutor = headsUpCoordinator.mExecutor;
        HeadsUpCoordinator$mActionPressListener$1.AnonymousClass1 anonymousClass1 = new HeadsUpCoordinator$mActionPressListener$1.AnonymousClass1(1);
        anonymousClass1.this$0 = headsUpCoordinator;
        anonymousClass1.$entry = notificationEntry;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(anonymousClass1);
    }

    @Override // com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener
    public final void onHeadsUpStateChanged(NotificationEntry notificationEntry, boolean z) {
        HeadsUpCoordinator headsUpCoordinator = this.this$0;
        if (z) {
            headsUpCoordinator.mNotifPromoter.invalidateList("headsUpBegan: " + NotificationUtilsKt.getLogKeyNonNull(notificationEntry));
            return;
        }
        headsUpCoordinator.mNotifPromoter.invalidateList("headsUpEnded: " + NotificationUtilsKt.getLogKeyNonNull(notificationEntry));
        headsUpCoordinator.mHeadsUpViewBinder.unbindHeadsUpView(notificationEntry);
        HeadsUpCoordinator.access$endNotifLifetimeExtensionIfExtended(headsUpCoordinator, notificationEntry);
    }
}
