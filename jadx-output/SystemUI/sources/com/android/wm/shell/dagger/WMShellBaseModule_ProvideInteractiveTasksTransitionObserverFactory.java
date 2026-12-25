package com.android.wm.shell.dagger;

import com.android.wm.shell.transition.InteractiveTasksTransitionObserver;
import dagger.Lazy;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideInteractiveTasksTransitionObserverFactory implements Factory {
    private final Provider observerProvider;

    private WMShellBaseModule_ProvideInteractiveTasksTransitionObserverFactory(Provider provider) {
        this.observerProvider = provider;
    }

    public static WMShellBaseModule_ProvideInteractiveTasksTransitionObserverFactory create(Provider provider) {
        return new WMShellBaseModule_ProvideInteractiveTasksTransitionObserverFactory(provider);
    }

    public static Optional<InteractiveTasksTransitionObserver> provideInteractiveTasksTransitionObserver(Optional<Lazy> optional) {
        Optional<InteractiveTasksTransitionObserver> optionalProvideInteractiveTasksTransitionObserver = WMShellBaseModule.provideInteractiveTasksTransitionObserver(optional);
        optionalProvideInteractiveTasksTransitionObserver.getClass();
        return optionalProvideInteractiveTasksTransitionObserver;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<InteractiveTasksTransitionObserver> get() {
        return provideInteractiveTasksTransitionObserver((Optional) this.observerProvider.get());
    }
}
