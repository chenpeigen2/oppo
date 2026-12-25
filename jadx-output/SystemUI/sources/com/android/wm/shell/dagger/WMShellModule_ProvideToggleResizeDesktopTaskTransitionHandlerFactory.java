package com.android.wm.shell.dagger;

import com.android.internal.jank.InteractionJankMonitor;
import com.android.wm.shell.desktopmode.DesktopTasksTransitionObserver;
import com.android.wm.shell.desktopmode.ToggleResizeDesktopTaskTransitionHandler;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideToggleResizeDesktopTaskTransitionHandlerFactory implements Factory {
    private final Provider desktopTasksTransitionObserverProvider;
    private final Provider interactionJankMonitorProvider;
    private final Provider transitionsProvider;

    private WMShellModule_ProvideToggleResizeDesktopTaskTransitionHandlerFactory(Provider provider, Provider provider2, Provider provider3) {
        this.transitionsProvider = provider;
        this.interactionJankMonitorProvider = provider2;
        this.desktopTasksTransitionObserverProvider = provider3;
    }

    public static WMShellModule_ProvideToggleResizeDesktopTaskTransitionHandlerFactory create(Provider provider, Provider provider2, Provider provider3) {
        return new WMShellModule_ProvideToggleResizeDesktopTaskTransitionHandlerFactory(provider, provider2, provider3);
    }

    public static ToggleResizeDesktopTaskTransitionHandler provideToggleResizeDesktopTaskTransitionHandler(Transitions transitions, InteractionJankMonitor interactionJankMonitor, Optional<DesktopTasksTransitionObserver> optional) {
        ToggleResizeDesktopTaskTransitionHandler toggleResizeDesktopTaskTransitionHandlerProvideToggleResizeDesktopTaskTransitionHandler = WMShellModule.provideToggleResizeDesktopTaskTransitionHandler(transitions, interactionJankMonitor, optional);
        toggleResizeDesktopTaskTransitionHandlerProvideToggleResizeDesktopTaskTransitionHandler.getClass();
        return toggleResizeDesktopTaskTransitionHandlerProvideToggleResizeDesktopTaskTransitionHandler;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public ToggleResizeDesktopTaskTransitionHandler get() {
        return provideToggleResizeDesktopTaskTransitionHandler((Transitions) this.transitionsProvider.get(), (InteractionJankMonitor) this.interactionJankMonitorProvider.get(), (Optional) this.desktopTasksTransitionObserverProvider.get());
    }
}
