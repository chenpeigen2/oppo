package com.android.wm.shell.dagger.hierarchy;

import com.android.wm.shell.hierarchy.modes.handheld.HandheldModeRequester;
import dagger.Lazy;
import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class HandheldContainersModule_ProvideHandheldModeRequesterFactory implements Factory {
    private final Provider alwaysOnTopModeLazyProvider;
    private final HandheldContainersModule module;
    private final Provider multiContainerModeLazyProvider;
    private final Provider pipModeLazyProvider;
    private final Provider splitModeLazyProvider;

    private HandheldContainersModule_ProvideHandheldModeRequesterFactory(HandheldContainersModule handheldContainersModule, Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        this.module = handheldContainersModule;
        this.alwaysOnTopModeLazyProvider = provider;
        this.multiContainerModeLazyProvider = provider2;
        this.splitModeLazyProvider = provider3;
        this.pipModeLazyProvider = provider4;
    }

    public static HandheldContainersModule_ProvideHandheldModeRequesterFactory create(HandheldContainersModule handheldContainersModule, Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        return new HandheldContainersModule_ProvideHandheldModeRequesterFactory(handheldContainersModule, provider, provider2, provider3, provider4);
    }

    public static HandheldModeRequester provideHandheldModeRequester(HandheldContainersModule handheldContainersModule, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4) {
        HandheldModeRequester handheldModeRequesterProvideHandheldModeRequester = handheldContainersModule.provideHandheldModeRequester(lazy, lazy2, lazy3, lazy4);
        handheldModeRequesterProvideHandheldModeRequester.getClass();
        return handheldModeRequesterProvideHandheldModeRequester;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public HandheldModeRequester get() {
        return provideHandheldModeRequester(this.module, DoubleCheck.lazy(this.alwaysOnTopModeLazyProvider), DoubleCheck.lazy(this.multiContainerModeLazyProvider), DoubleCheck.lazy(this.splitModeLazyProvider), DoubleCheck.lazy(this.pipModeLazyProvider));
    }
}
