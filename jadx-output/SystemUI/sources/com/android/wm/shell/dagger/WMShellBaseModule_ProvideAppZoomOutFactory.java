package com.android.wm.shell.dagger;

import com.android.wm.shell.appzoomout.AppZoomOut;
import com.android.wm.shell.appzoomout.AppZoomOutController;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideAppZoomOutFactory implements Factory {
    private final Provider appZoomOutControllerProvider;

    private WMShellBaseModule_ProvideAppZoomOutFactory(Provider provider) {
        this.appZoomOutControllerProvider = provider;
    }

    public static WMShellBaseModule_ProvideAppZoomOutFactory create(Provider provider) {
        return new WMShellBaseModule_ProvideAppZoomOutFactory(provider);
    }

    public static Optional<AppZoomOut> provideAppZoomOut(Optional<AppZoomOutController> optional) {
        Optional<AppZoomOut> optionalProvideAppZoomOut = WMShellBaseModule.provideAppZoomOut(optional);
        optionalProvideAppZoomOut.getClass();
        return optionalProvideAppZoomOut;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<AppZoomOut> get() {
        return provideAppZoomOut((Optional) this.appZoomOutControllerProvider.get());
    }
}
