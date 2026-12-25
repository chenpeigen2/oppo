package com.android.wm.shell.dagger;

import com.android.internal.jank.InteractionJankMonitor;
import com.android.wm.shell.common.MultiDisplayDragMoveIndicatorController;
import com.android.wm.shell.desktopmode.WindowDragTransitionHandler;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideWindowDragTransitionHandlerFactory implements Factory {
    private final Provider interactionJankMonitorProvider;
    private final Provider multiDisplayDragMoveIndicatorControllerProvider;

    private WMShellModule_ProvideWindowDragTransitionHandlerFactory(Provider provider, Provider provider2) {
        this.multiDisplayDragMoveIndicatorControllerProvider = provider;
        this.interactionJankMonitorProvider = provider2;
    }

    public static WMShellModule_ProvideWindowDragTransitionHandlerFactory create(Provider provider, Provider provider2) {
        return new WMShellModule_ProvideWindowDragTransitionHandlerFactory(provider, provider2);
    }

    public static WindowDragTransitionHandler provideWindowDragTransitionHandler(MultiDisplayDragMoveIndicatorController multiDisplayDragMoveIndicatorController, InteractionJankMonitor interactionJankMonitor) {
        WindowDragTransitionHandler windowDragTransitionHandlerProvideWindowDragTransitionHandler = WMShellModule.provideWindowDragTransitionHandler(multiDisplayDragMoveIndicatorController, interactionJankMonitor);
        windowDragTransitionHandlerProvideWindowDragTransitionHandler.getClass();
        return windowDragTransitionHandlerProvideWindowDragTransitionHandler;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public WindowDragTransitionHandler get() {
        return provideWindowDragTransitionHandler((MultiDisplayDragMoveIndicatorController) this.multiDisplayDragMoveIndicatorControllerProvider.get(), (InteractionJankMonitor) this.interactionJankMonitorProvider.get());
    }
}
