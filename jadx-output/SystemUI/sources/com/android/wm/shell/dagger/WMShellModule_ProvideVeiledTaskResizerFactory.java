package com.android.wm.shell.dagger;

import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.windowdecor.VeiledTaskResizer;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideVeiledTaskResizerFactory implements Factory {
    private final Provider desktopStateProvider;
    private final Provider displayControllerProvider;

    private WMShellModule_ProvideVeiledTaskResizerFactory(Provider provider, Provider provider2) {
        this.displayControllerProvider = provider;
        this.desktopStateProvider = provider2;
    }

    public static WMShellModule_ProvideVeiledTaskResizerFactory create(Provider provider, Provider provider2) {
        return new WMShellModule_ProvideVeiledTaskResizerFactory(provider, provider2);
    }

    public static VeiledTaskResizer provideVeiledTaskResizer(DisplayController displayController, DesktopState desktopState) {
        VeiledTaskResizer veiledTaskResizerProvideVeiledTaskResizer = WMShellModule.provideVeiledTaskResizer(displayController, desktopState);
        veiledTaskResizerProvideVeiledTaskResizer.getClass();
        return veiledTaskResizerProvideVeiledTaskResizer;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public VeiledTaskResizer get() {
        return provideVeiledTaskResizer((DisplayController) this.displayControllerProvider.get(), (DesktopState) this.desktopStateProvider.get());
    }
}
