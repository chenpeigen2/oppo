package com.android.wm.shell.dagger;

import com.android.wm.shell.recents.TaskStackTransitionObserver;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellInit;
import dagger.Lazy;
import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideTaskStackTransitionObserverFactory implements Factory {
    private final Provider shellCommandHandlerProvider;
    private final Provider shellInitProvider;
    private final Provider shellTaskOrganizerProvider;
    private final Provider transitionsProvider;

    private WMShellBaseModule_ProvideTaskStackTransitionObserverFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        this.shellInitProvider = provider;
        this.shellTaskOrganizerProvider = provider2;
        this.shellCommandHandlerProvider = provider3;
        this.transitionsProvider = provider4;
    }

    public static WMShellBaseModule_ProvideTaskStackTransitionObserverFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        return new WMShellBaseModule_ProvideTaskStackTransitionObserverFactory(provider, provider2, provider3, provider4);
    }

    public static TaskStackTransitionObserver provideTaskStackTransitionObserver(ShellInit shellInit, Lazy lazy, ShellCommandHandler shellCommandHandler, Lazy lazy2) {
        TaskStackTransitionObserver taskStackTransitionObserverProvideTaskStackTransitionObserver = WMShellBaseModule.provideTaskStackTransitionObserver(shellInit, lazy, shellCommandHandler, lazy2);
        taskStackTransitionObserverProvideTaskStackTransitionObserver.getClass();
        return taskStackTransitionObserverProvideTaskStackTransitionObserver;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public TaskStackTransitionObserver get() {
        return provideTaskStackTransitionObserver((ShellInit) this.shellInitProvider.get(), DoubleCheck.lazy(this.shellTaskOrganizerProvider), (ShellCommandHandler) this.shellCommandHandlerProvider.get(), DoubleCheck.lazy(this.transitionsProvider));
    }
}
