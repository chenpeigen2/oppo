package com.android.wm.shell.dagger;

import android.content.Context;
import android.os.Handler;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.FocusTransitionObserver;
import com.android.wm.shell.transition.HomeTransitionObserver;
import com.android.wm.shell.transition.TransitionLeashManager;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideTransitionsFactory implements Factory {
    private final Provider animExecutorProvider;
    private final Provider contextProvider;
    private final Provider displayControllerProvider;
    private final Provider displayInsetsControllerProvider;
    private final Provider focusTransitionObserverProvider;
    private final Provider homeTransitionObserverProvider;
    private final Provider mainExecutorProvider;
    private final Provider mainHandlerProvider;
    private final Provider organizerProvider;
    private final Provider poolProvider;
    private final Provider rootTaskDisplayAreaOrganizerProvider;
    private final Provider shellCommandHandlerProvider;
    private final Provider shellControllerProvider;
    private final Provider shellInitProvider;
    private final Provider transitionLeashManagerProvider;

    private WMShellBaseModule_ProvideTransitionsFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14, Provider provider15) {
        this.contextProvider = provider;
        this.shellInitProvider = provider2;
        this.shellCommandHandlerProvider = provider3;
        this.shellControllerProvider = provider4;
        this.organizerProvider = provider5;
        this.poolProvider = provider6;
        this.displayControllerProvider = provider7;
        this.displayInsetsControllerProvider = provider8;
        this.mainExecutorProvider = provider9;
        this.mainHandlerProvider = provider10;
        this.animExecutorProvider = provider11;
        this.transitionLeashManagerProvider = provider12;
        this.rootTaskDisplayAreaOrganizerProvider = provider13;
        this.homeTransitionObserverProvider = provider14;
        this.focusTransitionObserverProvider = provider15;
    }

    public static WMShellBaseModule_ProvideTransitionsFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14, Provider provider15) {
        return new WMShellBaseModule_ProvideTransitionsFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15);
    }

    public static Transitions provideTransitions(Context context, ShellInit shellInit, ShellCommandHandler shellCommandHandler, ShellController shellController, ShellTaskOrganizer shellTaskOrganizer, TransactionPool transactionPool, DisplayController displayController, DisplayInsetsController displayInsetsController, ShellExecutor shellExecutor, Handler handler, ShellExecutor shellExecutor2, TransitionLeashManager transitionLeashManager, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, HomeTransitionObserver homeTransitionObserver, FocusTransitionObserver focusTransitionObserver) {
        Transitions transitionsProvideTransitions = WMShellBaseModule.provideTransitions(context, shellInit, shellCommandHandler, shellController, shellTaskOrganizer, transactionPool, displayController, displayInsetsController, shellExecutor, handler, shellExecutor2, transitionLeashManager, rootTaskDisplayAreaOrganizer, homeTransitionObserver, focusTransitionObserver);
        transitionsProvideTransitions.getClass();
        return transitionsProvideTransitions;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Transitions get() {
        return provideTransitions((Context) this.contextProvider.get(), (ShellInit) this.shellInitProvider.get(), (ShellCommandHandler) this.shellCommandHandlerProvider.get(), (ShellController) this.shellControllerProvider.get(), (ShellTaskOrganizer) this.organizerProvider.get(), (TransactionPool) this.poolProvider.get(), (DisplayController) this.displayControllerProvider.get(), (DisplayInsetsController) this.displayInsetsControllerProvider.get(), (ShellExecutor) this.mainExecutorProvider.get(), (Handler) this.mainHandlerProvider.get(), (ShellExecutor) this.animExecutorProvider.get(), (TransitionLeashManager) this.transitionLeashManagerProvider.get(), (RootTaskDisplayAreaOrganizer) this.rootTaskDisplayAreaOrganizerProvider.get(), (HomeTransitionObserver) this.homeTransitionObserverProvider.get(), (FocusTransitionObserver) this.focusTransitionObserverProvider.get());
    }
}
