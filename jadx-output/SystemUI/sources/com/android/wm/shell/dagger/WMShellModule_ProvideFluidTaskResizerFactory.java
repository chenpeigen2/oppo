package com.android.wm.shell.dagger;

import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.windowdecor.FluidTaskResizer;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideFluidTaskResizerFactory implements Factory {
    private final Provider desktopStateProvider;
    private final Provider displayControllerProvider;
    private final Provider taskOrganizerProvider;

    private WMShellModule_ProvideFluidTaskResizerFactory(Provider provider, Provider provider2, Provider provider3) {
        this.taskOrganizerProvider = provider;
        this.displayControllerProvider = provider2;
        this.desktopStateProvider = provider3;
    }

    public static WMShellModule_ProvideFluidTaskResizerFactory create(Provider provider, Provider provider2, Provider provider3) {
        return new WMShellModule_ProvideFluidTaskResizerFactory(provider, provider2, provider3);
    }

    public static FluidTaskResizer provideFluidTaskResizer(ShellTaskOrganizer shellTaskOrganizer, DisplayController displayController, DesktopState desktopState) {
        FluidTaskResizer fluidTaskResizerProvideFluidTaskResizer = WMShellModule.provideFluidTaskResizer(shellTaskOrganizer, displayController, desktopState);
        fluidTaskResizerProvideFluidTaskResizer.getClass();
        return fluidTaskResizerProvideFluidTaskResizer;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public FluidTaskResizer get() {
        return provideFluidTaskResizer((ShellTaskOrganizer) this.taskOrganizerProvider.get(), (DisplayController) this.displayControllerProvider.get(), (DesktopState) this.desktopStateProvider.get());
    }
}
