package com.android.wm.shell.dagger;

import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.bubbles.BubbleHelper;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.recents.RecentTasksController;
import com.android.wm.shell.recents.RecentsTransitionHandler;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.HomeTransitionObserver;
import com.android.wm.shell.transition.Transitions;
import com.oplus.zoom.ZoomController;
import dagger.Lazy;
import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideRecentsTransitionHandlerFactory implements Factory {
    private final Provider bubbleHelperProvider;
    private final Provider desksOrganizerProvider;
    private final Provider displayControllerProvider;
    private final Provider homeTransitionObserverProvider;
    private final Provider pipTransitionControllerProvider;
    private final Provider recentTasksControllerProvider;
    private final Provider shellInitProvider;
    private final Provider shellTaskOrganizerProvider;
    private final Provider transitionsProvider;
    private final Provider zoomControllerProvider;

    private WMShellModule_ProvideRecentsTransitionHandlerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10) {
        this.shellInitProvider = provider;
        this.shellTaskOrganizerProvider = provider2;
        this.transitionsProvider = provider3;
        this.recentTasksControllerProvider = provider4;
        this.homeTransitionObserverProvider = provider5;
        this.zoomControllerProvider = provider6;
        this.displayControllerProvider = provider7;
        this.desksOrganizerProvider = provider8;
        this.bubbleHelperProvider = provider9;
        this.pipTransitionControllerProvider = provider10;
    }

    public static WMShellModule_ProvideRecentsTransitionHandlerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10) {
        return new WMShellModule_ProvideRecentsTransitionHandlerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10);
    }

    public static RecentsTransitionHandler provideRecentsTransitionHandler(ShellInit shellInit, ShellTaskOrganizer shellTaskOrganizer, Transitions transitions, Optional<RecentTasksController> optional, HomeTransitionObserver homeTransitionObserver, ZoomController zoomController, DisplayController displayController, DesksOrganizer desksOrganizer, BubbleHelper bubbleHelper, Lazy lazy) {
        RecentsTransitionHandler recentsTransitionHandlerProvideRecentsTransitionHandler = WMShellModule.provideRecentsTransitionHandler(shellInit, shellTaskOrganizer, transitions, optional, homeTransitionObserver, zoomController, displayController, desksOrganizer, bubbleHelper, lazy);
        recentsTransitionHandlerProvideRecentsTransitionHandler.getClass();
        return recentsTransitionHandlerProvideRecentsTransitionHandler;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public RecentsTransitionHandler get() {
        return provideRecentsTransitionHandler((ShellInit) this.shellInitProvider.get(), (ShellTaskOrganizer) this.shellTaskOrganizerProvider.get(), (Transitions) this.transitionsProvider.get(), (Optional) this.recentTasksControllerProvider.get(), (HomeTransitionObserver) this.homeTransitionObserverProvider.get(), (ZoomController) this.zoomControllerProvider.get(), (DisplayController) this.displayControllerProvider.get(), (DesksOrganizer) this.desksOrganizerProvider.get(), (BubbleHelper) this.bubbleHelperProvider.get(), DoubleCheck.lazy(this.pipTransitionControllerProvider));
    }
}
