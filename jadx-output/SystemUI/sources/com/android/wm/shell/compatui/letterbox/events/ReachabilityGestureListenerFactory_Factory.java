package com.android.wm.shell.compatui.letterbox.events;

import com.android.wm.shell.common.suppliers.WindowContainerTransactionSupplier;
import com.android.wm.shell.compatui.letterbox.animations.LetterboxAnimationHandler;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ReachabilityGestureListenerFactory_Factory implements Factory {
    private final Provider animationHandlerProvider;
    private final Provider letterboxStateProvider;
    private final Provider transitionsProvider;
    private final Provider wctSupplierProvider;

    private ReachabilityGestureListenerFactory_Factory(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        this.transitionsProvider = provider;
        this.animationHandlerProvider = provider2;
        this.wctSupplierProvider = provider3;
        this.letterboxStateProvider = provider4;
    }

    public static ReachabilityGestureListenerFactory_Factory create(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        return new ReachabilityGestureListenerFactory_Factory(provider, provider2, provider3, provider4);
    }

    public static ReachabilityGestureListenerFactory newInstance(Transitions transitions, LetterboxAnimationHandler letterboxAnimationHandler, WindowContainerTransactionSupplier windowContainerTransactionSupplier, LetterboxState letterboxState) {
        return new ReachabilityGestureListenerFactory(transitions, letterboxAnimationHandler, windowContainerTransactionSupplier, letterboxState);
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public ReachabilityGestureListenerFactory get() {
        return newInstance((Transitions) this.transitionsProvider.get(), (LetterboxAnimationHandler) this.animationHandlerProvider.get(), (WindowContainerTransactionSupplier) this.wctSupplierProvider.get(), (LetterboxState) this.letterboxStateProvider.get());
    }
}
