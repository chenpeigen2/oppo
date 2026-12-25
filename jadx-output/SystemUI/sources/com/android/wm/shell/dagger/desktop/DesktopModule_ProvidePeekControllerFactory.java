package com.android.wm.shell.dagger.desktop;

import android.content.Context;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.desktopwallpaperactivity.DesktopWallpaperActivityTokenProvider;
import com.android.wm.shell.desktopmode.desktopwallpaperactivity.DesktopWallpaperActivityUtils;
import com.android.wm.shell.desktopmode.homescreenpeeking.DesktopHomeScreenPeekController;
import com.android.wm.shell.desktopmode.homescreenpeeking.DesktopHomeScreenPeekTransitionHandler;
import com.android.wm.shell.sysui.ShellController;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DesktopModule_ProvidePeekControllerFactory implements Factory {
    private final Provider contextProvider;
    private final Provider desktopUserRepositoriesProvider;
    private final Provider desktopWallpaperActivityTokenProvider;
    private final Provider desktopWallpaperActivityUtilsProvider;
    private final Provider displayControllerProvider;
    private final Provider peekTransitionHandlerLazyProvider;
    private final Provider shellControllerProvider;
    private final Provider shellTaskOrganizerProvider;

    private DesktopModule_ProvidePeekControllerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8) {
        this.contextProvider = provider;
        this.peekTransitionHandlerLazyProvider = provider2;
        this.displayControllerProvider = provider3;
        this.shellControllerProvider = provider4;
        this.desktopUserRepositoriesProvider = provider5;
        this.shellTaskOrganizerProvider = provider6;
        this.desktopWallpaperActivityUtilsProvider = provider7;
        this.desktopWallpaperActivityTokenProvider = provider8;
    }

    public static DesktopModule_ProvidePeekControllerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8) {
        return new DesktopModule_ProvidePeekControllerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
    }

    public static DesktopHomeScreenPeekController providePeekController(Context context, DesktopHomeScreenPeekTransitionHandler desktopHomeScreenPeekTransitionHandler, DisplayController displayController, ShellController shellController, DesktopUserRepositories desktopUserRepositories, ShellTaskOrganizer shellTaskOrganizer, DesktopWallpaperActivityUtils desktopWallpaperActivityUtils, DesktopWallpaperActivityTokenProvider desktopWallpaperActivityTokenProvider) {
        DesktopHomeScreenPeekController desktopHomeScreenPeekControllerProvidePeekController = DesktopModule.providePeekController(context, desktopHomeScreenPeekTransitionHandler, displayController, shellController, desktopUserRepositories, shellTaskOrganizer, desktopWallpaperActivityUtils, desktopWallpaperActivityTokenProvider);
        desktopHomeScreenPeekControllerProvidePeekController.getClass();
        return desktopHomeScreenPeekControllerProvidePeekController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public DesktopHomeScreenPeekController get() {
        return providePeekController((Context) this.contextProvider.get(), (DesktopHomeScreenPeekTransitionHandler) this.peekTransitionHandlerLazyProvider.get(), (DisplayController) this.displayControllerProvider.get(), (ShellController) this.shellControllerProvider.get(), (DesktopUserRepositories) this.desktopUserRepositoriesProvider.get(), (ShellTaskOrganizer) this.shellTaskOrganizerProvider.get(), (DesktopWallpaperActivityUtils) this.desktopWallpaperActivityUtilsProvider.get(), (DesktopWallpaperActivityTokenProvider) this.desktopWallpaperActivityTokenProvider.get());
    }
}
