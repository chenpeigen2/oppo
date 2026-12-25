package com.android.wm.shell.dagger;

import android.os.Handler;
import com.android.wm.shell.bubbles.BubbleTaskUnfoldTransitionMerger;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.unfold.ShellUnfoldProgressProvider;
import com.android.wm.shell.unfold.UnfoldTransitionHandler;
import com.android.wm.shell.unfold.animation.FullscreenUnfoldTaskAnimator;
import com.android.wm.shell.unfold.animation.SplitTaskUnfoldAnimator;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class WMShellModule_ProvideUnfoldTransitionHandlerFactory implements Factory {
    private final Provider animatorProvider;
    private final Provider bubbleTaskUnfoldTransitionMergerProvider;
    private final Provider executorProvider;
    private final Provider handlerProvider;
    private final Provider progressProvider;
    private final Provider shellInitProvider;
    private final Provider transactionPoolProvider;
    private final Provider transitionsProvider;
    private final Provider unfoldAnimatorOptionalProvider;

    private WMShellModule_ProvideUnfoldTransitionHandlerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9) {
        this.progressProvider = provider;
        this.animatorProvider = provider2;
        this.unfoldAnimatorOptionalProvider = provider3;
        this.transactionPoolProvider = provider4;
        this.transitionsProvider = provider5;
        this.executorProvider = provider6;
        this.handlerProvider = provider7;
        this.shellInitProvider = provider8;
        this.bubbleTaskUnfoldTransitionMergerProvider = provider9;
    }

    public static WMShellModule_ProvideUnfoldTransitionHandlerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9) {
        return new WMShellModule_ProvideUnfoldTransitionHandlerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static UnfoldTransitionHandler provideUnfoldTransitionHandler(Optional<ShellUnfoldProgressProvider> optional, FullscreenUnfoldTaskAnimator fullscreenUnfoldTaskAnimator, Optional<SplitTaskUnfoldAnimator> optional2, TransactionPool transactionPool, Transitions transitions, ShellExecutor shellExecutor, Handler handler, ShellInit shellInit, Optional<BubbleTaskUnfoldTransitionMerger> optional3) {
        UnfoldTransitionHandler unfoldTransitionHandlerProvideUnfoldTransitionHandler = WMShellModule.provideUnfoldTransitionHandler(optional, fullscreenUnfoldTaskAnimator, optional2, transactionPool, transitions, shellExecutor, handler, shellInit, optional3);
        unfoldTransitionHandlerProvideUnfoldTransitionHandler.getClass();
        return unfoldTransitionHandlerProvideUnfoldTransitionHandler;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public UnfoldTransitionHandler get() {
        return provideUnfoldTransitionHandler((Optional) this.progressProvider.get(), (FullscreenUnfoldTaskAnimator) this.animatorProvider.get(), (Optional) this.unfoldAnimatorOptionalProvider.get(), (TransactionPool) this.transactionPoolProvider.get(), (Transitions) this.transitionsProvider.get(), (ShellExecutor) this.executorProvider.get(), (Handler) this.handlerProvider.get(), (ShellInit) this.shellInitProvider.get(), (Optional) this.bubbleTaskUnfoldTransitionMergerProvider.get());
    }
}
