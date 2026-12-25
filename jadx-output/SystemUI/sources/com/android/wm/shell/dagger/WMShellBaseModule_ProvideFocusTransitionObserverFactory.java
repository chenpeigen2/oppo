package com.android.wm.shell.dagger;

import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.FocusTransitionObserver;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideFocusTransitionObserverFactory implements Factory {
    private final Provider shellCommandHandlerProvider;
    private final Provider shellInitProvider;

    private WMShellBaseModule_ProvideFocusTransitionObserverFactory(Provider provider, Provider provider2) {
        this.shellInitProvider = provider;
        this.shellCommandHandlerProvider = provider2;
    }

    public static WMShellBaseModule_ProvideFocusTransitionObserverFactory create(Provider provider, Provider provider2) {
        return new WMShellBaseModule_ProvideFocusTransitionObserverFactory(provider, provider2);
    }

    public static FocusTransitionObserver provideFocusTransitionObserver(ShellInit shellInit, ShellCommandHandler shellCommandHandler) {
        FocusTransitionObserver focusTransitionObserverProvideFocusTransitionObserver = WMShellBaseModule.provideFocusTransitionObserver(shellInit, shellCommandHandler);
        focusTransitionObserverProvideFocusTransitionObserver.getClass();
        return focusTransitionObserverProvideFocusTransitionObserver;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public FocusTransitionObserver get() {
        return provideFocusTransitionObserver((ShellInit) this.shellInitProvider.get(), (ShellCommandHandler) this.shellCommandHandlerProvider.get());
    }
}
