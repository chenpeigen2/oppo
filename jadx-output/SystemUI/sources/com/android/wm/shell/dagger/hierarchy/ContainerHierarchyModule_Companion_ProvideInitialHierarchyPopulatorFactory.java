package com.android.wm.shell.dagger.hierarchy;

import com.android.wm.shell.RootDisplayAreaOrganizer;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.hierarchy.ContainerHierarchy;
import com.android.wm.shell.hierarchy.updates.HierarchyUpdater;
import com.android.wm.shell.hierarchy.updates.InitialHierarchyPopulator;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ContainerHierarchyModule_Companion_ProvideInitialHierarchyPopulatorFactory implements Factory {
    private final Provider hierarchyProvider;
    private final Provider rootDisplayAreaOrganizerProvider;
    private final Provider shellInitProvider;
    private final Provider shellTaskOrganizerProvider;
    private final Provider taskDisplayAreaOrganizerProvider;
    private final Provider updaterProvider;

    private ContainerHierarchyModule_Companion_ProvideInitialHierarchyPopulatorFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6) {
        this.shellTaskOrganizerProvider = provider;
        this.rootDisplayAreaOrganizerProvider = provider2;
        this.taskDisplayAreaOrganizerProvider = provider3;
        this.hierarchyProvider = provider4;
        this.updaterProvider = provider5;
        this.shellInitProvider = provider6;
    }

    public static ContainerHierarchyModule_Companion_ProvideInitialHierarchyPopulatorFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6) {
        return new ContainerHierarchyModule_Companion_ProvideInitialHierarchyPopulatorFactory(provider, provider2, provider3, provider4, provider5, provider6);
    }

    public static InitialHierarchyPopulator provideInitialHierarchyPopulator(ShellTaskOrganizer shellTaskOrganizer, RootDisplayAreaOrganizer rootDisplayAreaOrganizer, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, ContainerHierarchy containerHierarchy, HierarchyUpdater hierarchyUpdater, ShellInit shellInit) {
        InitialHierarchyPopulator initialHierarchyPopulatorProvideInitialHierarchyPopulator = ContainerHierarchyModule.Companion.provideInitialHierarchyPopulator(shellTaskOrganizer, rootDisplayAreaOrganizer, rootTaskDisplayAreaOrganizer, containerHierarchy, hierarchyUpdater, shellInit);
        initialHierarchyPopulatorProvideInitialHierarchyPopulator.getClass();
        return initialHierarchyPopulatorProvideInitialHierarchyPopulator;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public InitialHierarchyPopulator get() {
        return provideInitialHierarchyPopulator((ShellTaskOrganizer) this.shellTaskOrganizerProvider.get(), (RootDisplayAreaOrganizer) this.rootDisplayAreaOrganizerProvider.get(), (RootTaskDisplayAreaOrganizer) this.taskDisplayAreaOrganizerProvider.get(), (ContainerHierarchy) this.hierarchyProvider.get(), (HierarchyUpdater) this.updaterProvider.get(), (ShellInit) this.shellInitProvider.get());
    }
}
