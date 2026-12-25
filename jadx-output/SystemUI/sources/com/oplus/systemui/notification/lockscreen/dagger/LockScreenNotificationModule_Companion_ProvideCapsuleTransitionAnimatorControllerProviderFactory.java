package com.oplus.systemui.notification.lockscreen.dagger;

import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;
import com.oplus.systemui.notification.lockscreen.capsule.CapsuleCardControl;
import com.oplus.systemui.notification.lockscreen.immersive.OplusImmersiveViewManager;
import com.oplus.systemui.notification.lockscreen.launch.CapsuleLaunchAnimatorControllerProvider;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class LockScreenNotificationModule_Companion_ProvideCapsuleTransitionAnimatorControllerProviderFactory implements Factory {
    public static CapsuleLaunchAnimatorControllerProvider provideCapsuleTransitionAnimatorControllerProvider(CapsuleCardControl capsuleCardControl, OplusImmersiveViewManager oplusImmersiveViewManager, ILockScreenExtStateController iLockScreenExtStateController) {
        CapsuleLaunchAnimatorControllerProvider capsuleLaunchAnimatorControllerProviderProvideCapsuleTransitionAnimatorControllerProvider = LockScreenNotificationModule.Companion.provideCapsuleTransitionAnimatorControllerProvider(capsuleCardControl, oplusImmersiveViewManager, iLockScreenExtStateController);
        capsuleLaunchAnimatorControllerProviderProvideCapsuleTransitionAnimatorControllerProvider.getClass();
        return capsuleLaunchAnimatorControllerProviderProvideCapsuleTransitionAnimatorControllerProvider;
    }
}
