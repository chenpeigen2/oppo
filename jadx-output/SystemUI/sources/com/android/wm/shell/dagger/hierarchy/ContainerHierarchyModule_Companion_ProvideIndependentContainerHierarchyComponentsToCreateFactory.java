package com.android.wm.shell.dagger.hierarchy;

import com.android.wm.shell.hierarchy.ContainerHierarchyCommandHandler;
import com.android.wm.shell.hierarchy.ContainerHierarchyController;
import com.android.wm.shell.hierarchy.updates.HierarchyUpdateRequester;
import com.android.wm.shell.hierarchy.updates.HierarchyUpdater;
import com.android.wm.shell.hierarchy.updates.InitialHierarchyPopulator;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ContainerHierarchyModule_Companion_ProvideIndependentContainerHierarchyComponentsToCreateFactory implements Factory {
    private final Provider containerHierarchyCommandHandlerProvider;
    private final Provider containerHierarchyControllerProvider;
    private final Provider containerHierarchyUpdateRequesterProvider;
    private final Provider containerHierarchyUpdaterProvider;
    private final Provider initialContainerHierarchyPopulatorProvider;

    private ContainerHierarchyModule_Companion_ProvideIndependentContainerHierarchyComponentsToCreateFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        this.initialContainerHierarchyPopulatorProvider = provider;
        this.containerHierarchyUpdaterProvider = provider2;
        this.containerHierarchyUpdateRequesterProvider = provider3;
        this.containerHierarchyCommandHandlerProvider = provider4;
        this.containerHierarchyControllerProvider = provider5;
    }

    public static ContainerHierarchyModule_Companion_ProvideIndependentContainerHierarchyComponentsToCreateFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        return new ContainerHierarchyModule_Companion_ProvideIndependentContainerHierarchyComponentsToCreateFactory(provider, provider2, provider3, provider4, provider5);
    }

    public static Object provideIndependentContainerHierarchyComponentsToCreate(InitialHierarchyPopulator initialHierarchyPopulator, HierarchyUpdater hierarchyUpdater, HierarchyUpdateRequester hierarchyUpdateRequester, ContainerHierarchyCommandHandler containerHierarchyCommandHandler, Optional<ContainerHierarchyController> optional) {
        Object objProvideIndependentContainerHierarchyComponentsToCreate = ContainerHierarchyModule.Companion.provideIndependentContainerHierarchyComponentsToCreate(initialHierarchyPopulator, hierarchyUpdater, hierarchyUpdateRequester, containerHierarchyCommandHandler, optional);
        objProvideIndependentContainerHierarchyComponentsToCreate.getClass();
        return objProvideIndependentContainerHierarchyComponentsToCreate;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Object get() {
        return provideIndependentContainerHierarchyComponentsToCreate((InitialHierarchyPopulator) this.initialContainerHierarchyPopulatorProvider.get(), (HierarchyUpdater) this.containerHierarchyUpdaterProvider.get(), (HierarchyUpdateRequester) this.containerHierarchyUpdateRequesterProvider.get(), (ContainerHierarchyCommandHandler) this.containerHierarchyCommandHandlerProvider.get(), (Optional) this.containerHierarchyControllerProvider.get());
    }
}
