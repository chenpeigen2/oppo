package com.android.systemui.statusbar.notification;

import android.util.Log;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.DependencyEx;
import com.android.systemui.statusbar.notification.domain.interactor.NotificationLaunchAnimationInteractor;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.stack.NotificationListContainer;
import com.oplus.systemui.notification.NotificationExtFlag;
import com.oplus.systemui.notification.headsup.OplusHeadsUp;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationLaunchAnimatorControllerProvider {
    private final HeadsUpManager headsUpManager;
    private final InteractionJankMonitor jankMonitor;
    private final NotificationLaunchAnimationInteractor notificationLaunchAnimationInteractor;
    private final NotificationListContainer notificationListContainer;

    public NotificationLaunchAnimatorControllerProvider(NotificationLaunchAnimationInteractor notificationLaunchAnimationInteractor, NotificationListContainer notificationListContainer, HeadsUpManager headsUpManager, InteractionJankMonitor interactionJankMonitor) {
        this.notificationLaunchAnimationInteractor = notificationLaunchAnimationInteractor;
        this.notificationListContainer = notificationListContainer;
        this.headsUpManager = headsUpManager;
        this.jankMonitor = interactionJankMonitor;
    }

    public final NotificationTransitionAnimatorController getAnimatorController(ExpandableNotificationRow expandableNotificationRow, Runnable runnable) {
        if (!NotificationExtFlag.OPLUS_HEADSUP || !expandableNotificationRow.mPinnedStatus.isPinned()) {
            return new NotificationTransitionAnimatorController(this.notificationLaunchAnimationInteractor, this.notificationListContainer, this.headsUpManager, expandableNotificationRow, this.jankMonitor, runnable);
        }
        Log.d("NotificationLaunchAnimatorController", "getAnimatorController: use oplus headsUp");
        OplusHeadsUp oplusHeadsUp = (OplusHeadsUp) DependencyEx.sDependency.getDependency(OplusHeadsUp.class);
        return new NotificationTransitionAnimatorController(this.notificationLaunchAnimationInteractor, oplusHeadsUp.createNsslNotificationListContainer(this.notificationListContainer), this.headsUpManager, expandableNotificationRow, this.jankMonitor, oplusHeadsUp.wrapOnFinishAnimationCallback(runnable));
    }

    public final NotificationTransitionAnimatorController getAnimatorController(ExpandableNotificationRow expandableNotificationRow) {
        return getAnimatorController(expandableNotificationRow, null);
    }
}
