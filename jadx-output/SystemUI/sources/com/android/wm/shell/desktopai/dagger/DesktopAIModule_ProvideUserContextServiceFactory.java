package com.android.wm.shell.desktopai.dagger;

import com.android.wm.shell.desktopai.api.ITriggerManager;
import com.android.wm.shell.desktopai.api.IUserContextService;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DesktopAIModule_ProvideUserContextServiceFactory implements Factory {
    private final Provider triggerManagerProvider;

    private DesktopAIModule_ProvideUserContextServiceFactory(Provider provider) {
        this.triggerManagerProvider = provider;
    }

    public static DesktopAIModule_ProvideUserContextServiceFactory create(Provider provider) {
        return new DesktopAIModule_ProvideUserContextServiceFactory(provider);
    }

    public static IUserContextService provideUserContextService(ITriggerManager iTriggerManager) {
        IUserContextService iUserContextServiceProvideUserContextService = DesktopAIModule.provideUserContextService(iTriggerManager);
        iUserContextServiceProvideUserContextService.getClass();
        return iUserContextServiceProvideUserContextService;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public IUserContextService get() {
        return provideUserContextService((ITriggerManager) this.triggerManagerProvider.get());
    }
}
