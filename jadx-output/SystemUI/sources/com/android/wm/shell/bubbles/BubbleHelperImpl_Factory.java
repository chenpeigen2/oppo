package com.android.wm.shell.bubbles;

import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class BubbleHelperImpl_Factory implements Factory {
    private final Provider bubbleDataProvider;
    private final Provider bubbleRootTaskProvider;

    private BubbleHelperImpl_Factory(Provider provider, Provider provider2) {
        this.bubbleRootTaskProvider = provider;
        this.bubbleDataProvider = provider2;
    }

    public static BubbleHelperImpl_Factory create(Provider provider, Provider provider2) {
        return new BubbleHelperImpl_Factory(provider, provider2);
    }

    public static BubbleHelperImpl newInstance(BubbleRootTask bubbleRootTask, BubbleData bubbleData) {
        return new BubbleHelperImpl(bubbleRootTask, bubbleData);
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public BubbleHelperImpl get() {
        return newInstance((BubbleRootTask) this.bubbleRootTaskProvider.get(), (BubbleData) this.bubbleDataProvider.get());
    }
}
