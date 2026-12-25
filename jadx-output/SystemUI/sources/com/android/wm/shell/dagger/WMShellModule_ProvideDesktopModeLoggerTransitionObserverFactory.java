package com.android.wm.shell.dagger;

import com.android.wm.shell.desktopmode.DesktopModeEventLogger;
import com.android.wm.shell.desktopmode.DesktopModeLoggerTransitionObserver;
import com.android.wm.shell.desktopmode.DesktopTasksLimiter;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideDesktopModeLoggerTransitionObserverFactory implements Factory {
    private final Provider desksOrganizerProvider;
    private final Provider desktopModeEventLoggerProvider;
    private final Provider desktopStateProvider;
    private final Provider desktopTasksLimiterProvider;
    private final Provider shellInitProvider;

    private WMShellModule_ProvideDesktopModeLoggerTransitionObserverFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        this.shellInitProvider = provider;
        this.desktopModeEventLoggerProvider = provider2;
        this.desktopTasksLimiterProvider = provider3;
        this.desktopStateProvider = provider4;
        this.desksOrganizerProvider = provider5;
    }

    public static WMShellModule_ProvideDesktopModeLoggerTransitionObserverFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        return new WMShellModule_ProvideDesktopModeLoggerTransitionObserverFactory(provider, provider2, provider3, provider4, provider5);
    }

    public static DesktopModeLoggerTransitionObserver provideDesktopModeLoggerTransitionObserver(ShellInit shellInit, DesktopModeEventLogger desktopModeEventLogger, Optional<DesktopTasksLimiter> optional, DesktopState desktopState, DesksOrganizer desksOrganizer) {
        DesktopModeLoggerTransitionObserver desktopModeLoggerTransitionObserverProvideDesktopModeLoggerTransitionObserver = WMShellModule.provideDesktopModeLoggerTransitionObserver(shellInit, desktopModeEventLogger, optional, desktopState, desksOrganizer);
        desktopModeLoggerTransitionObserverProvideDesktopModeLoggerTransitionObserver.getClass();
        return desktopModeLoggerTransitionObserverProvideDesktopModeLoggerTransitionObserver;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public DesktopModeLoggerTransitionObserver get() {
        return provideDesktopModeLoggerTransitionObserver((ShellInit) this.shellInitProvider.get(), (DesktopModeEventLogger) this.desktopModeEventLoggerProvider.get(), (Optional) this.desktopTasksLimiterProvider.get(), (DesktopState) this.desktopStateProvider.get(), (DesksOrganizer) this.desksOrganizerProvider.get());
    }
}
