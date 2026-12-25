package com.android.wm.shell.dagger.hierarchy;

import android.content.Context;
import com.android.wm.shell.hierarchy.ContainerHierarchy;
import com.android.wm.shell.hierarchy.experimental.AlwaysOnTopMode;
import com.android.wm.shell.hierarchy.modes.handheld.HandheldModeRequester;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class HandheldContainersModule_ProvideAlwaysOnTopModeFactory implements Factory {
    private final Provider contextProvider;
    private final Provider hierarchyProvider;
    private final Provider modeRequesterProvider;
    private final HandheldContainersModule module;

    private HandheldContainersModule_ProvideAlwaysOnTopModeFactory(HandheldContainersModule handheldContainersModule, Provider provider, Provider provider2, Provider provider3) {
        this.module = handheldContainersModule;
        this.contextProvider = provider;
        this.hierarchyProvider = provider2;
        this.modeRequesterProvider = provider3;
    }

    public static HandheldContainersModule_ProvideAlwaysOnTopModeFactory create(HandheldContainersModule handheldContainersModule, Provider provider, Provider provider2, Provider provider3) {
        return new HandheldContainersModule_ProvideAlwaysOnTopModeFactory(handheldContainersModule, provider, provider2, provider3);
    }

    public static AlwaysOnTopMode provideAlwaysOnTopMode(HandheldContainersModule handheldContainersModule, Context context, ContainerHierarchy containerHierarchy, HandheldModeRequester handheldModeRequester) {
        AlwaysOnTopMode alwaysOnTopModeProvideAlwaysOnTopMode = handheldContainersModule.provideAlwaysOnTopMode(context, containerHierarchy, handheldModeRequester);
        alwaysOnTopModeProvideAlwaysOnTopMode.getClass();
        return alwaysOnTopModeProvideAlwaysOnTopMode;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public AlwaysOnTopMode get() {
        return provideAlwaysOnTopMode(this.module, (Context) this.contextProvider.get(), (ContainerHierarchy) this.hierarchyProvider.get(), (HandheldModeRequester) this.modeRequesterProvider.get());
    }
}
