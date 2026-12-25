package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.bubbles.BubbleEducationController;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BubbleModule_ProvideBubbleEducationProviderFactory implements Factory {
    private final Provider contextProvider;

    private BubbleModule_ProvideBubbleEducationProviderFactory(Provider provider) {
        this.contextProvider = provider;
    }

    public static BubbleModule_ProvideBubbleEducationProviderFactory create(Provider provider) {
        return new BubbleModule_ProvideBubbleEducationProviderFactory(provider);
    }

    public static BubbleEducationController provideBubbleEducationProvider(Context context) {
        BubbleEducationController bubbleEducationControllerProvideBubbleEducationProvider = BubbleModule.provideBubbleEducationProvider(context);
        bubbleEducationControllerProvideBubbleEducationProvider.getClass();
        return bubbleEducationControllerProvideBubbleEducationProvider;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public BubbleEducationController get() {
        return provideBubbleEducationProvider((Context) this.contextProvider.get());
    }
}
