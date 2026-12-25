package com.oplus.systemui.notification.lockscreen.dagger;

import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.statusbar.notification.domain.interactor.NotificationLaunchAnimationInteractor;
import com.android.systemui.statusbar.notification.stack.NotificationListContainer;
import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;
import com.oplus.systemui.notification.lockscreen.immersive.OplusImmersiveViewManager;
import com.oplus.systemui.notification.lockscreen.launch.SeedlingLaunchAnimatorControllerProvider;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class LockScreenNotificationModule_Companion_ProvideSeedlingTransitionAnimatorControllerProviderFactory implements Factory {
    public static SeedlingLaunchAnimatorControllerProvider provideSeedlingTransitionAnimatorControllerProvider(NotificationLaunchAnimationInteractor notificationLaunchAnimationInteractor, NotificationListContainer notificationListContainer, InteractionJankMonitor interactionJankMonitor, OplusImmersiveViewManager oplusImmersiveViewManager, ILockScreenExtStateController iLockScreenExtStateController) {
        SeedlingLaunchAnimatorControllerProvider seedlingLaunchAnimatorControllerProviderProvideSeedlingTransitionAnimatorControllerProvider = LockScreenNotificationModule.Companion.provideSeedlingTransitionAnimatorControllerProvider(notificationLaunchAnimationInteractor, notificationListContainer, interactionJankMonitor, oplusImmersiveViewManager, iLockScreenExtStateController);
        seedlingLaunchAnimatorControllerProviderProvideSeedlingTransitionAnimatorControllerProvider.getClass();
        return seedlingLaunchAnimatorControllerProviderProvideSeedlingTransitionAnimatorControllerProvider;
    }
}
