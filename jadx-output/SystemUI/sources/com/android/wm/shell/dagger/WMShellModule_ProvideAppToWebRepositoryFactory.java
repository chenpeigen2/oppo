package com.android.wm.shell.dagger;

import com.android.wm.shell.apptoweb.AppToWebRepository;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl;
import com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideAppToWebRepositoryFactory implements Factory {
    private final Provider appToWebRepositoryImplProvider;
    private final Provider desktopModeWindowDecorViewModelProvider;

    private WMShellModule_ProvideAppToWebRepositoryFactory(Provider provider, Provider provider2) {
        this.appToWebRepositoryImplProvider = provider;
        this.desktopModeWindowDecorViewModelProvider = provider2;
    }

    public static WMShellModule_ProvideAppToWebRepositoryFactory create(Provider provider, Provider provider2) {
        return new WMShellModule_ProvideAppToWebRepositoryFactory(provider, provider2);
    }

    public static AppToWebRepository provideAppToWebRepository(AppToWebRepositoryImpl appToWebRepositoryImpl, Optional<DesktopModeWindowDecorViewModel> optional) {
        AppToWebRepository appToWebRepositoryProvideAppToWebRepository = WMShellModule.provideAppToWebRepository(appToWebRepositoryImpl, optional);
        appToWebRepositoryProvideAppToWebRepository.getClass();
        return appToWebRepositoryProvideAppToWebRepository;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public AppToWebRepository get() {
        return provideAppToWebRepository((AppToWebRepositoryImpl) this.appToWebRepositoryImplProvider.get(), (Optional) this.desktopModeWindowDecorViewModelProvider.get());
    }
}
