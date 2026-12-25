package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.launcher3.icons.IconProvider;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.startingsurface.StartingWindowController;
import com.android.wm.shell.startingsurface.StartingWindowTypeAlgorithm;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideStartingWindowControllerFactory implements Factory {
    private final Provider bgExecutorProvider;
    private final Provider contextProvider;
    private final Provider iconProvider;
    private final Provider mainExecutorProvider;
    private final Provider poolProvider;
    private final Provider shellControllerProvider;
    private final Provider shellInitProvider;
    private final Provider shellTaskOrganizerProvider;
    private final Provider splashScreenExecutorProvider;
    private final Provider startingWindowTypeAlgorithmProvider;
    private final Provider transitionsProvider;

    private WMShellBaseModule_ProvideStartingWindowControllerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11) {
        this.contextProvider = provider;
        this.shellInitProvider = provider2;
        this.shellControllerProvider = provider3;
        this.shellTaskOrganizerProvider = provider4;
        this.splashScreenExecutorProvider = provider5;
        this.startingWindowTypeAlgorithmProvider = provider6;
        this.iconProvider = provider7;
        this.poolProvider = provider8;
        this.mainExecutorProvider = provider9;
        this.transitionsProvider = provider10;
        this.bgExecutorProvider = provider11;
    }

    public static WMShellBaseModule_ProvideStartingWindowControllerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11) {
        return new WMShellBaseModule_ProvideStartingWindowControllerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11);
    }

    public static StartingWindowController provideStartingWindowController(Context context, ShellInit shellInit, ShellController shellController, ShellTaskOrganizer shellTaskOrganizer, ShellExecutor shellExecutor, StartingWindowTypeAlgorithm startingWindowTypeAlgorithm, IconProvider iconProvider, TransactionPool transactionPool, ShellExecutor shellExecutor2, Transitions transitions, ShellExecutor shellExecutor3) {
        StartingWindowController startingWindowControllerProvideStartingWindowController = WMShellBaseModule.provideStartingWindowController(context, shellInit, shellController, shellTaskOrganizer, shellExecutor, startingWindowTypeAlgorithm, iconProvider, transactionPool, shellExecutor2, transitions, shellExecutor3);
        startingWindowControllerProvideStartingWindowController.getClass();
        return startingWindowControllerProvideStartingWindowController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public StartingWindowController get() {
        return provideStartingWindowController((Context) this.contextProvider.get(), (ShellInit) this.shellInitProvider.get(), (ShellController) this.shellControllerProvider.get(), (ShellTaskOrganizer) this.shellTaskOrganizerProvider.get(), (ShellExecutor) this.splashScreenExecutorProvider.get(), (StartingWindowTypeAlgorithm) this.startingWindowTypeAlgorithmProvider.get(), (IconProvider) this.iconProvider.get(), (TransactionPool) this.poolProvider.get(), (ShellExecutor) this.mainExecutorProvider.get(), (Transitions) this.transitionsProvider.get(), (ShellExecutor) this.bgExecutorProvider.get());
    }
}
