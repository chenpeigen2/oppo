package com.android.wm.shell.bubbles.logging;

import com.android.internal.logging.InstanceIdSequence;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class BubbleSessionTrackerImpl_Factory implements Factory {
    private final Provider instanceIdSequenceProvider;
    private final Provider loggerProvider;

    private BubbleSessionTrackerImpl_Factory(Provider provider, Provider provider2) {
        this.instanceIdSequenceProvider = provider;
        this.loggerProvider = provider2;
    }

    public static BubbleSessionTrackerImpl_Factory create(Provider provider, Provider provider2) {
        return new BubbleSessionTrackerImpl_Factory(provider, provider2);
    }

    public static BubbleSessionTrackerImpl newInstance(InstanceIdSequence instanceIdSequence, BubbleLogger bubbleLogger) {
        return new BubbleSessionTrackerImpl(instanceIdSequence, bubbleLogger);
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public BubbleSessionTrackerImpl get() {
        return newInstance((InstanceIdSequence) this.instanceIdSequenceProvider.get(), (BubbleLogger) this.loggerProvider.get());
    }
}
