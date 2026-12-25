package com.android.wm.shell.dagger.hierarchy;

import android.content.Context;
import com.android.wm.shell.hierarchy.ContainerHierarchy;
import com.android.wm.shell.hierarchy.experimental.testsplit.SplitMode;
import com.android.wm.shell.hierarchy.modes.handheld.HandheldModeRequester;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class HandheldContainersModule_ProvideSplitModeFactory implements Factory {
    private final Provider contextProvider;
    private final Provider hierarchyProvider;
    private final Provider modeRequesterProvider;
    private final HandheldContainersModule module;

    private HandheldContainersModule_ProvideSplitModeFactory(HandheldContainersModule handheldContainersModule, Provider provider, Provider provider2, Provider provider3) {
        this.module = handheldContainersModule;
        this.contextProvider = provider;
        this.hierarchyProvider = provider2;
        this.modeRequesterProvider = provider3;
    }

    public static HandheldContainersModule_ProvideSplitModeFactory create(HandheldContainersModule handheldContainersModule, Provider provider, Provider provider2, Provider provider3) {
        return new HandheldContainersModule_ProvideSplitModeFactory(handheldContainersModule, provider, provider2, provider3);
    }

    public static SplitMode provideSplitMode(HandheldContainersModule handheldContainersModule, Context context, ContainerHierarchy containerHierarchy, HandheldModeRequester handheldModeRequester) {
        SplitMode splitModeProvideSplitMode = handheldContainersModule.provideSplitMode(context, containerHierarchy, handheldModeRequester);
        splitModeProvideSplitMode.getClass();
        return splitModeProvideSplitMode;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public SplitMode get() {
        return provideSplitMode(this.module, (Context) this.contextProvider.get(), (ContainerHierarchy) this.hierarchyProvider.get(), (HandheldModeRequester) this.modeRequesterProvider.get());
    }
}
