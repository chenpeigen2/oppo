package com.android.wm.shell.dagger;

import com.oplus.zoom.IZoom;
import com.oplus.zoom.ZoomController;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class WMShellBaseModule_ProvideOplusZoomFactory implements Factory {
    private final Provider zoomControllerProvider;

    private WMShellBaseModule_ProvideOplusZoomFactory(Provider provider) {
        this.zoomControllerProvider = provider;
    }

    public static WMShellBaseModule_ProvideOplusZoomFactory create(Provider provider) {
        return new WMShellBaseModule_ProvideOplusZoomFactory(provider);
    }

    public static Optional<IZoom> provideOplusZoom(Optional<ZoomController> optional) {
        Optional<IZoom> optionalProvideOplusZoom = WMShellBaseModule.provideOplusZoom(optional);
        optionalProvideOplusZoom.getClass();
        return optionalProvideOplusZoom;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<IZoom> get() {
        return provideOplusZoom((Optional) this.zoomControllerProvider.get());
    }
}
