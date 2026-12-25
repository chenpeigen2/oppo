package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.apptoweb.data.AppToWebDatastoreRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideAppToWebDatastoreRepositoryFactory implements Factory {
    private final Provider bgCoroutineScopeProvider;
    private final Provider contextProvider;

    private WMShellModule_ProvideAppToWebDatastoreRepositoryFactory(Provider provider, Provider provider2) {
        this.contextProvider = provider;
        this.bgCoroutineScopeProvider = provider2;
    }

    public static WMShellModule_ProvideAppToWebDatastoreRepositoryFactory create(Provider provider, Provider provider2) {
        return new WMShellModule_ProvideAppToWebDatastoreRepositoryFactory(provider, provider2);
    }

    public static AppToWebDatastoreRepository provideAppToWebDatastoreRepository(Context context, CoroutineScope coroutineScope) {
        AppToWebDatastoreRepository appToWebDatastoreRepositoryProvideAppToWebDatastoreRepository = WMShellModule.provideAppToWebDatastoreRepository(context, coroutineScope);
        appToWebDatastoreRepositoryProvideAppToWebDatastoreRepository.getClass();
        return appToWebDatastoreRepositoryProvideAppToWebDatastoreRepository;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public AppToWebDatastoreRepository get() {
        return provideAppToWebDatastoreRepository((Context) this.contextProvider.get(), (CoroutineScope) this.bgCoroutineScopeProvider.get());
    }
}
