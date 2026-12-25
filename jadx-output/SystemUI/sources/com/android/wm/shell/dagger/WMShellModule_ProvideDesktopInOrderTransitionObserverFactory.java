package com.android.wm.shell.dagger;

import com.android.wm.shell.desktopmode.DesktopBackNavTransitionObserver;
import com.android.wm.shell.desktopmode.DesktopImeHandler;
import com.android.wm.shell.desktopmode.DesktopImmersiveController;
import com.android.wm.shell.desktopmode.DesktopInOrderTransitionObserver;
import com.android.wm.shell.desktopmode.DesktopModeLoggerTransitionObserver;
import com.android.wm.shell.desktopmode.multidesks.DesksTransitionObserver;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.FocusTransitionObserver;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideDesktopInOrderTransitionObserverFactory implements Factory {
    private final Provider desksTransitionObserverProvider;
    private final Provider desktopBackNavTransitionObserverProvider;
    private final Provider desktopImeHandlerProvider;
    private final Provider desktopImmersiveControllerProvider;
    private final Provider desktopModeLoggerTransitionObserverProvider;
    private final Provider desktopStateProvider;
    private final Provider focusTransitionObserverProvider;
    private final Provider shellInitProvider;

    private WMShellModule_ProvideDesktopInOrderTransitionObserverFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8) {
        this.shellInitProvider = provider;
        this.desktopImmersiveControllerProvider = provider2;
        this.focusTransitionObserverProvider = provider3;
        this.desksTransitionObserverProvider = provider4;
        this.desktopStateProvider = provider5;
        this.desktopImeHandlerProvider = provider6;
        this.desktopBackNavTransitionObserverProvider = provider7;
        this.desktopModeLoggerTransitionObserverProvider = provider8;
    }

    public static WMShellModule_ProvideDesktopInOrderTransitionObserverFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8) {
        return new WMShellModule_ProvideDesktopInOrderTransitionObserverFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
    }

    public static Optional<DesktopInOrderTransitionObserver> provideDesktopInOrderTransitionObserver(ShellInit shellInit, Optional<DesktopImmersiveController> optional, FocusTransitionObserver focusTransitionObserver, Optional<DesksTransitionObserver> optional2, DesktopState desktopState, Optional<DesktopImeHandler> optional3, Optional<DesktopBackNavTransitionObserver> optional4, DesktopModeLoggerTransitionObserver desktopModeLoggerTransitionObserver) {
        Optional<DesktopInOrderTransitionObserver> optionalProvideDesktopInOrderTransitionObserver = WMShellModule.provideDesktopInOrderTransitionObserver(shellInit, optional, focusTransitionObserver, optional2, desktopState, optional3, optional4, desktopModeLoggerTransitionObserver);
        optionalProvideDesktopInOrderTransitionObserver.getClass();
        return optionalProvideDesktopInOrderTransitionObserver;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<DesktopInOrderTransitionObserver> get() {
        return provideDesktopInOrderTransitionObserver((ShellInit) this.shellInitProvider.get(), (Optional) this.desktopImmersiveControllerProvider.get(), (FocusTransitionObserver) this.focusTransitionObserverProvider.get(), (Optional) this.desksTransitionObserverProvider.get(), (DesktopState) this.desktopStateProvider.get(), (Optional) this.desktopImeHandlerProvider.get(), (Optional) this.desktopBackNavTransitionObserverProvider.get(), (DesktopModeLoggerTransitionObserver) this.desktopModeLoggerTransitionObserverProvider.get());
    }
}
