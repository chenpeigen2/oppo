package com.android.wm.shell.dagger;

import com.android.wm.shell.desktopmode.DesktopModeEventLogger;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideDesktopModeEventLoggerFactory implements Factory {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class InstanceHolder {
        static final WMShellModule_ProvideDesktopModeEventLoggerFactory INSTANCE = new WMShellModule_ProvideDesktopModeEventLoggerFactory();

        private InstanceHolder() {
        }
    }

    public static WMShellModule_ProvideDesktopModeEventLoggerFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DesktopModeEventLogger provideDesktopModeEventLogger() {
        DesktopModeEventLogger desktopModeEventLoggerProvideDesktopModeEventLogger = WMShellModule.provideDesktopModeEventLogger();
        desktopModeEventLoggerProvideDesktopModeEventLogger.getClass();
        return desktopModeEventLoggerProvideDesktopModeEventLogger;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public DesktopModeEventLogger get() {
        return provideDesktopModeEventLogger();
    }
}
