package com.android.systemui.statusbar.notification.collection.inflation;

import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.notification.collection.NotifCollection;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.coordinator.VisualStabilityCoordinator;
import com.android.systemui.statusbar.notification.collection.notifcollection.DismissedByUserStats;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionLogger;
import com.android.systemui.statusbar.notification.collection.render.NotificationVisibilityProvider;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.row.OnUserInteractionCallback;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class OnUserInteractionCallbackImpl implements OnUserInteractionCallback {
    public final HeadsUpManager mHeadsUpManager;
    public final NotifCollection mNotifCollection;
    public final StatusBarStateController mStatusBarStateController;
    public final NotificationVisibilityProvider mVisibilityProvider;

    public static DismissedByUserStats $r8$lambda$uLuCy0mTzW1z4nEMCho8OT7yHl0(OnUserInteractionCallbackImpl onUserInteractionCallbackImpl, NotificationEntry notificationEntry) {
        StatusBarStateController statusBarStateController = onUserInteractionCallbackImpl.mStatusBarStateController;
        return new DismissedByUserStats(onUserInteractionCallbackImpl.mHeadsUpManager.isHeadsUpEntry(notificationEntry.getKey()) ? 1 : statusBarStateController.isDozing() ? 2 : statusBarStateController.getState() == 1 ? 5 : 3, onUserInteractionCallbackImpl.mVisibilityProvider.obtain(notificationEntry, true));
    }

    public OnUserInteractionCallbackImpl(NotificationVisibilityProvider notificationVisibilityProvider, NotifCollection notifCollection, HeadsUpManager headsUpManager, StatusBarStateController statusBarStateController, VisualStabilityCoordinator visualStabilityCoordinator) {
        this.mVisibilityProvider = notificationVisibilityProvider;
        this.mNotifCollection = notifCollection;
        this.mHeadsUpManager = headsUpManager;
        this.mStatusBarStateController = statusBarStateController;
    }

    public final NotifCollection.FutureDismissal registerFutureDismissal(NotificationEntry notificationEntry, int i) {
        OnUserInteractionCallbackImpl$$ExternalSyntheticLambda0 onUserInteractionCallbackImpl$$ExternalSyntheticLambda0 = new OnUserInteractionCallbackImpl$$ExternalSyntheticLambda0();
        onUserInteractionCallbackImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        NotifCollection notifCollection = this.mNotifCollection;
        NotifCollectionLogger notifCollectionLogger = notifCollection.mLogger;
        NotifCollection.FutureDismissal futureDismissal = (NotifCollection.FutureDismissal) notifCollection.mFutureDismissals.get(notificationEntry.getKey());
        if (futureDismissal != null && futureDismissal.mEntry == notificationEntry) {
            notifCollectionLogger.logFutureDismissalReused(futureDismissal);
            return futureDismissal;
        }
        NotifCollection.FutureDismissal futureDismissal2 = new NotifCollection.FutureDismissal(notifCollection, notificationEntry, i, onUserInteractionCallbackImpl$$ExternalSyntheticLambda0);
        notifCollection.mFutureDismissals.put(notificationEntry.getKey(), futureDismissal2);
        notifCollectionLogger.logFutureDismissalRegistered(futureDismissal2);
        return futureDismissal2;
    }
}
