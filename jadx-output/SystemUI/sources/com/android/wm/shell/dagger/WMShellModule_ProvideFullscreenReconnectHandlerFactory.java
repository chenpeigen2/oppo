package com.android.wm.shell.dagger;

import android.app.KeyguardManager;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.fullscreen.FullscreenReconnectHandler;
import com.android.wm.shell.recents.RecentTasksController;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideFullscreenReconnectHandlerFactory implements Factory {
    private final Provider desktopStateProvider;
    private final Provider displayControllerProvider;
    private final Provider keyguardManagerProvider;
    private final Provider recentTasksControllerProvider;
    private final Provider rootTaskDisplayAreaOrganizerProvider;
    private final Provider shellControllerProvider;
    private final Provider shellInitProvider;
    private final Provider shellTaskOrganizerProvider;
    private final Provider splitScreenControllerProvider;
    private final Provider transitionsProvider;

    private WMShellModule_ProvideFullscreenReconnectHandlerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10) {
        this.keyguardManagerProvider = provider;
        this.displayControllerProvider = provider2;
        this.transitionsProvider = provider3;
        this.shellTaskOrganizerProvider = provider4;
        this.recentTasksControllerProvider = provider5;
        this.rootTaskDisplayAreaOrganizerProvider = provider6;
        this.desktopStateProvider = provider7;
        this.splitScreenControllerProvider = provider8;
        this.shellControllerProvider = provider9;
        this.shellInitProvider = provider10;
    }

    public static WMShellModule_ProvideFullscreenReconnectHandlerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10) {
        return new WMShellModule_ProvideFullscreenReconnectHandlerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10);
    }

    public static FullscreenReconnectHandler provideFullscreenReconnectHandler(KeyguardManager keyguardManager, DisplayController displayController, Transitions transitions, ShellTaskOrganizer shellTaskOrganizer, Optional<RecentTasksController> optional, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, DesktopState desktopState, Optional<SplitScreenController> optional2, ShellController shellController, ShellInit shellInit) {
        FullscreenReconnectHandler fullscreenReconnectHandlerProvideFullscreenReconnectHandler = WMShellModule.provideFullscreenReconnectHandler(keyguardManager, displayController, transitions, shellTaskOrganizer, optional, rootTaskDisplayAreaOrganizer, desktopState, optional2, shellController, shellInit);
        fullscreenReconnectHandlerProvideFullscreenReconnectHandler.getClass();
        return fullscreenReconnectHandlerProvideFullscreenReconnectHandler;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public FullscreenReconnectHandler get() {
        return provideFullscreenReconnectHandler((KeyguardManager) this.keyguardManagerProvider.get(), (DisplayController) this.displayControllerProvider.get(), (Transitions) this.transitionsProvider.get(), (ShellTaskOrganizer) this.shellTaskOrganizerProvider.get(), (Optional) this.recentTasksControllerProvider.get(), (RootTaskDisplayAreaOrganizer) this.rootTaskDisplayAreaOrganizerProvider.get(), (DesktopState) this.desktopStateProvider.get(), (Optional) this.splitScreenControllerProvider.get(), (ShellController) this.shellControllerProvider.get(), (ShellInit) this.shellInitProvider.get());
    }
}
