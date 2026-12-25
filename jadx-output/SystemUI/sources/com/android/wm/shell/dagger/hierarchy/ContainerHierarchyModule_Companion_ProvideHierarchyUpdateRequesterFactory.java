package com.android.wm.shell.dagger.hierarchy;

import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.hierarchy.ContainerHierarchy;
import com.android.wm.shell.hierarchy.updates.HierarchyUpdateRequester;
import com.android.wm.shell.hierarchy.updates.HierarchyUpdater;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ContainerHierarchyModule_Companion_ProvideHierarchyUpdateRequesterFactory implements Factory {
    private final Provider displayControllerProvider;
    private final Provider hierarchyProvider;
    private final Provider shellTaskOrganizerProvider;
    private final Provider transitionsProvider;
    private final Provider updaterProvider;

    private ContainerHierarchyModule_Companion_ProvideHierarchyUpdateRequesterFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        this.displayControllerProvider = provider;
        this.transitionsProvider = provider2;
        this.hierarchyProvider = provider3;
        this.updaterProvider = provider4;
        this.shellTaskOrganizerProvider = provider5;
    }

    public static ContainerHierarchyModule_Companion_ProvideHierarchyUpdateRequesterFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        return new ContainerHierarchyModule_Companion_ProvideHierarchyUpdateRequesterFactory(provider, provider2, provider3, provider4, provider5);
    }

    public static HierarchyUpdateRequester provideHierarchyUpdateRequester(DisplayController displayController, Transitions transitions, ContainerHierarchy containerHierarchy, HierarchyUpdater hierarchyUpdater, ShellTaskOrganizer shellTaskOrganizer) {
        HierarchyUpdateRequester hierarchyUpdateRequesterProvideHierarchyUpdateRequester = ContainerHierarchyModule.Companion.provideHierarchyUpdateRequester(displayController, transitions, containerHierarchy, hierarchyUpdater, shellTaskOrganizer);
        hierarchyUpdateRequesterProvideHierarchyUpdateRequester.getClass();
        return hierarchyUpdateRequesterProvideHierarchyUpdateRequester;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public HierarchyUpdateRequester get() {
        return provideHierarchyUpdateRequester((DisplayController) this.displayControllerProvider.get(), (Transitions) this.transitionsProvider.get(), (ContainerHierarchy) this.hierarchyProvider.get(), (HierarchyUpdater) this.updaterProvider.get(), (ShellTaskOrganizer) this.shellTaskOrganizerProvider.get());
    }
}
