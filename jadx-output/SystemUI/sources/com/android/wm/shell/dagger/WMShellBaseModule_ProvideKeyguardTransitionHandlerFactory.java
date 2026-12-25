package com.android.wm.shell.dagger;

import android.os.Handler;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.TaskStackListenerImpl;
import com.android.wm.shell.keyguard.KeyguardTransitionHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.FocusTransitionObserver;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideKeyguardTransitionHandlerFactory implements Factory {
    private final Provider displayControllerProvider;
    private final Provider focusTransitionObserverProvider;
    private final Provider mainExecutorProvider;
    private final Provider mainHandlerProvider;
    private final Provider shellControllerProvider;
    private final Provider shellInitProvider;
    private final Provider shellTaskOrganizerProvider;
    private final Provider taskStackListenerProvider;
    private final Provider transitionsProvider;

    private WMShellBaseModule_ProvideKeyguardTransitionHandlerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9) {
        this.shellInitProvider = provider;
        this.shellControllerProvider = provider2;
        this.shellTaskOrganizerProvider = provider3;
        this.displayControllerProvider = provider4;
        this.transitionsProvider = provider5;
        this.taskStackListenerProvider = provider6;
        this.mainHandlerProvider = provider7;
        this.mainExecutorProvider = provider8;
        this.focusTransitionObserverProvider = provider9;
    }

    public static WMShellBaseModule_ProvideKeyguardTransitionHandlerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9) {
        return new WMShellBaseModule_ProvideKeyguardTransitionHandlerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static KeyguardTransitionHandler provideKeyguardTransitionHandler(ShellInit shellInit, ShellController shellController, ShellTaskOrganizer shellTaskOrganizer, DisplayController displayController, Transitions transitions, TaskStackListenerImpl taskStackListenerImpl, Handler handler, ShellExecutor shellExecutor, FocusTransitionObserver focusTransitionObserver) {
        KeyguardTransitionHandler keyguardTransitionHandlerProvideKeyguardTransitionHandler = WMShellBaseModule.provideKeyguardTransitionHandler(shellInit, shellController, shellTaskOrganizer, displayController, transitions, taskStackListenerImpl, handler, shellExecutor, focusTransitionObserver);
        keyguardTransitionHandlerProvideKeyguardTransitionHandler.getClass();
        return keyguardTransitionHandlerProvideKeyguardTransitionHandler;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public KeyguardTransitionHandler get() {
        return provideKeyguardTransitionHandler((ShellInit) this.shellInitProvider.get(), (ShellController) this.shellControllerProvider.get(), (ShellTaskOrganizer) this.shellTaskOrganizerProvider.get(), (DisplayController) this.displayControllerProvider.get(), (Transitions) this.transitionsProvider.get(), (TaskStackListenerImpl) this.taskStackListenerProvider.get(), (Handler) this.mainHandlerProvider.get(), (ShellExecutor) this.mainExecutorProvider.get(), (FocusTransitionObserver) this.focusTransitionObserverProvider.get());
    }
}
