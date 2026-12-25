package com.android.wm.shell.dagger;

import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.shared.ShellTransitions;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideActivityTransitionAnimatorFactory implements Factory {
    private final Provider mainExecutorProvider;
    private final Provider shellTransitionsProvider;

    private WMShellBaseModule_ProvideActivityTransitionAnimatorFactory(Provider provider, Provider provider2) {
        this.mainExecutorProvider = provider;
        this.shellTransitionsProvider = provider2;
    }

    public static WMShellBaseModule_ProvideActivityTransitionAnimatorFactory create(Provider provider, Provider provider2) {
        return new WMShellBaseModule_ProvideActivityTransitionAnimatorFactory(provider, provider2);
    }

    public static ActivityTransitionAnimator provideActivityTransitionAnimator(ShellExecutor shellExecutor, ShellTransitions shellTransitions) {
        ActivityTransitionAnimator activityTransitionAnimatorProvideActivityTransitionAnimator = WMShellBaseModule.provideActivityTransitionAnimator(shellExecutor, shellTransitions);
        activityTransitionAnimatorProvideActivityTransitionAnimator.getClass();
        return activityTransitionAnimatorProvideActivityTransitionAnimator;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public ActivityTransitionAnimator get() {
        return provideActivityTransitionAnimator((ShellExecutor) this.mainExecutorProvider.get(), (ShellTransitions) this.shellTransitionsProvider.get());
    }
}
