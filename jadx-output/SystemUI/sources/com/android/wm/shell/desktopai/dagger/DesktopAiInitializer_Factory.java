package com.android.wm.shell.desktopai.dagger;

import com.android.wm.shell.desktopai.api.ITriggerManager;
import com.android.wm.shell.desktopai.core.CujHandlerRegistry;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DesktopAiInitializer_Factory implements Factory {
    private final Provider cujHandlerRegistryProvider;
    private final Provider triggerManagerProvider;

    private DesktopAiInitializer_Factory(Provider provider, Provider provider2) {
        this.triggerManagerProvider = provider;
        this.cujHandlerRegistryProvider = provider2;
    }

    public static DesktopAiInitializer_Factory create(Provider provider, Provider provider2) {
        return new DesktopAiInitializer_Factory(provider, provider2);
    }

    public static DesktopAiInitializer newInstance(ITriggerManager iTriggerManager, CujHandlerRegistry cujHandlerRegistry) {
        return new DesktopAiInitializer(iTriggerManager, cujHandlerRegistry);
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public DesktopAiInitializer get() {
        return newInstance((ITriggerManager) this.triggerManagerProvider.get(), (CujHandlerRegistry) this.cujHandlerRegistryProvider.get());
    }
}
