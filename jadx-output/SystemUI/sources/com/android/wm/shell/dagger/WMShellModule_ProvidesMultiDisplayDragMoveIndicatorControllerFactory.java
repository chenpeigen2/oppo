package com.android.wm.shell.dagger;

import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.MultiDisplayDragMoveIndicatorController;
import com.android.wm.shell.common.MultiDisplayDragMoveIndicatorSurface;
import com.android.wm.shell.desktopmode.ShellDesktopState;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvidesMultiDisplayDragMoveIndicatorControllerFactory implements Factory {
    private final Provider displayControllerProvider;
    private final Provider multiDisplayDragMoveIndicatorSurfaceFactoryProvider;
    private final Provider rootTaskDisplayAreaOrganizerProvider;
    private final Provider shellDesktopStateProvider;

    private WMShellModule_ProvidesMultiDisplayDragMoveIndicatorControllerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        this.displayControllerProvider = provider;
        this.rootTaskDisplayAreaOrganizerProvider = provider2;
        this.multiDisplayDragMoveIndicatorSurfaceFactoryProvider = provider3;
        this.shellDesktopStateProvider = provider4;
    }

    public static WMShellModule_ProvidesMultiDisplayDragMoveIndicatorControllerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        return new WMShellModule_ProvidesMultiDisplayDragMoveIndicatorControllerFactory(provider, provider2, provider3, provider4);
    }

    public static MultiDisplayDragMoveIndicatorController providesMultiDisplayDragMoveIndicatorController(DisplayController displayController, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, MultiDisplayDragMoveIndicatorSurface.Factory factory, ShellDesktopState shellDesktopState) {
        MultiDisplayDragMoveIndicatorController multiDisplayDragMoveIndicatorControllerProvidesMultiDisplayDragMoveIndicatorController = WMShellModule.providesMultiDisplayDragMoveIndicatorController(displayController, rootTaskDisplayAreaOrganizer, factory, shellDesktopState);
        multiDisplayDragMoveIndicatorControllerProvidesMultiDisplayDragMoveIndicatorController.getClass();
        return multiDisplayDragMoveIndicatorControllerProvidesMultiDisplayDragMoveIndicatorController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public MultiDisplayDragMoveIndicatorController get() {
        return providesMultiDisplayDragMoveIndicatorController((DisplayController) this.displayControllerProvider.get(), (RootTaskDisplayAreaOrganizer) this.rootTaskDisplayAreaOrganizerProvider.get(), (MultiDisplayDragMoveIndicatorSurface.Factory) this.multiDisplayDragMoveIndicatorSurfaceFactoryProvider.get(), (ShellDesktopState) this.shellDesktopStateProvider.get());
    }
}
