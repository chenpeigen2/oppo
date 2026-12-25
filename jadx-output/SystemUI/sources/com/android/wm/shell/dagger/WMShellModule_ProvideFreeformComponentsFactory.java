package com.android.wm.shell.dagger;

import com.android.wm.shell.freeform.FreeformComponents;
import com.android.wm.shell.freeform.FreeformTaskListener;
import com.android.wm.shell.freeform.FreeformTaskTransitionHandler;
import com.android.wm.shell.freeform.FreeformTaskTransitionObserver;
import com.android.wm.shell.freeform.FreeformTaskTransitionStarterInitializer;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideFreeformComponentsFactory implements Factory {
    private final Provider taskListenerProvider;
    private final Provider transitionHandlerProvider;
    private final Provider transitionObserverProvider;
    private final Provider transitionStarterInitializerProvider;

    private WMShellModule_ProvideFreeformComponentsFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        this.taskListenerProvider = provider;
        this.transitionHandlerProvider = provider2;
        this.transitionObserverProvider = provider3;
        this.transitionStarterInitializerProvider = provider4;
    }

    public static WMShellModule_ProvideFreeformComponentsFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        return new WMShellModule_ProvideFreeformComponentsFactory(provider, provider2, provider3, provider4);
    }

    public static FreeformComponents provideFreeformComponents(FreeformTaskListener freeformTaskListener, FreeformTaskTransitionHandler freeformTaskTransitionHandler, FreeformTaskTransitionObserver freeformTaskTransitionObserver, FreeformTaskTransitionStarterInitializer freeformTaskTransitionStarterInitializer) {
        FreeformComponents freeformComponentsProvideFreeformComponents = WMShellModule.provideFreeformComponents(freeformTaskListener, freeformTaskTransitionHandler, freeformTaskTransitionObserver, freeformTaskTransitionStarterInitializer);
        freeformComponentsProvideFreeformComponents.getClass();
        return freeformComponentsProvideFreeformComponents;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public FreeformComponents get() {
        return provideFreeformComponents((FreeformTaskListener) this.taskListenerProvider.get(), (FreeformTaskTransitionHandler) this.transitionHandlerProvider.get(), (FreeformTaskTransitionObserver) this.transitionObserverProvider.get(), (FreeformTaskTransitionStarterInitializer) this.transitionStarterInitializerProvider.get());
    }
}
