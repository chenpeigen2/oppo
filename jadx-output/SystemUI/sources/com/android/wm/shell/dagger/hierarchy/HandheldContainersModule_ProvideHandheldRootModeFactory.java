package com.android.wm.shell.dagger.hierarchy;

import com.android.wm.shell.hierarchy.experimental.HandheldRootMode;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class HandheldContainersModule_ProvideHandheldRootModeFactory implements Factory {
    private final HandheldContainersModule module;

    private HandheldContainersModule_ProvideHandheldRootModeFactory(HandheldContainersModule handheldContainersModule) {
        this.module = handheldContainersModule;
    }

    public static HandheldContainersModule_ProvideHandheldRootModeFactory create(HandheldContainersModule handheldContainersModule) {
        return new HandheldContainersModule_ProvideHandheldRootModeFactory(handheldContainersModule);
    }

    public static HandheldRootMode provideHandheldRootMode(HandheldContainersModule handheldContainersModule) {
        HandheldRootMode handheldRootModeProvideHandheldRootMode = handheldContainersModule.provideHandheldRootMode();
        handheldRootModeProvideHandheldRootMode.getClass();
        return handheldRootModeProvideHandheldRootMode;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public HandheldRootMode get() {
        return provideHandheldRootMode(this.module);
    }
}
