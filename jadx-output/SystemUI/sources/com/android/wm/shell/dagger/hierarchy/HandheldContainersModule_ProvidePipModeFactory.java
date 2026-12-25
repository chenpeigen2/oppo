package com.android.wm.shell.dagger.hierarchy;

import android.content.Context;
import com.android.wm.shell.hierarchy.ContainerHierarchy;
import com.android.wm.shell.hierarchy.experimental.testsplit.PipMode;
import com.android.wm.shell.hierarchy.modes.handheld.HandheldModeRequester;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class HandheldContainersModule_ProvidePipModeFactory implements Factory {
    private final Provider contextProvider;
    private final Provider hierarchyProvider;
    private final Provider modeRequesterProvider;
    private final HandheldContainersModule module;

    private HandheldContainersModule_ProvidePipModeFactory(HandheldContainersModule handheldContainersModule, Provider provider, Provider provider2, Provider provider3) {
        this.module = handheldContainersModule;
        this.contextProvider = provider;
        this.hierarchyProvider = provider2;
        this.modeRequesterProvider = provider3;
    }

    public static HandheldContainersModule_ProvidePipModeFactory create(HandheldContainersModule handheldContainersModule, Provider provider, Provider provider2, Provider provider3) {
        return new HandheldContainersModule_ProvidePipModeFactory(handheldContainersModule, provider, provider2, provider3);
    }

    public static PipMode providePipMode(HandheldContainersModule handheldContainersModule, Context context, ContainerHierarchy containerHierarchy, HandheldModeRequester handheldModeRequester) {
        PipMode pipModeProvidePipMode = handheldContainersModule.providePipMode(context, containerHierarchy, handheldModeRequester);
        pipModeProvidePipMode.getClass();
        return pipModeProvidePipMode;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public PipMode get() {
        return providePipMode(this.module, (Context) this.contextProvider.get(), (ContainerHierarchy) this.hierarchyProvider.get(), (HandheldModeRequester) this.modeRequesterProvider.get());
    }
}
