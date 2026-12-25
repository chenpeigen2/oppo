package com.android.wm.shell.dagger;

import android.content.Context;
import android.os.Handler;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.desktopmode.CloseDesktopTaskTransitionHandler;
import com.android.wm.shell.desktopmode.DesktopImmersiveController;
import com.android.wm.shell.desktopmode.DesktopMinimizationTransitionHandler;
import com.android.wm.shell.desktopmode.DesktopMixedTransitionHandler;
import com.android.wm.shell.desktopmode.DesktopModeDragAndDropTransitionHandler;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.clientfullscreenrequest.DesktopFullscreenRequestHandler;
import com.android.wm.shell.desktopmode.compatui.SystemModalsTransitionHandler;
import com.android.wm.shell.desktopmode.multidesks.DeskSwitchTransitionHandler;
import com.android.wm.shell.desktopmode.multidesks.DesksTransitionObserver;
import com.android.wm.shell.freeform.FreeformTaskTransitionHandler;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideDesktopMixedTransitionHandlerFactory implements Factory {
    private final Provider closeDesktopTaskTransitionHandlerProvider;
    private final Provider contextProvider;
    private final Provider deskSwitchTransitionHandlerProvider;
    private final Provider desksTransitionObserverProvider;
    private final Provider desktopFullscreenRequestHandlerProvider;
    private final Provider desktopImmersiveControllerProvider;
    private final Provider desktopMinimizationTransitionHandlerProvider;
    private final Provider desktopModeDragAndDropTransitionHandlerProvider;
    private final Provider desktopStateProvider;
    private final Provider desktopUserRepositoriesProvider;
    private final Provider freeformTaskTransitionHandlerProvider;
    private final Provider handlerProvider;
    private final Provider interactionJankMonitorProvider;
    private final Provider rootTaskDisplayAreaOrganizerProvider;
    private final Provider shellInitProvider;
    private final Provider systemModalsTransitionHandlerProvider;
    private final Provider transitionsProvider;

    private WMShellModule_ProvideDesktopMixedTransitionHandlerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14, Provider provider15, Provider provider16, Provider provider17) {
        this.contextProvider = provider;
        this.transitionsProvider = provider2;
        this.desktopUserRepositoriesProvider = provider3;
        this.freeformTaskTransitionHandlerProvider = provider4;
        this.closeDesktopTaskTransitionHandlerProvider = provider5;
        this.desktopFullscreenRequestHandlerProvider = provider6;
        this.desktopImmersiveControllerProvider = provider7;
        this.desktopMinimizationTransitionHandlerProvider = provider8;
        this.desktopModeDragAndDropTransitionHandlerProvider = provider9;
        this.systemModalsTransitionHandlerProvider = provider10;
        this.interactionJankMonitorProvider = provider11;
        this.handlerProvider = provider12;
        this.shellInitProvider = provider13;
        this.rootTaskDisplayAreaOrganizerProvider = provider14;
        this.desktopStateProvider = provider15;
        this.desksTransitionObserverProvider = provider16;
        this.deskSwitchTransitionHandlerProvider = provider17;
    }

    public static WMShellModule_ProvideDesktopMixedTransitionHandlerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14, Provider provider15, Provider provider16, Provider provider17) {
        return new WMShellModule_ProvideDesktopMixedTransitionHandlerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15, provider16, provider17);
    }

    public static Optional<DesktopMixedTransitionHandler> provideDesktopMixedTransitionHandler(Context context, Transitions transitions, DesktopUserRepositories desktopUserRepositories, FreeformTaskTransitionHandler freeformTaskTransitionHandler, CloseDesktopTaskTransitionHandler closeDesktopTaskTransitionHandler, DesktopFullscreenRequestHandler desktopFullscreenRequestHandler, Optional<DesktopImmersiveController> optional, DesktopMinimizationTransitionHandler desktopMinimizationTransitionHandler, DesktopModeDragAndDropTransitionHandler desktopModeDragAndDropTransitionHandler, Optional<SystemModalsTransitionHandler> optional2, InteractionJankMonitor interactionJankMonitor, Handler handler, ShellInit shellInit, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, DesktopState desktopState, Optional<DesksTransitionObserver> optional3, DeskSwitchTransitionHandler deskSwitchTransitionHandler) {
        Optional<DesktopMixedTransitionHandler> optionalProvideDesktopMixedTransitionHandler = WMShellModule.provideDesktopMixedTransitionHandler(context, transitions, desktopUserRepositories, freeformTaskTransitionHandler, closeDesktopTaskTransitionHandler, desktopFullscreenRequestHandler, optional, desktopMinimizationTransitionHandler, desktopModeDragAndDropTransitionHandler, optional2, interactionJankMonitor, handler, shellInit, rootTaskDisplayAreaOrganizer, desktopState, optional3, deskSwitchTransitionHandler);
        optionalProvideDesktopMixedTransitionHandler.getClass();
        return optionalProvideDesktopMixedTransitionHandler;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<DesktopMixedTransitionHandler> get() {
        return provideDesktopMixedTransitionHandler((Context) this.contextProvider.get(), (Transitions) this.transitionsProvider.get(), (DesktopUserRepositories) this.desktopUserRepositoriesProvider.get(), (FreeformTaskTransitionHandler) this.freeformTaskTransitionHandlerProvider.get(), (CloseDesktopTaskTransitionHandler) this.closeDesktopTaskTransitionHandlerProvider.get(), (DesktopFullscreenRequestHandler) this.desktopFullscreenRequestHandlerProvider.get(), (Optional) this.desktopImmersiveControllerProvider.get(), (DesktopMinimizationTransitionHandler) this.desktopMinimizationTransitionHandlerProvider.get(), (DesktopModeDragAndDropTransitionHandler) this.desktopModeDragAndDropTransitionHandlerProvider.get(), (Optional) this.systemModalsTransitionHandlerProvider.get(), (InteractionJankMonitor) this.interactionJankMonitorProvider.get(), (Handler) this.handlerProvider.get(), (ShellInit) this.shellInitProvider.get(), (RootTaskDisplayAreaOrganizer) this.rootTaskDisplayAreaOrganizerProvider.get(), (DesktopState) this.desktopStateProvider.get(), (Optional) this.desksTransitionObserverProvider.get(), (DeskSwitchTransitionHandler) this.deskSwitchTransitionHandlerProvider.get());
    }
}
