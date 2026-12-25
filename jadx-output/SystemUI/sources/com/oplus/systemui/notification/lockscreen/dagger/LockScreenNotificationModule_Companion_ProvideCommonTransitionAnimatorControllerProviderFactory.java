package com.oplus.systemui.notification.lockscreen.dagger;

import com.oplus.systemui.notification.lockscreen.launch.CapsuleLaunchAnimatorControllerProvider;
import com.oplus.systemui.notification.lockscreen.launch.CommonLaunchAnimatorControllerProvider;
import com.oplus.systemui.notification.lockscreen.launch.SeedlingLaunchAnimatorControllerProvider;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class LockScreenNotificationModule_Companion_ProvideCommonTransitionAnimatorControllerProviderFactory implements Factory {
    public static CommonLaunchAnimatorControllerProvider provideCommonTransitionAnimatorControllerProvider(CapsuleLaunchAnimatorControllerProvider capsuleLaunchAnimatorControllerProvider, SeedlingLaunchAnimatorControllerProvider seedlingLaunchAnimatorControllerProvider) {
        CommonLaunchAnimatorControllerProvider commonLaunchAnimatorControllerProviderProvideCommonTransitionAnimatorControllerProvider = LockScreenNotificationModule.Companion.provideCommonTransitionAnimatorControllerProvider(capsuleLaunchAnimatorControllerProvider, seedlingLaunchAnimatorControllerProvider);
        commonLaunchAnimatorControllerProviderProvideCommonTransitionAnimatorControllerProvider.getClass();
        return commonLaunchAnimatorControllerProviderProvideCommonTransitionAnimatorControllerProvider;
    }
}
