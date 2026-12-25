package com.android.wm.shell.dagger.pinnedlayer;

import com.android.wm.shell.pinnedlayer.phone.PinnedWindowRepositionAnimationHandler;
import com.android.wm.shell.pinnedlayer.phone.PinnedWindowRepositionAnimator;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PinnedLayerModule_ProvidePinnedWindowRepositionAnimationHandlerFactory implements Factory {
    private final Provider transitionsProvider;
    private final Provider windowRepositionAnimatorProvider;

    private PinnedLayerModule_ProvidePinnedWindowRepositionAnimationHandlerFactory(Provider provider, Provider provider2) {
        this.transitionsProvider = provider;
        this.windowRepositionAnimatorProvider = provider2;
    }

    public static PinnedLayerModule_ProvidePinnedWindowRepositionAnimationHandlerFactory create(Provider provider, Provider provider2) {
        return new PinnedLayerModule_ProvidePinnedWindowRepositionAnimationHandlerFactory(provider, provider2);
    }

    public static PinnedWindowRepositionAnimationHandler providePinnedWindowRepositionAnimationHandler(Transitions transitions, PinnedWindowRepositionAnimator pinnedWindowRepositionAnimator) {
        PinnedWindowRepositionAnimationHandler pinnedWindowRepositionAnimationHandlerProvidePinnedWindowRepositionAnimationHandler = PinnedLayerModule.INSTANCE.providePinnedWindowRepositionAnimationHandler(transitions, pinnedWindowRepositionAnimator);
        pinnedWindowRepositionAnimationHandlerProvidePinnedWindowRepositionAnimationHandler.getClass();
        return pinnedWindowRepositionAnimationHandlerProvidePinnedWindowRepositionAnimationHandler;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public PinnedWindowRepositionAnimationHandler get() {
        return providePinnedWindowRepositionAnimationHandler((Transitions) this.transitionsProvider.get(), (PinnedWindowRepositionAnimator) this.windowRepositionAnimatorProvider.get());
    }
}
