package com.android.wm.shell.dagger;

import android.app.KeyguardManager;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.desktopmode.PipDisplayReconnectHandler;
import com.android.wm.shell.pip2.phone.PipDisplayTransferHandler;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvidePipDisplayReconnectHandlerFactory implements Factory {
    private final Provider displayControllerProvider;
    private final Provider keyguardManagerProvider;
    private final Provider pipDisplayTransferHandlerProvider;
    private final Provider pipStateProvider;
    private final Provider rootTaskDisplayAreaOrganizerProvider;
    private final Provider shellControllerProvider;
    private final Provider shellInitProvider;

    private WMShellModule_ProvidePipDisplayReconnectHandlerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7) {
        this.keyguardManagerProvider = provider;
        this.displayControllerProvider = provider2;
        this.rootTaskDisplayAreaOrganizerProvider = provider3;
        this.shellControllerProvider = provider4;
        this.pipStateProvider = provider5;
        this.pipDisplayTransferHandlerProvider = provider6;
        this.shellInitProvider = provider7;
    }

    public static WMShellModule_ProvidePipDisplayReconnectHandlerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7) {
        return new WMShellModule_ProvidePipDisplayReconnectHandlerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static PipDisplayReconnectHandler providePipDisplayReconnectHandler(KeyguardManager keyguardManager, DisplayController displayController, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, ShellController shellController, PipTransitionState pipTransitionState, PipDisplayTransferHandler pipDisplayTransferHandler, ShellInit shellInit) {
        PipDisplayReconnectHandler pipDisplayReconnectHandlerProvidePipDisplayReconnectHandler = WMShellModule.providePipDisplayReconnectHandler(keyguardManager, displayController, rootTaskDisplayAreaOrganizer, shellController, pipTransitionState, pipDisplayTransferHandler, shellInit);
        pipDisplayReconnectHandlerProvidePipDisplayReconnectHandler.getClass();
        return pipDisplayReconnectHandlerProvidePipDisplayReconnectHandler;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public PipDisplayReconnectHandler get() {
        return providePipDisplayReconnectHandler((KeyguardManager) this.keyguardManagerProvider.get(), (DisplayController) this.displayControllerProvider.get(), (RootTaskDisplayAreaOrganizer) this.rootTaskDisplayAreaOrganizerProvider.get(), (ShellController) this.shellControllerProvider.get(), (PipTransitionState) this.pipStateProvider.get(), (PipDisplayTransferHandler) this.pipDisplayTransferHandlerProvider.get(), (ShellInit) this.shellInitProvider.get());
    }
}
