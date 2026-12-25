package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.desktopmode.education.AppHandleEducationFilter;
import com.android.wm.shell.desktopmode.education.data.AppHandleEducationDatastoreRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideAppHandleEducationFilterFactory implements Factory {
    private final Provider appHandleEducationDatastoreRepositoryProvider;
    private final Provider contextProvider;

    private WMShellModule_ProvideAppHandleEducationFilterFactory(Provider provider, Provider provider2) {
        this.contextProvider = provider;
        this.appHandleEducationDatastoreRepositoryProvider = provider2;
    }

    public static WMShellModule_ProvideAppHandleEducationFilterFactory create(Provider provider, Provider provider2) {
        return new WMShellModule_ProvideAppHandleEducationFilterFactory(provider, provider2);
    }

    public static AppHandleEducationFilter provideAppHandleEducationFilter(Context context, AppHandleEducationDatastoreRepository appHandleEducationDatastoreRepository) {
        AppHandleEducationFilter appHandleEducationFilterProvideAppHandleEducationFilter = WMShellModule.provideAppHandleEducationFilter(context, appHandleEducationDatastoreRepository);
        appHandleEducationFilterProvideAppHandleEducationFilter.getClass();
        return appHandleEducationFilterProvideAppHandleEducationFilter;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public AppHandleEducationFilter get() {
        return provideAppHandleEducationFilter((Context) this.contextProvider.get(), (AppHandleEducationDatastoreRepository) this.appHandleEducationDatastoreRepositoryProvider.get());
    }
}
