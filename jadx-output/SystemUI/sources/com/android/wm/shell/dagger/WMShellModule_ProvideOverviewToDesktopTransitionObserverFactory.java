package com.android.wm.shell.dagger;

import com.android.wm.shell.desktopmode.OverviewToDesktopTransitionObserver;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class WMShellModule_ProvideOverviewToDesktopTransitionObserverFactory implements Factory {
    private final Provider shellInitProvider;
    private final Provider transitionsProvider;

    private WMShellModule_ProvideOverviewToDesktopTransitionObserverFactory(Provider provider, Provider provider2) {
        this.transitionsProvider = provider;
        this.shellInitProvider = provider2;
    }

    public static WMShellModule_ProvideOverviewToDesktopTransitionObserverFactory create(Provider provider, Provider provider2) {
        return new WMShellModule_ProvideOverviewToDesktopTransitionObserverFactory(provider, provider2);
    }

    public static OverviewToDesktopTransitionObserver provideOverviewToDesktopTransitionObserver(Transitions transitions, ShellInit shellInit) {
        OverviewToDesktopTransitionObserver overviewToDesktopTransitionObserverProvideOverviewToDesktopTransitionObserver = WMShellModule.provideOverviewToDesktopTransitionObserver(transitions, shellInit);
        overviewToDesktopTransitionObserverProvideOverviewToDesktopTransitionObserver.getClass();
        return overviewToDesktopTransitionObserverProvideOverviewToDesktopTransitionObserver;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public OverviewToDesktopTransitionObserver get() {
        return provideOverviewToDesktopTransitionObserver((Transitions) this.transitionsProvider.get(), (ShellInit) this.shellInitProvider.get());
    }
}
