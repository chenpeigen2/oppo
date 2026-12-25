package com.android.wm.shell.dagger;

import android.content.pm.PackageManager;
import com.android.internal.logging.UiEventLogger;
import com.android.wm.shell.desktopmode.DesktopModeUiEventLogger;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideDesktopUiEventLoggerFactory implements Factory {
    private final Provider packageManagerProvider;
    private final Provider uiEventLoggerProvider;

    private WMShellModule_ProvideDesktopUiEventLoggerFactory(Provider provider, Provider provider2) {
        this.uiEventLoggerProvider = provider;
        this.packageManagerProvider = provider2;
    }

    public static WMShellModule_ProvideDesktopUiEventLoggerFactory create(Provider provider, Provider provider2) {
        return new WMShellModule_ProvideDesktopUiEventLoggerFactory(provider, provider2);
    }

    public static DesktopModeUiEventLogger provideDesktopUiEventLogger(UiEventLogger uiEventLogger, PackageManager packageManager) {
        DesktopModeUiEventLogger desktopModeUiEventLoggerProvideDesktopUiEventLogger = WMShellModule.provideDesktopUiEventLogger(uiEventLogger, packageManager);
        desktopModeUiEventLoggerProvideDesktopUiEventLogger.getClass();
        return desktopModeUiEventLoggerProvideDesktopUiEventLogger;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public DesktopModeUiEventLogger get() {
        return provideDesktopUiEventLogger((UiEventLogger) this.uiEventLoggerProvider.get(), (PackageManager) this.packageManagerProvider.get());
    }
}
