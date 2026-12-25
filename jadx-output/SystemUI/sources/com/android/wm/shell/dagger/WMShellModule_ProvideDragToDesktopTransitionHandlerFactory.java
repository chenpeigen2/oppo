package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.shared.desktopmode.DesktopConfig;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideDragToDesktopTransitionHandlerFactory implements Factory {
    private final Provider bubbleControllerProvider;
    private final Provider contextProvider;
    private final Provider desksOrganizerProvider;
    private final Provider desktopConfigProvider;
    private final Provider desktopStateProvider;
    private final Provider desktopUserRepositoriesProvider;
    private final Provider displayControllerProvider;
    private final Provider interactionJankMonitorProvider;
    private final Provider rootTaskDisplayAreaOrganizerProvider;
    private final Provider transitionsProvider;

    private WMShellModule_ProvideDragToDesktopTransitionHandlerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10) {
        this.contextProvider = provider;
        this.transitionsProvider = provider2;
        this.rootTaskDisplayAreaOrganizerProvider = provider3;
        this.desksOrganizerProvider = provider4;
        this.desktopUserRepositoriesProvider = provider5;
        this.interactionJankMonitorProvider = provider6;
        this.bubbleControllerProvider = provider7;
        this.desktopStateProvider = provider8;
        this.desktopConfigProvider = provider9;
        this.displayControllerProvider = provider10;
    }

    public static WMShellModule_ProvideDragToDesktopTransitionHandlerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10) {
        return new WMShellModule_ProvideDragToDesktopTransitionHandlerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10);
    }

    public static DragToDesktopTransitionHandler provideDragToDesktopTransitionHandler(Context context, Transitions transitions, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, DesksOrganizer desksOrganizer, DesktopUserRepositories desktopUserRepositories, InteractionJankMonitor interactionJankMonitor, Optional<BubbleController> optional, DesktopState desktopState, DesktopConfig desktopConfig, DisplayController displayController) {
        DragToDesktopTransitionHandler dragToDesktopTransitionHandlerProvideDragToDesktopTransitionHandler = WMShellModule.provideDragToDesktopTransitionHandler(context, transitions, rootTaskDisplayAreaOrganizer, desksOrganizer, desktopUserRepositories, interactionJankMonitor, optional, desktopState, desktopConfig, displayController);
        dragToDesktopTransitionHandlerProvideDragToDesktopTransitionHandler.getClass();
        return dragToDesktopTransitionHandlerProvideDragToDesktopTransitionHandler;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public DragToDesktopTransitionHandler get() {
        return provideDragToDesktopTransitionHandler((Context) this.contextProvider.get(), (Transitions) this.transitionsProvider.get(), (RootTaskDisplayAreaOrganizer) this.rootTaskDisplayAreaOrganizerProvider.get(), (DesksOrganizer) this.desksOrganizerProvider.get(), (DesktopUserRepositories) this.desktopUserRepositoriesProvider.get(), (InteractionJankMonitor) this.interactionJankMonitorProvider.get(), (Optional) this.bubbleControllerProvider.get(), (DesktopState) this.desktopStateProvider.get(), (DesktopConfig) this.desktopConfigProvider.get(), (DisplayController) this.displayControllerProvider.get());
    }
}
