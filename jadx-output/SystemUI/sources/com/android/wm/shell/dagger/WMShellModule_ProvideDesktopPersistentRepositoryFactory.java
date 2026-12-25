package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideDesktopPersistentRepositoryFactory implements Factory {
    private final Provider bgScopeProvider;
    private final Provider contextProvider;

    private WMShellModule_ProvideDesktopPersistentRepositoryFactory(Provider provider, Provider provider2) {
        this.contextProvider = provider;
        this.bgScopeProvider = provider2;
    }

    public static WMShellModule_ProvideDesktopPersistentRepositoryFactory create(Provider provider, Provider provider2) {
        return new WMShellModule_ProvideDesktopPersistentRepositoryFactory(provider, provider2);
    }

    public static DesktopPersistentRepository provideDesktopPersistentRepository(Context context, CoroutineScope coroutineScope) {
        DesktopPersistentRepository desktopPersistentRepositoryProvideDesktopPersistentRepository = WMShellModule.provideDesktopPersistentRepository(context, coroutineScope);
        desktopPersistentRepositoryProvideDesktopPersistentRepository.getClass();
        return desktopPersistentRepositoryProvideDesktopPersistentRepository;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public DesktopPersistentRepository get() {
        return provideDesktopPersistentRepository((Context) this.contextProvider.get(), (CoroutineScope) this.bgScopeProvider.get());
    }
}
