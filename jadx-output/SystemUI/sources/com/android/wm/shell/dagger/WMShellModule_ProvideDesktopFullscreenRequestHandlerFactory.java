package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.common.ClientFullscreenRequestController;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.clientfullscreenrequest.DesktopFullscreenRequestHandler;
import com.android.wm.shell.desktopmode.desktopwallpaperactivity.DesktopWallpaperActivityTokenProvider;
import com.android.wm.shell.desktopmode.multidesks.DesksController;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideDesktopFullscreenRequestHandlerFactory implements Factory {
    private final Provider clientFullscreenRequestControllerProvider;
    private final Provider contextProvider;
    private final Provider desksControllerProvider;
    private final Provider desksOrganizerProvider;
    private final Provider desktopUserRepositoriesProvider;
    private final Provider desktopWallpaperActivityTokenProvider;
    private final Provider displayControllerProvider;
    private final Provider shellInitProvider;

    private WMShellModule_ProvideDesktopFullscreenRequestHandlerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8) {
        this.shellInitProvider = provider;
        this.contextProvider = provider2;
        this.desktopUserRepositoriesProvider = provider3;
        this.desksOrganizerProvider = provider4;
        this.desksControllerProvider = provider5;
        this.desktopWallpaperActivityTokenProvider = provider6;
        this.displayControllerProvider = provider7;
        this.clientFullscreenRequestControllerProvider = provider8;
    }

    public static WMShellModule_ProvideDesktopFullscreenRequestHandlerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8) {
        return new WMShellModule_ProvideDesktopFullscreenRequestHandlerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
    }

    public static DesktopFullscreenRequestHandler provideDesktopFullscreenRequestHandler(ShellInit shellInit, Context context, DesktopUserRepositories desktopUserRepositories, DesksOrganizer desksOrganizer, DesksController desksController, DesktopWallpaperActivityTokenProvider desktopWallpaperActivityTokenProvider, DisplayController displayController, Optional<ClientFullscreenRequestController> optional) {
        DesktopFullscreenRequestHandler desktopFullscreenRequestHandlerProvideDesktopFullscreenRequestHandler = WMShellModule.provideDesktopFullscreenRequestHandler(shellInit, context, desktopUserRepositories, desksOrganizer, desksController, desktopWallpaperActivityTokenProvider, displayController, optional);
        desktopFullscreenRequestHandlerProvideDesktopFullscreenRequestHandler.getClass();
        return desktopFullscreenRequestHandlerProvideDesktopFullscreenRequestHandler;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public DesktopFullscreenRequestHandler get() {
        return provideDesktopFullscreenRequestHandler((ShellInit) this.shellInitProvider.get(), (Context) this.contextProvider.get(), (DesktopUserRepositories) this.desktopUserRepositoriesProvider.get(), (DesksOrganizer) this.desksOrganizerProvider.get(), (DesksController) this.desksControllerProvider.get(), (DesktopWallpaperActivityTokenProvider) this.desktopWallpaperActivityTokenProvider.get(), (DisplayController) this.displayControllerProvider.get(), (Optional) this.clientFullscreenRequestControllerProvider.get());
    }
}
