package com.android.wm.shell.dagger.hierarchy;

import com.android.wm.shell.hierarchy.ContainerHierarchy;
import com.android.wm.shell.hierarchy.experimental.AlwaysOnTopMode;
import com.android.wm.shell.hierarchy.experimental.HandheldRootMode;
import com.android.wm.shell.hierarchy.experimental.MultiContainerMode;
import com.android.wm.shell.hierarchy.experimental.testsplit.PipMode;
import com.android.wm.shell.hierarchy.experimental.testsplit.SplitMode;
import com.android.wm.shell.hierarchy.modes.FormFactorModes;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class HandheldContainersModule_ProvideOverrideFormFactorModesFactory implements Factory {
    private final Provider alwaysOnTopModeProvider;
    private final Provider hierarchyProvider;
    private final HandheldContainersModule module;
    private final Provider multiContainerModeProvider;
    private final Provider pipModeProvider;
    private final Provider rootModeProvider;
    private final Provider shellInitProvider;
    private final Provider splitModeProvider;

    private HandheldContainersModule_ProvideOverrideFormFactorModesFactory(HandheldContainersModule handheldContainersModule, Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7) {
        this.module = handheldContainersModule;
        this.hierarchyProvider = provider;
        this.rootModeProvider = provider2;
        this.alwaysOnTopModeProvider = provider3;
        this.multiContainerModeProvider = provider4;
        this.splitModeProvider = provider5;
        this.pipModeProvider = provider6;
        this.shellInitProvider = provider7;
    }

    public static HandheldContainersModule_ProvideOverrideFormFactorModesFactory create(HandheldContainersModule handheldContainersModule, Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7) {
        return new HandheldContainersModule_ProvideOverrideFormFactorModesFactory(handheldContainersModule, provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static FormFactorModes provideOverrideFormFactorModes(HandheldContainersModule handheldContainersModule, ContainerHierarchy containerHierarchy, HandheldRootMode handheldRootMode, AlwaysOnTopMode alwaysOnTopMode, MultiContainerMode multiContainerMode, SplitMode splitMode, PipMode pipMode, ShellInit shellInit) {
        FormFactorModes formFactorModesProvideOverrideFormFactorModes = handheldContainersModule.provideOverrideFormFactorModes(containerHierarchy, handheldRootMode, alwaysOnTopMode, multiContainerMode, splitMode, pipMode, shellInit);
        formFactorModesProvideOverrideFormFactorModes.getClass();
        return formFactorModesProvideOverrideFormFactorModes;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public FormFactorModes get() {
        return provideOverrideFormFactorModes(this.module, (ContainerHierarchy) this.hierarchyProvider.get(), (HandheldRootMode) this.rootModeProvider.get(), (AlwaysOnTopMode) this.alwaysOnTopModeProvider.get(), (MultiContainerMode) this.multiContainerModeProvider.get(), (SplitMode) this.splitModeProvider.get(), (PipMode) this.pipModeProvider.get(), (ShellInit) this.shellInitProvider.get());
    }
}
