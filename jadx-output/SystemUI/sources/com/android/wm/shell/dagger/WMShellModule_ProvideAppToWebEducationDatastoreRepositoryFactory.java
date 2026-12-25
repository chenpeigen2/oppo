package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.desktopmode.education.data.AppToWebEducationDatastoreRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideAppToWebEducationDatastoreRepositoryFactory implements Factory {
    private final Provider contextProvider;

    private WMShellModule_ProvideAppToWebEducationDatastoreRepositoryFactory(Provider provider) {
        this.contextProvider = provider;
    }

    public static WMShellModule_ProvideAppToWebEducationDatastoreRepositoryFactory create(Provider provider) {
        return new WMShellModule_ProvideAppToWebEducationDatastoreRepositoryFactory(provider);
    }

    public static AppToWebEducationDatastoreRepository provideAppToWebEducationDatastoreRepository(Context context) {
        AppToWebEducationDatastoreRepository appToWebEducationDatastoreRepositoryProvideAppToWebEducationDatastoreRepository = WMShellModule.provideAppToWebEducationDatastoreRepository(context);
        appToWebEducationDatastoreRepositoryProvideAppToWebEducationDatastoreRepository.getClass();
        return appToWebEducationDatastoreRepositoryProvideAppToWebEducationDatastoreRepository;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public AppToWebEducationDatastoreRepository get() {
        return provideAppToWebEducationDatastoreRepository((Context) this.contextProvider.get());
    }
}
