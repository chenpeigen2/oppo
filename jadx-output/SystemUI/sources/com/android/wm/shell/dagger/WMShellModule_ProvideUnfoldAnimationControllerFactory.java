package com.android.wm.shell.dagger;

import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.unfold.ShellUnfoldProgressProvider;
import com.android.wm.shell.unfold.UnfoldAnimationController;
import com.android.wm.shell.unfold.animation.FullscreenUnfoldTaskAnimator;
import com.android.wm.shell.unfold.animation.SplitTaskUnfoldAnimator;
import dagger.Lazy;
import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class WMShellModule_ProvideUnfoldAnimationControllerFactory implements Factory {
    private final Provider fullscreenAnimatorProvider;
    private final Provider mainExecutorProvider;
    private final Provider progressProvider;
    private final Provider shellInitProvider;
    private final Provider splitAnimatorProvider;
    private final Provider transactionPoolProvider;
    private final Provider unfoldTransitionHandlerProvider;

    private WMShellModule_ProvideUnfoldAnimationControllerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7) {
        this.progressProvider = provider;
        this.transactionPoolProvider = provider2;
        this.splitAnimatorProvider = provider3;
        this.fullscreenAnimatorProvider = provider4;
        this.unfoldTransitionHandlerProvider = provider5;
        this.shellInitProvider = provider6;
        this.mainExecutorProvider = provider7;
    }

    public static WMShellModule_ProvideUnfoldAnimationControllerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7) {
        return new WMShellModule_ProvideUnfoldAnimationControllerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static UnfoldAnimationController provideUnfoldAnimationController(Optional<ShellUnfoldProgressProvider> optional, TransactionPool transactionPool, Optional<SplitTaskUnfoldAnimator> optional2, FullscreenUnfoldTaskAnimator fullscreenUnfoldTaskAnimator, Lazy lazy, ShellInit shellInit, ShellExecutor shellExecutor) {
        UnfoldAnimationController unfoldAnimationControllerProvideUnfoldAnimationController = WMShellModule.provideUnfoldAnimationController(optional, transactionPool, optional2, fullscreenUnfoldTaskAnimator, lazy, shellInit, shellExecutor);
        unfoldAnimationControllerProvideUnfoldAnimationController.getClass();
        return unfoldAnimationControllerProvideUnfoldAnimationController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public UnfoldAnimationController get() {
        return provideUnfoldAnimationController((Optional) this.progressProvider.get(), (TransactionPool) this.transactionPoolProvider.get(), (Optional) this.splitAnimatorProvider.get(), (FullscreenUnfoldTaskAnimator) this.fullscreenAnimatorProvider.get(), DoubleCheck.lazy(this.unfoldTransitionHandlerProvider), (ShellInit) this.shellInitProvider.get(), (ShellExecutor) this.mainExecutorProvider.get());
    }
}
