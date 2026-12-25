package com.android.wm.shell.desktopai.dagger;

import com.android.wm.shell.desktopai.core.OverviewTriggerSource;
import com.android.wm.shell.sysui.ShellController;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DesktopAIModule_ProvideOverviewTriggerSourceFactory implements Factory {
    private final Provider shellControllerProvider;

    private DesktopAIModule_ProvideOverviewTriggerSourceFactory(Provider provider) {
        this.shellControllerProvider = provider;
    }

    public static DesktopAIModule_ProvideOverviewTriggerSourceFactory create(Provider provider) {
        return new DesktopAIModule_ProvideOverviewTriggerSourceFactory(provider);
    }

    public static OverviewTriggerSource provideOverviewTriggerSource(ShellController shellController) {
        OverviewTriggerSource overviewTriggerSourceProvideOverviewTriggerSource = DesktopAIModule.provideOverviewTriggerSource(shellController);
        overviewTriggerSourceProvideOverviewTriggerSource.getClass();
        return overviewTriggerSourceProvideOverviewTriggerSource;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public OverviewTriggerSource get() {
        return provideOverviewTriggerSource((ShellController) this.shellControllerProvider.get());
    }
}
