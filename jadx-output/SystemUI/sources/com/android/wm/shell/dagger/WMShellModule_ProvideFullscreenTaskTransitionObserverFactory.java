package com.android.wm.shell.dagger;

import com.android.wm.shell.fullscreen.FullscreenTaskTransitionObserver;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.FullscreenTaskWindowDecorController;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideFullscreenTaskTransitionObserverFactory implements Factory {
    private final Provider shellInitProvider;
    private final Provider transitionsProvider;
    private final Provider windowDecorViewModelProvider;

    private WMShellModule_ProvideFullscreenTaskTransitionObserverFactory(Provider provider, Provider provider2, Provider provider3) {
        this.shellInitProvider = provider;
        this.transitionsProvider = provider2;
        this.windowDecorViewModelProvider = provider3;
    }

    public static WMShellModule_ProvideFullscreenTaskTransitionObserverFactory create(Provider provider, Provider provider2, Provider provider3) {
        return new WMShellModule_ProvideFullscreenTaskTransitionObserverFactory(provider, provider2, provider3);
    }

    public static FullscreenTaskTransitionObserver provideFullscreenTaskTransitionObserver(ShellInit shellInit, Transitions transitions, FullscreenTaskWindowDecorController fullscreenTaskWindowDecorController) {
        FullscreenTaskTransitionObserver fullscreenTaskTransitionObserverProvideFullscreenTaskTransitionObserver = WMShellModule.provideFullscreenTaskTransitionObserver(shellInit, transitions, fullscreenTaskWindowDecorController);
        fullscreenTaskTransitionObserverProvideFullscreenTaskTransitionObserver.getClass();
        return fullscreenTaskTransitionObserverProvideFullscreenTaskTransitionObserver;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public FullscreenTaskTransitionObserver get() {
        return provideFullscreenTaskTransitionObserver((ShellInit) this.shellInitProvider.get(), (Transitions) this.transitionsProvider.get(), (FullscreenTaskWindowDecorController) this.windowDecorViewModelProvider.get());
    }
}
