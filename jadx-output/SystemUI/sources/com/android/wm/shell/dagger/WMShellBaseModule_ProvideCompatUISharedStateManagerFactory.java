package com.android.wm.shell.dagger;

import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.compatui.api.CompatUISharedRepositoryCleanUp;
import com.android.wm.shell.compatui.api.CompatUISharedStateRepository;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideCompatUISharedStateManagerFactory implements Factory {
    private final Provider sharedStateRepositoryProvider;
    private final Provider shellInitProvider;
    private final Provider shellTaskOrganizerProvider;

    private WMShellBaseModule_ProvideCompatUISharedStateManagerFactory(Provider provider, Provider provider2, Provider provider3) {
        this.shellInitProvider = provider;
        this.shellTaskOrganizerProvider = provider2;
        this.sharedStateRepositoryProvider = provider3;
    }

    public static WMShellBaseModule_ProvideCompatUISharedStateManagerFactory create(Provider provider, Provider provider2, Provider provider3) {
        return new WMShellBaseModule_ProvideCompatUISharedStateManagerFactory(provider, provider2, provider3);
    }

    public static Optional<CompatUISharedRepositoryCleanUp> provideCompatUISharedStateManager(ShellInit shellInit, ShellTaskOrganizer shellTaskOrganizer, CompatUISharedStateRepository compatUISharedStateRepository) {
        Optional<CompatUISharedRepositoryCleanUp> optionalProvideCompatUISharedStateManager = WMShellBaseModule.provideCompatUISharedStateManager(shellInit, shellTaskOrganizer, compatUISharedStateRepository);
        optionalProvideCompatUISharedStateManager.getClass();
        return optionalProvideCompatUISharedStateManager;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<CompatUISharedRepositoryCleanUp> get() {
        return provideCompatUISharedStateManager((ShellInit) this.shellInitProvider.get(), (ShellTaskOrganizer) this.shellTaskOrganizerProvider.get(), (CompatUISharedStateRepository) this.sharedStateRepositoryProvider.get());
    }
}
