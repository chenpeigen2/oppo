package com.android.wm.shell.dagger;

import android.os.Handler;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.desktopmode.DesktopMinimizationTransitionHandler;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideDesktopMinimizationTransitionHandlerFactory implements Factory {
    private final Provider animExecutorProvider;
    private final Provider displayControllerProvider;
    private final Provider mainExecutorProvider;
    private final Provider mainHandlerProvider;

    private WMShellModule_ProvideDesktopMinimizationTransitionHandlerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        this.mainExecutorProvider = provider;
        this.animExecutorProvider = provider2;
        this.displayControllerProvider = provider3;
        this.mainHandlerProvider = provider4;
    }

    public static WMShellModule_ProvideDesktopMinimizationTransitionHandlerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        return new WMShellModule_ProvideDesktopMinimizationTransitionHandlerFactory(provider, provider2, provider3, provider4);
    }

    public static DesktopMinimizationTransitionHandler provideDesktopMinimizationTransitionHandler(ShellExecutor shellExecutor, ShellExecutor shellExecutor2, DisplayController displayController, Handler handler) {
        DesktopMinimizationTransitionHandler desktopMinimizationTransitionHandlerProvideDesktopMinimizationTransitionHandler = WMShellModule.provideDesktopMinimizationTransitionHandler(shellExecutor, shellExecutor2, displayController, handler);
        desktopMinimizationTransitionHandlerProvideDesktopMinimizationTransitionHandler.getClass();
        return desktopMinimizationTransitionHandlerProvideDesktopMinimizationTransitionHandler;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public DesktopMinimizationTransitionHandler get() {
        return provideDesktopMinimizationTransitionHandler((ShellExecutor) this.mainExecutorProvider.get(), (ShellExecutor) this.animExecutorProvider.get(), (DisplayController) this.displayControllerProvider.get(), (Handler) this.mainHandlerProvider.get());
    }
}
