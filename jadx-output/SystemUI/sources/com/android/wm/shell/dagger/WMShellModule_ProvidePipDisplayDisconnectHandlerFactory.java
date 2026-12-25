package com.android.wm.shell.dagger;

import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.desktopmode.PipDisplayDisconnectHandler;
import com.android.wm.shell.desktopmode.PipDisplayReconnectHandler;
import com.android.wm.shell.desktopmode.ShellDesktopState;
import com.android.wm.shell.pip2.phone.PipDisplayTransferHandler;
import com.android.wm.shell.pip2.phone.PipScheduler;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvidePipDisplayDisconnectHandlerFactory implements Factory {
    private final Provider desktopStateProvider;
    private final Provider pipBoundsStateProvider;
    private final Provider pipDisplayLayoutStateProvider;
    private final Provider pipDisplayReconnectHandlerProvider;
    private final Provider pipDisplayTransferHandlerProvider;
    private final Provider pipSchedulerProvider;
    private final Provider pipTransitionStateProvider;
    private final Provider taskDisplayAreaOrganizerProvider;

    private WMShellModule_ProvidePipDisplayDisconnectHandlerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8) {
        this.pipSchedulerProvider = provider;
        this.pipTransitionStateProvider = provider2;
        this.pipBoundsStateProvider = provider3;
        this.pipDisplayLayoutStateProvider = provider4;
        this.desktopStateProvider = provider5;
        this.taskDisplayAreaOrganizerProvider = provider6;
        this.pipDisplayTransferHandlerProvider = provider7;
        this.pipDisplayReconnectHandlerProvider = provider8;
    }

    public static WMShellModule_ProvidePipDisplayDisconnectHandlerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8) {
        return new WMShellModule_ProvidePipDisplayDisconnectHandlerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
    }

    public static Optional<PipDisplayDisconnectHandler> providePipDisplayDisconnectHandler(PipScheduler pipScheduler, PipTransitionState pipTransitionState, PipBoundsState pipBoundsState, PipDisplayLayoutState pipDisplayLayoutState, ShellDesktopState shellDesktopState, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, PipDisplayTransferHandler pipDisplayTransferHandler, PipDisplayReconnectHandler pipDisplayReconnectHandler) {
        Optional<PipDisplayDisconnectHandler> optionalProvidePipDisplayDisconnectHandler = WMShellModule.providePipDisplayDisconnectHandler(pipScheduler, pipTransitionState, pipBoundsState, pipDisplayLayoutState, shellDesktopState, rootTaskDisplayAreaOrganizer, pipDisplayTransferHandler, pipDisplayReconnectHandler);
        optionalProvidePipDisplayDisconnectHandler.getClass();
        return optionalProvidePipDisplayDisconnectHandler;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<PipDisplayDisconnectHandler> get() {
        return providePipDisplayDisconnectHandler((PipScheduler) this.pipSchedulerProvider.get(), (PipTransitionState) this.pipTransitionStateProvider.get(), (PipBoundsState) this.pipBoundsStateProvider.get(), (PipDisplayLayoutState) this.pipDisplayLayoutStateProvider.get(), (ShellDesktopState) this.desktopStateProvider.get(), (RootTaskDisplayAreaOrganizer) this.taskDisplayAreaOrganizerProvider.get(), (PipDisplayTransferHandler) this.pipDisplayTransferHandlerProvider.get(), (PipDisplayReconnectHandler) this.pipDisplayReconnectHandlerProvider.get());
    }
}
