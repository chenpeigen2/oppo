package com.android.wm.shell.dagger;

import android.view.IWindowManager;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideDisplayInsetsControllerFactory implements Factory {
    private final Provider displayControllerProvider;
    private final Provider mainExecutorProvider;
    private final Provider shellInitProvider;
    private final Provider wmServiceProvider;

    private WMShellBaseModule_ProvideDisplayInsetsControllerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        this.wmServiceProvider = provider;
        this.shellInitProvider = provider2;
        this.displayControllerProvider = provider3;
        this.mainExecutorProvider = provider4;
    }

    public static WMShellBaseModule_ProvideDisplayInsetsControllerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        return new WMShellBaseModule_ProvideDisplayInsetsControllerFactory(provider, provider2, provider3, provider4);
    }

    public static DisplayInsetsController provideDisplayInsetsController(IWindowManager iWindowManager, ShellInit shellInit, DisplayController displayController, ShellExecutor shellExecutor) {
        DisplayInsetsController displayInsetsControllerProvideDisplayInsetsController = WMShellBaseModule.provideDisplayInsetsController(iWindowManager, shellInit, displayController, shellExecutor);
        displayInsetsControllerProvideDisplayInsetsController.getClass();
        return displayInsetsControllerProvideDisplayInsetsController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public DisplayInsetsController get() {
        return provideDisplayInsetsController((IWindowManager) this.wmServiceProvider.get(), (ShellInit) this.shellInitProvider.get(), (DisplayController) this.displayControllerProvider.get(), (ShellExecutor) this.mainExecutorProvider.get());
    }
}
