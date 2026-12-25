package com.android.wm.shell.dagger;

import com.oplus.zoom.ZoomController;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class WMShellBaseModule_ProvideOplusZoomControllerFactory implements Factory {
    private final Provider oplusZoomControllerProvider;

    private WMShellBaseModule_ProvideOplusZoomControllerFactory(Provider provider) {
        this.oplusZoomControllerProvider = provider;
    }

    public static WMShellBaseModule_ProvideOplusZoomControllerFactory create(Provider provider) {
        return new WMShellBaseModule_ProvideOplusZoomControllerFactory(provider);
    }

    public static Optional<ZoomController> provideOplusZoomController(Optional<ZoomController> optional) {
        Optional<ZoomController> optionalProvideOplusZoomController = WMShellBaseModule.provideOplusZoomController(optional);
        optionalProvideOplusZoomController.getClass();
        return optionalProvideOplusZoomController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<ZoomController> get() {
        return provideOplusZoomController((Optional) this.oplusZoomControllerProvider.get());
    }
}
