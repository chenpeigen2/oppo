package com.android.wm.shell.dagger;

import com.android.wm.shell.packageupdate.PackageUpdateController;
import dagger.Lazy;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvidePackageUpdateControllerFactory implements Factory {
    private final Provider packageUpdateControllerLazyProvider;

    private WMShellBaseModule_ProvidePackageUpdateControllerFactory(Provider provider) {
        this.packageUpdateControllerLazyProvider = provider;
    }

    public static WMShellBaseModule_ProvidePackageUpdateControllerFactory create(Provider provider) {
        return new WMShellBaseModule_ProvidePackageUpdateControllerFactory(provider);
    }

    public static Optional<PackageUpdateController> providePackageUpdateController(Optional<Lazy> optional) {
        Optional<PackageUpdateController> optionalProvidePackageUpdateController = WMShellBaseModule.providePackageUpdateController(optional);
        optionalProvidePackageUpdateController.getClass();
        return optionalProvidePackageUpdateController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<PackageUpdateController> get() {
        return providePackageUpdateController((Optional) this.packageUpdateControllerLazyProvider.get());
    }
}
