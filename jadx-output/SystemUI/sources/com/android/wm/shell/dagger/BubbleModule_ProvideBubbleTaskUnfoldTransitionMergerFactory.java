package com.android.wm.shell.dagger;

import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.bubbles.BubbleTaskUnfoldTransitionMerger;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class BubbleModule_ProvideBubbleTaskUnfoldTransitionMergerFactory implements Factory {
    private final Provider bubbleControllerProvider;

    private BubbleModule_ProvideBubbleTaskUnfoldTransitionMergerFactory(Provider provider) {
        this.bubbleControllerProvider = provider;
    }

    public static BubbleModule_ProvideBubbleTaskUnfoldTransitionMergerFactory create(Provider provider) {
        return new BubbleModule_ProvideBubbleTaskUnfoldTransitionMergerFactory(provider);
    }

    public static Optional<BubbleTaskUnfoldTransitionMerger> provideBubbleTaskUnfoldTransitionMerger(Optional<BubbleController> optional) {
        Optional<BubbleTaskUnfoldTransitionMerger> optionalProvideBubbleTaskUnfoldTransitionMerger = BubbleModule.provideBubbleTaskUnfoldTransitionMerger(optional);
        optionalProvideBubbleTaskUnfoldTransitionMerger.getClass();
        return optionalProvideBubbleTaskUnfoldTransitionMerger;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<BubbleTaskUnfoldTransitionMerger> get() {
        return provideBubbleTaskUnfoldTransitionMerger((Optional) this.bubbleControllerProvider.get());
    }
}
