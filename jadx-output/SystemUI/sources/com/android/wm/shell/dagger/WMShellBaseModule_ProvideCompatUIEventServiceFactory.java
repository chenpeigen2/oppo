package com.android.wm.shell.dagger;

import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.compatui.api.events.CompatUIEventService;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class WMShellBaseModule_ProvideCompatUIEventServiceFactory implements Factory {
    private final Provider backgroundExecutorProvider;
    private final Provider mainExecutorProvider;

    private WMShellBaseModule_ProvideCompatUIEventServiceFactory(Provider provider, Provider provider2) {
        this.mainExecutorProvider = provider;
        this.backgroundExecutorProvider = provider2;
    }

    public static WMShellBaseModule_ProvideCompatUIEventServiceFactory create(Provider provider, Provider provider2) {
        return new WMShellBaseModule_ProvideCompatUIEventServiceFactory(provider, provider2);
    }

    public static Optional<CompatUIEventService> provideCompatUIEventService(ShellExecutor shellExecutor, ShellExecutor shellExecutor2) {
        Optional<CompatUIEventService> optionalProvideCompatUIEventService = WMShellBaseModule.provideCompatUIEventService(shellExecutor, shellExecutor2);
        optionalProvideCompatUIEventService.getClass();
        return optionalProvideCompatUIEventService;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<CompatUIEventService> get() {
        return provideCompatUIEventService((ShellExecutor) this.mainExecutorProvider.get(), (ShellExecutor) this.backgroundExecutorProvider.get());
    }
}
