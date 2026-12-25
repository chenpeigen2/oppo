package com.android.wm.shell.dagger;

import android.content.Context;
import android.os.Handler;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.desktopmode.ExitDesktopTaskTransitionHandler;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class WMShellModule_ProvideExitDesktopTaskTransitionHandlerFactory implements Factory {
    private final Provider contextProvider;
    private final Provider displayControllerProvider;
    private final Provider handlerProvider;
    private final Provider interactionJankMonitorProvider;
    private final Provider transitionsProvider;

    private WMShellModule_ProvideExitDesktopTaskTransitionHandlerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        this.transitionsProvider = provider;
        this.contextProvider = provider2;
        this.interactionJankMonitorProvider = provider3;
        this.handlerProvider = provider4;
        this.displayControllerProvider = provider5;
    }

    public static WMShellModule_ProvideExitDesktopTaskTransitionHandlerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        return new WMShellModule_ProvideExitDesktopTaskTransitionHandlerFactory(provider, provider2, provider3, provider4, provider5);
    }

    public static ExitDesktopTaskTransitionHandler provideExitDesktopTaskTransitionHandler(Transitions transitions, Context context, InteractionJankMonitor interactionJankMonitor, Handler handler, DisplayController displayController) {
        ExitDesktopTaskTransitionHandler exitDesktopTaskTransitionHandlerProvideExitDesktopTaskTransitionHandler = WMShellModule.provideExitDesktopTaskTransitionHandler(transitions, context, interactionJankMonitor, handler, displayController);
        exitDesktopTaskTransitionHandlerProvideExitDesktopTaskTransitionHandler.getClass();
        return exitDesktopTaskTransitionHandlerProvideExitDesktopTaskTransitionHandler;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public ExitDesktopTaskTransitionHandler get() {
        return provideExitDesktopTaskTransitionHandler((Transitions) this.transitionsProvider.get(), (Context) this.contextProvider.get(), (InteractionJankMonitor) this.interactionJankMonitorProvider.get(), (Handler) this.handlerProvider.get(), (DisplayController) this.displayControllerProvider.get());
    }
}
