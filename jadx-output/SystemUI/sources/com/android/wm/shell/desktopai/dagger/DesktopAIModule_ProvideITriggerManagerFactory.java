package com.android.wm.shell.desktopai.dagger;

import com.android.wm.shell.desktopai.api.ITriggerManager;
import com.android.wm.shell.desktopai.core.OverviewTriggerSource;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DesktopAIModule_ProvideITriggerManagerFactory implements Factory {
    private final Provider overviewTriggerSourceProvider;
    private final Provider shellInitProvider;

    private DesktopAIModule_ProvideITriggerManagerFactory(Provider provider, Provider provider2) {
        this.shellInitProvider = provider;
        this.overviewTriggerSourceProvider = provider2;
    }

    public static DesktopAIModule_ProvideITriggerManagerFactory create(Provider provider, Provider provider2) {
        return new DesktopAIModule_ProvideITriggerManagerFactory(provider, provider2);
    }

    public static ITriggerManager provideITriggerManager(ShellInit shellInit, OverviewTriggerSource overviewTriggerSource) {
        ITriggerManager iTriggerManagerProvideITriggerManager = DesktopAIModule.provideITriggerManager(shellInit, overviewTriggerSource);
        iTriggerManagerProvideITriggerManager.getClass();
        return iTriggerManagerProvideITriggerManager;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public ITriggerManager get() {
        return provideITriggerManager((ShellInit) this.shellInitProvider.get(), (OverviewTriggerSource) this.overviewTriggerSourceProvider.get());
    }
}
