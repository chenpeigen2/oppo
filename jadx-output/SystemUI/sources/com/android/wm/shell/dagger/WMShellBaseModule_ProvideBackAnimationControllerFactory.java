package com.android.wm.shell.dagger;

import android.content.Context;
import android.os.Handler;
import com.android.wm.shell.back.BackAnimationBackground;
import com.android.wm.shell.back.BackAnimationController;
import com.android.wm.shell.back.ShellBackAnimationRegistry;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideBackAnimationControllerFactory implements Factory {
    private final Provider backAnimationBackgroundProvider;
    private final Provider contextProvider;
    private final Provider handlerProvider;
    private final Provider shellBackAnimationRegistryProvider;
    private final Provider shellCommandHandlerProvider;
    private final Provider shellControllerProvider;
    private final Provider shellExecutorProvider;
    private final Provider shellInitProvider;
    private final Provider transitionsProvider;

    private WMShellBaseModule_ProvideBackAnimationControllerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9) {
        this.contextProvider = provider;
        this.shellInitProvider = provider2;
        this.shellControllerProvider = provider3;
        this.shellExecutorProvider = provider4;
        this.backAnimationBackgroundProvider = provider5;
        this.shellBackAnimationRegistryProvider = provider6;
        this.shellCommandHandlerProvider = provider7;
        this.transitionsProvider = provider8;
        this.handlerProvider = provider9;
    }

    public static WMShellBaseModule_ProvideBackAnimationControllerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9) {
        return new WMShellBaseModule_ProvideBackAnimationControllerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static Optional<BackAnimationController> provideBackAnimationController(Context context, ShellInit shellInit, ShellController shellController, ShellExecutor shellExecutor, BackAnimationBackground backAnimationBackground, Optional<ShellBackAnimationRegistry> optional, ShellCommandHandler shellCommandHandler, Transitions transitions, Handler handler) {
        Optional<BackAnimationController> optionalProvideBackAnimationController = WMShellBaseModule.provideBackAnimationController(context, shellInit, shellController, shellExecutor, backAnimationBackground, optional, shellCommandHandler, transitions, handler);
        optionalProvideBackAnimationController.getClass();
        return optionalProvideBackAnimationController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<BackAnimationController> get() {
        return provideBackAnimationController((Context) this.contextProvider.get(), (ShellInit) this.shellInitProvider.get(), (ShellController) this.shellControllerProvider.get(), (ShellExecutor) this.shellExecutorProvider.get(), (BackAnimationBackground) this.backAnimationBackgroundProvider.get(), (Optional) this.shellBackAnimationRegistryProvider.get(), (ShellCommandHandler) this.shellCommandHandlerProvider.get(), (Transitions) this.transitionsProvider.get(), (Handler) this.handlerProvider.get());
    }
}
