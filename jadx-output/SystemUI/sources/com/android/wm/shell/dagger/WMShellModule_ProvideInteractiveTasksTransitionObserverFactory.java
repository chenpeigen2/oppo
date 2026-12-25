package com.android.wm.shell.dagger;

import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.InteractiveTasksTransitionObserver;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideInteractiveTasksTransitionObserverFactory implements Factory {
    private final Provider shellInitProvider;
    private final Provider shellTaskOrganizerProvider;
    private final Provider transitionsProvider;

    private WMShellModule_ProvideInteractiveTasksTransitionObserverFactory(Provider provider, Provider provider2, Provider provider3) {
        this.shellInitProvider = provider;
        this.transitionsProvider = provider2;
        this.shellTaskOrganizerProvider = provider3;
    }

    public static WMShellModule_ProvideInteractiveTasksTransitionObserverFactory create(Provider provider, Provider provider2, Provider provider3) {
        return new WMShellModule_ProvideInteractiveTasksTransitionObserverFactory(provider, provider2, provider3);
    }

    public static InteractiveTasksTransitionObserver provideInteractiveTasksTransitionObserver(ShellInit shellInit, Transitions transitions, ShellTaskOrganizer shellTaskOrganizer) {
        InteractiveTasksTransitionObserver interactiveTasksTransitionObserverProvideInteractiveTasksTransitionObserver = WMShellModule.provideInteractiveTasksTransitionObserver(shellInit, transitions, shellTaskOrganizer);
        interactiveTasksTransitionObserverProvideInteractiveTasksTransitionObserver.getClass();
        return interactiveTasksTransitionObserverProvideInteractiveTasksTransitionObserver;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public InteractiveTasksTransitionObserver get() {
        return provideInteractiveTasksTransitionObserver((ShellInit) this.shellInitProvider.get(), (Transitions) this.transitionsProvider.get(), (ShellTaskOrganizer) this.shellTaskOrganizerProvider.get());
    }
}
