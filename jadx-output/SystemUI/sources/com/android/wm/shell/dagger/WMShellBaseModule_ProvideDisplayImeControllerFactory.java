package com.android.wm.shell.dagger;

import android.view.IWindowManager;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayImeController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideDisplayImeControllerFactory implements Factory {
    private final Provider displayControllerProvider;
    private final Provider displayInsetsControllerProvider;
    private final Provider mainExecutorProvider;
    private final Provider shellInitProvider;
    private final Provider transactionPoolProvider;
    private final Provider wmServiceProvider;

    private WMShellBaseModule_ProvideDisplayImeControllerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6) {
        this.wmServiceProvider = provider;
        this.shellInitProvider = provider2;
        this.displayControllerProvider = provider3;
        this.displayInsetsControllerProvider = provider4;
        this.transactionPoolProvider = provider5;
        this.mainExecutorProvider = provider6;
    }

    public static WMShellBaseModule_ProvideDisplayImeControllerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6) {
        return new WMShellBaseModule_ProvideDisplayImeControllerFactory(provider, provider2, provider3, provider4, provider5, provider6);
    }

    public static DisplayImeController provideDisplayImeController(IWindowManager iWindowManager, ShellInit shellInit, DisplayController displayController, DisplayInsetsController displayInsetsController, TransactionPool transactionPool, ShellExecutor shellExecutor) {
        DisplayImeController displayImeControllerProvideDisplayImeController = WMShellBaseModule.provideDisplayImeController(iWindowManager, shellInit, displayController, displayInsetsController, transactionPool, shellExecutor);
        displayImeControllerProvideDisplayImeController.getClass();
        return displayImeControllerProvideDisplayImeController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public DisplayImeController get() {
        return provideDisplayImeController((IWindowManager) this.wmServiceProvider.get(), (ShellInit) this.shellInitProvider.get(), (DisplayController) this.displayControllerProvider.get(), (DisplayInsetsController) this.displayInsetsControllerProvider.get(), (TransactionPool) this.transactionPoolProvider.get(), (ShellExecutor) this.mainExecutorProvider.get());
    }
}
