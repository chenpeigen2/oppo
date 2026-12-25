package com.android.wm.shell.dagger;

import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import dagger.Lazy;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvidesDesktopTasksControllerFactory implements Factory {
    private final Provider desktopStateProvider;
    private final Provider desktopTasksControllerProvider;

    private WMShellBaseModule_ProvidesDesktopTasksControllerFactory(Provider provider, Provider provider2) {
        this.desktopStateProvider = provider;
        this.desktopTasksControllerProvider = provider2;
    }

    public static WMShellBaseModule_ProvidesDesktopTasksControllerFactory create(Provider provider, Provider provider2) {
        return new WMShellBaseModule_ProvidesDesktopTasksControllerFactory(provider, provider2);
    }

    public static Optional<DesktopTasksController> providesDesktopTasksController(DesktopState desktopState, Optional<Lazy> optional) {
        Optional<DesktopTasksController> optionalProvidesDesktopTasksController = WMShellBaseModule.providesDesktopTasksController(desktopState, optional);
        optionalProvidesDesktopTasksController.getClass();
        return optionalProvidesDesktopTasksController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<DesktopTasksController> get() {
        return providesDesktopTasksController((DesktopState) this.desktopStateProvider.get(), (Optional) this.desktopTasksControllerProvider.get());
    }
}
