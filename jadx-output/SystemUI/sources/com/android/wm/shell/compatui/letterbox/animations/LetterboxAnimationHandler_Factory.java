package com.android.wm.shell.compatui.letterbox.animations;

import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.suppliers.TransactionSupplier;
import com.android.wm.shell.compatui.letterbox.events.LetterboxState;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import dagger.Lazy;
import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class LetterboxAnimationHandler_Factory implements Factory {
    private final Provider animExecutorProvider;
    private final Provider letterboxStateProvider;
    private final Provider mixedLetterboxControllerProvider;
    private final Provider shellInitProvider;
    private final Provider transactionSupplierProvider;
    private final Provider transitionsProvider;

    private LetterboxAnimationHandler_Factory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6) {
        this.shellInitProvider = provider;
        this.transitionsProvider = provider2;
        this.animExecutorProvider = provider3;
        this.transactionSupplierProvider = provider4;
        this.mixedLetterboxControllerProvider = provider5;
        this.letterboxStateProvider = provider6;
    }

    public static LetterboxAnimationHandler_Factory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6) {
        return new LetterboxAnimationHandler_Factory(provider, provider2, provider3, provider4, provider5, provider6);
    }

    public static LetterboxAnimationHandler newInstance(ShellInit shellInit, Transitions transitions, ShellExecutor shellExecutor, TransactionSupplier transactionSupplier, Lazy lazy, LetterboxState letterboxState) {
        return new LetterboxAnimationHandler(shellInit, transitions, shellExecutor, transactionSupplier, lazy, letterboxState);
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public LetterboxAnimationHandler get() {
        return newInstance((ShellInit) this.shellInitProvider.get(), (Transitions) this.transitionsProvider.get(), (ShellExecutor) this.animExecutorProvider.get(), (TransactionSupplier) this.transactionSupplierProvider.get(), DoubleCheck.lazy(this.mixedLetterboxControllerProvider), (LetterboxState) this.letterboxStateProvider.get());
    }
}
