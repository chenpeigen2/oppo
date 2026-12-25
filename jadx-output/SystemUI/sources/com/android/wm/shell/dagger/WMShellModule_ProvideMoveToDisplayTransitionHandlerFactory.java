package com.android.wm.shell.dagger;

import android.os.Handler;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.desktopmode.DesktopModeMoveToDisplayTransitionHandler;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class WMShellModule_ProvideMoveToDisplayTransitionHandlerFactory implements Factory {
    private final Provider displayControllerProvider;
    private final Provider interactionJankMonitorProvider;
    private final Provider shellMainHandlerProvider;

    private WMShellModule_ProvideMoveToDisplayTransitionHandlerFactory(Provider provider, Provider provider2, Provider provider3) {
        this.interactionJankMonitorProvider = provider;
        this.shellMainHandlerProvider = provider2;
        this.displayControllerProvider = provider3;
    }

    public static WMShellModule_ProvideMoveToDisplayTransitionHandlerFactory create(Provider provider, Provider provider2, Provider provider3) {
        return new WMShellModule_ProvideMoveToDisplayTransitionHandlerFactory(provider, provider2, provider3);
    }

    public static DesktopModeMoveToDisplayTransitionHandler provideMoveToDisplayTransitionHandler(InteractionJankMonitor interactionJankMonitor, Handler handler, DisplayController displayController) {
        DesktopModeMoveToDisplayTransitionHandler desktopModeMoveToDisplayTransitionHandlerProvideMoveToDisplayTransitionHandler = WMShellModule.provideMoveToDisplayTransitionHandler(interactionJankMonitor, handler, displayController);
        desktopModeMoveToDisplayTransitionHandlerProvideMoveToDisplayTransitionHandler.getClass();
        return desktopModeMoveToDisplayTransitionHandlerProvideMoveToDisplayTransitionHandler;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public DesktopModeMoveToDisplayTransitionHandler get() {
        return provideMoveToDisplayTransitionHandler((InteractionJankMonitor) this.interactionJankMonitorProvider.get(), (Handler) this.shellMainHandlerProvider.get(), (DisplayController) this.displayControllerProvider.get());
    }
}
