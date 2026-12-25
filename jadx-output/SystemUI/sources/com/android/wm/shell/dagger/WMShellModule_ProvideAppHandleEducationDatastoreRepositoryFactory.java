package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.desktopmode.education.data.AppHandleEducationDatastoreRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideAppHandleEducationDatastoreRepositoryFactory implements Factory {
    private final Provider contextProvider;

    private WMShellModule_ProvideAppHandleEducationDatastoreRepositoryFactory(Provider provider) {
        this.contextProvider = provider;
    }

    public static WMShellModule_ProvideAppHandleEducationDatastoreRepositoryFactory create(Provider provider) {
        return new WMShellModule_ProvideAppHandleEducationDatastoreRepositoryFactory(provider);
    }

    public static AppHandleEducationDatastoreRepository provideAppHandleEducationDatastoreRepository(Context context) {
        AppHandleEducationDatastoreRepository appHandleEducationDatastoreRepositoryProvideAppHandleEducationDatastoreRepository = WMShellModule.provideAppHandleEducationDatastoreRepository(context);
        appHandleEducationDatastoreRepositoryProvideAppHandleEducationDatastoreRepository.getClass();
        return appHandleEducationDatastoreRepositoryProvideAppHandleEducationDatastoreRepository;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public AppHandleEducationDatastoreRepository get() {
        return provideAppHandleEducationDatastoreRepository((Context) this.contextProvider.get());
    }
}
