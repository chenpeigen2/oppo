package com.android.wm.shell.dagger;

import android.content.Context;
import android.os.Handler;
import com.android.internal.policy.FoldLockSettingsObserver;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BubbleModule_ProvideFoldLockSettingsObserverFactory implements Factory {
    private final Provider contextProvider;
    private final Provider mainHandlerProvider;

    private BubbleModule_ProvideFoldLockSettingsObserverFactory(Provider provider, Provider provider2) {
        this.contextProvider = provider;
        this.mainHandlerProvider = provider2;
    }

    public static BubbleModule_ProvideFoldLockSettingsObserverFactory create(Provider provider, Provider provider2) {
        return new BubbleModule_ProvideFoldLockSettingsObserverFactory(provider, provider2);
    }

    public static FoldLockSettingsObserver provideFoldLockSettingsObserver(Context context, Handler handler) {
        FoldLockSettingsObserver foldLockSettingsObserverProvideFoldLockSettingsObserver = BubbleModule.provideFoldLockSettingsObserver(context, handler);
        foldLockSettingsObserverProvideFoldLockSettingsObserver.getClass();
        return foldLockSettingsObserverProvideFoldLockSettingsObserver;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public FoldLockSettingsObserver get() {
        return provideFoldLockSettingsObserver((Context) this.contextProvider.get(), (Handler) this.mainHandlerProvider.get());
    }
}
