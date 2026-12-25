package com.android.wm.shell.dagger;

import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.MultiDisplayDragMoveIndicatorController;
import com.android.wm.shell.windowdecor.MultiDisplayTaskMover;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideMultiDisplayTaskMoverFactory implements Factory {
    private final Provider displayControllerProvider;
    private final Provider indicatorControllerProvider;

    private WMShellModule_ProvideMultiDisplayTaskMoverFactory(Provider provider, Provider provider2) {
        this.displayControllerProvider = provider;
        this.indicatorControllerProvider = provider2;
    }

    public static WMShellModule_ProvideMultiDisplayTaskMoverFactory create(Provider provider, Provider provider2) {
        return new WMShellModule_ProvideMultiDisplayTaskMoverFactory(provider, provider2);
    }

    public static MultiDisplayTaskMover provideMultiDisplayTaskMover(DisplayController displayController, MultiDisplayDragMoveIndicatorController multiDisplayDragMoveIndicatorController) {
        MultiDisplayTaskMover multiDisplayTaskMoverProvideMultiDisplayTaskMover = WMShellModule.provideMultiDisplayTaskMover(displayController, multiDisplayDragMoveIndicatorController);
        multiDisplayTaskMoverProvideMultiDisplayTaskMover.getClass();
        return multiDisplayTaskMoverProvideMultiDisplayTaskMover;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public MultiDisplayTaskMover get() {
        return provideMultiDisplayTaskMover((DisplayController) this.displayControllerProvider.get(), (MultiDisplayDragMoveIndicatorController) this.indicatorControllerProvider.get());
    }
}
