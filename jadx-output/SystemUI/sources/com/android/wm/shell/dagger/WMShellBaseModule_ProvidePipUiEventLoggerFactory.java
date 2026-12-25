package com.android.wm.shell.dagger;

import android.content.pm.PackageManager;
import com.android.internal.logging.UiEventLogger;
import com.android.wm.shell.common.pip.PipUiEventLogger;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvidePipUiEventLoggerFactory implements Factory {
    private final Provider packageManagerProvider;
    private final Provider uiEventLoggerProvider;

    private WMShellBaseModule_ProvidePipUiEventLoggerFactory(Provider provider, Provider provider2) {
        this.uiEventLoggerProvider = provider;
        this.packageManagerProvider = provider2;
    }

    public static WMShellBaseModule_ProvidePipUiEventLoggerFactory create(Provider provider, Provider provider2) {
        return new WMShellBaseModule_ProvidePipUiEventLoggerFactory(provider, provider2);
    }

    public static PipUiEventLogger providePipUiEventLogger(UiEventLogger uiEventLogger, PackageManager packageManager) {
        PipUiEventLogger pipUiEventLoggerProvidePipUiEventLogger = WMShellBaseModule.providePipUiEventLogger(uiEventLogger, packageManager);
        pipUiEventLoggerProvidePipUiEventLogger.getClass();
        return pipUiEventLoggerProvidePipUiEventLogger;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public PipUiEventLogger get() {
        return providePipUiEventLogger((UiEventLogger) this.uiEventLoggerProvider.get(), (PackageManager) this.packageManagerProvider.get());
    }
}
