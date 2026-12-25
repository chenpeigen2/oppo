package com.android.wm.shell.desktopai.dagger;

import com.android.wm.shell.desktopai.api.ITriggerManager;
import com.android.wm.shell.desktopai.core.CujHandlerRegistry;
import com.android.wm.shell.desktopai.core.DesktopAiOrchestrator;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DesktopAIModule_ProvideDesktopAIOrchestratorFactory implements Factory {
    private final Provider cujHandlerRegistryProvider;
    private final Provider triggerManagerProvider;

    private DesktopAIModule_ProvideDesktopAIOrchestratorFactory(Provider provider, Provider provider2) {
        this.triggerManagerProvider = provider;
        this.cujHandlerRegistryProvider = provider2;
    }

    public static DesktopAIModule_ProvideDesktopAIOrchestratorFactory create(Provider provider, Provider provider2) {
        return new DesktopAIModule_ProvideDesktopAIOrchestratorFactory(provider, provider2);
    }

    public static DesktopAiOrchestrator provideDesktopAIOrchestrator(ITriggerManager iTriggerManager, CujHandlerRegistry cujHandlerRegistry) {
        DesktopAiOrchestrator desktopAiOrchestratorProvideDesktopAIOrchestrator = DesktopAIModule.provideDesktopAIOrchestrator(iTriggerManager, cujHandlerRegistry);
        desktopAiOrchestratorProvideDesktopAIOrchestrator.getClass();
        return desktopAiOrchestratorProvideDesktopAIOrchestrator;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public DesktopAiOrchestrator get() {
        return provideDesktopAIOrchestrator((ITriggerManager) this.triggerManagerProvider.get(), (CujHandlerRegistry) this.cujHandlerRegistryProvider.get());
    }
}
