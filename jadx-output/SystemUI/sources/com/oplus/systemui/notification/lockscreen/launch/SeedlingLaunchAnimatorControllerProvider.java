package com.oplus.systemui.notification.lockscreen.launch;

import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.statusbar.notification.domain.interactor.NotificationLaunchAnimationInteractor;
import com.android.systemui.statusbar.notification.stack.NotificationListContainer;
import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;
import com.oplus.systemui.notification.lockscreen.immersive.OplusImmersiveViewManager;
import com.oplus.systemui.statusbar.notification.customcard.OplusCustomRow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SeedlingLaunchAnimatorControllerProvider {
    private final OplusImmersiveViewManager immersiveViewManager;
    private final InteractionJankMonitor jankMonitor;
    private final ILockScreenExtStateController lockScreenExtStateController;
    private final NotificationLaunchAnimationInteractor notificationLaunchAnimationInteractor;
    private final NotificationListContainer notificationListContainer;

    public SeedlingLaunchAnimatorControllerProvider(NotificationLaunchAnimationInteractor notificationLaunchAnimationInteractor, NotificationListContainer notificationListContainer, InteractionJankMonitor interactionJankMonitor, OplusImmersiveViewManager oplusImmersiveViewManager, ILockScreenExtStateController iLockScreenExtStateController) {
        this.notificationLaunchAnimationInteractor = notificationLaunchAnimationInteractor;
        this.notificationListContainer = notificationListContainer;
        this.jankMonitor = interactionJankMonitor;
        this.immersiveViewManager = oplusImmersiveViewManager;
        this.lockScreenExtStateController = iLockScreenExtStateController;
    }

    public final ActivityTransitionAnimator.Controller getAnimatorController(OplusCustomRow oplusCustomRow, Runnable runnable) {
        return new SeedlingTransitionAnimatorController(this.notificationLaunchAnimationInteractor, this.notificationListContainer, oplusCustomRow, this.jankMonitor, runnable, this.immersiveViewManager, this.lockScreenExtStateController);
    }

    public final ActivityTransitionAnimator.Controller getAnimatorController(OplusCustomRow oplusCustomRow) {
        return getAnimatorController(oplusCustomRow, null);
    }
}
