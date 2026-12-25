package com.android.wm.shell.bubbles.fold;

import com.android.internal.policy.FoldLockSettingsObserver;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class BubblesFoldLockSettingsObserverImpl_Factory implements Factory {
    private final Provider foldLockSettingsObserverProvider;

    private BubblesFoldLockSettingsObserverImpl_Factory(Provider provider) {
        this.foldLockSettingsObserverProvider = provider;
    }

    public static BubblesFoldLockSettingsObserverImpl_Factory create(Provider provider) {
        return new BubblesFoldLockSettingsObserverImpl_Factory(provider);
    }

    public static BubblesFoldLockSettingsObserverImpl newInstance(FoldLockSettingsObserver foldLockSettingsObserver) {
        return new BubblesFoldLockSettingsObserverImpl(foldLockSettingsObserver);
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public BubblesFoldLockSettingsObserverImpl get() {
        return newInstance((FoldLockSettingsObserver) this.foldLockSettingsObserverProvider.get());
    }
}
