package com.android.wm.shell.dagger;

import android.content.Context;
import android.os.Handler;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.SnapController;
import com.android.wm.shell.desktopmode.multidesks.DeskSwitchTransitionHandler;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideDeskSwitchTransitionHandlerFactory implements Factory {
    private final Provider contextProvider;
    private final Provider desktopStateProvider;
    private final Provider desktopUserRepositoriesProvider;
    private final Provider displayControllerProvider;
    private final Provider interactionJankMonitorProvider;
    private final Provider shellMainHandlerProvider;
    private final Provider snapControllerProvider;
    private final Provider transitionsProvider;

    private WMShellModule_ProvideDeskSwitchTransitionHandlerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8) {
        this.contextProvider = provider;
        this.desktopUserRepositoriesProvider = provider2;
        this.desktopStateProvider = provider3;
        this.transitionsProvider = provider4;
        this.displayControllerProvider = provider5;
        this.shellMainHandlerProvider = provider6;
        this.interactionJankMonitorProvider = provider7;
        this.snapControllerProvider = provider8;
    }

    public static WMShellModule_ProvideDeskSwitchTransitionHandlerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8) {
        return new WMShellModule_ProvideDeskSwitchTransitionHandlerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
    }

    public static DeskSwitchTransitionHandler provideDeskSwitchTransitionHandler(Context context, DesktopUserRepositories desktopUserRepositories, DesktopState desktopState, Transitions transitions, DisplayController displayController, Handler handler, InteractionJankMonitor interactionJankMonitor, SnapController snapController) {
        DeskSwitchTransitionHandler deskSwitchTransitionHandlerProvideDeskSwitchTransitionHandler = WMShellModule.provideDeskSwitchTransitionHandler(context, desktopUserRepositories, desktopState, transitions, displayController, handler, interactionJankMonitor, snapController);
        deskSwitchTransitionHandlerProvideDeskSwitchTransitionHandler.getClass();
        return deskSwitchTransitionHandlerProvideDeskSwitchTransitionHandler;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public DeskSwitchTransitionHandler get() {
        return provideDeskSwitchTransitionHandler((Context) this.contextProvider.get(), (DesktopUserRepositories) this.desktopUserRepositoriesProvider.get(), (DesktopState) this.desktopStateProvider.get(), (Transitions) this.transitionsProvider.get(), (DisplayController) this.displayControllerProvider.get(), (Handler) this.shellMainHandlerProvider.get(), (InteractionJankMonitor) this.interactionJankMonitorProvider.get(), (SnapController) this.snapControllerProvider.get());
    }
}
