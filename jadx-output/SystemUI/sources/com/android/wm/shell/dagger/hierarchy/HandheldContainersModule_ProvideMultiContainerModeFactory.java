package com.android.wm.shell.dagger.hierarchy;

import android.content.Context;
import com.android.wm.shell.hierarchy.ContainerHierarchy;
import com.android.wm.shell.hierarchy.experimental.MultiContainerMode;
import com.android.wm.shell.hierarchy.modes.handheld.HandheldModeRequester;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class HandheldContainersModule_ProvideMultiContainerModeFactory implements Factory {
    private final Provider contextProvider;
    private final Provider hierarchyProvider;
    private final Provider modeRequesterProvider;
    private final HandheldContainersModule module;

    private HandheldContainersModule_ProvideMultiContainerModeFactory(HandheldContainersModule handheldContainersModule, Provider provider, Provider provider2, Provider provider3) {
        this.module = handheldContainersModule;
        this.contextProvider = provider;
        this.hierarchyProvider = provider2;
        this.modeRequesterProvider = provider3;
    }

    public static HandheldContainersModule_ProvideMultiContainerModeFactory create(HandheldContainersModule handheldContainersModule, Provider provider, Provider provider2, Provider provider3) {
        return new HandheldContainersModule_ProvideMultiContainerModeFactory(handheldContainersModule, provider, provider2, provider3);
    }

    public static MultiContainerMode provideMultiContainerMode(HandheldContainersModule handheldContainersModule, Context context, ContainerHierarchy containerHierarchy, HandheldModeRequester handheldModeRequester) {
        MultiContainerMode multiContainerModeProvideMultiContainerMode = handheldContainersModule.provideMultiContainerMode(context, containerHierarchy, handheldModeRequester);
        multiContainerModeProvideMultiContainerMode.getClass();
        return multiContainerModeProvideMultiContainerMode;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public MultiContainerMode get() {
        return provideMultiContainerMode(this.module, (Context) this.contextProvider.get(), (ContainerHierarchy) this.hierarchyProvider.get(), (HandheldModeRequester) this.modeRequesterProvider.get());
    }
}
