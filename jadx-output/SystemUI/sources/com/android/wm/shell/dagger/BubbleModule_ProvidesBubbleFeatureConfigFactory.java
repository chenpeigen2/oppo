package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.shared.bubbles.BubbleFeatureConfig;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BubbleModule_ProvidesBubbleFeatureConfigFactory implements Factory {
    private final Provider contextProvider;
    private final Provider desktopStateProvider;

    private BubbleModule_ProvidesBubbleFeatureConfigFactory(Provider provider, Provider provider2) {
        this.contextProvider = provider;
        this.desktopStateProvider = provider2;
    }

    public static BubbleModule_ProvidesBubbleFeatureConfigFactory create(Provider provider, Provider provider2) {
        return new BubbleModule_ProvidesBubbleFeatureConfigFactory(provider, provider2);
    }

    public static BubbleFeatureConfig providesBubbleFeatureConfig(Context context, DesktopState desktopState) {
        BubbleFeatureConfig bubbleFeatureConfigProvidesBubbleFeatureConfig = BubbleModule.providesBubbleFeatureConfig(context, desktopState);
        bubbleFeatureConfigProvidesBubbleFeatureConfig.getClass();
        return bubbleFeatureConfigProvidesBubbleFeatureConfig;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public BubbleFeatureConfig get() {
        return providesBubbleFeatureConfig((Context) this.contextProvider.get(), (DesktopState) this.desktopStateProvider.get());
    }
}
