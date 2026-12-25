package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.shared.desktopmode.DesktopConfig;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideDesktopConfigFactory implements Factory {
    private final Provider contextProvider;
    private final Provider featuresProvider;

    private WMShellBaseModule_ProvideDesktopConfigFactory(Provider provider, Provider provider2) {
        this.contextProvider = provider;
        this.featuresProvider = provider2;
    }

    public static WMShellBaseModule_ProvideDesktopConfigFactory create(Provider provider, Provider provider2) {
        return new WMShellBaseModule_ProvideDesktopConfigFactory(provider, provider2);
    }

    public static DesktopConfig provideDesktopConfig(Context context, DesktopState desktopState) {
        DesktopConfig desktopConfigProvideDesktopConfig = WMShellBaseModule.provideDesktopConfig(context, desktopState);
        desktopConfigProvideDesktopConfig.getClass();
        return desktopConfigProvideDesktopConfig;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public DesktopConfig get() {
        return provideDesktopConfig((Context) this.contextProvider.get(), (DesktopState) this.featuresProvider.get());
    }
}
