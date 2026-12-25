package com.android.wm.shell.dagger.hierarchy;

import com.android.wm.shell.hierarchy.updates.InitialHierarchyPopulator;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ContainerHierarchyModule_Companion_ProvideContainerHierarchyDependencyFactory implements Factory {
    private final Provider initialHierarchyPopulatorProvider;

    private ContainerHierarchyModule_Companion_ProvideContainerHierarchyDependencyFactory(Provider provider) {
        this.initialHierarchyPopulatorProvider = provider;
    }

    public static ContainerHierarchyModule_Companion_ProvideContainerHierarchyDependencyFactory create(Provider provider) {
        return new ContainerHierarchyModule_Companion_ProvideContainerHierarchyDependencyFactory(provider);
    }

    public static Optional<ContainerHierarchyDependency> provideContainerHierarchyDependency(InitialHierarchyPopulator initialHierarchyPopulator) {
        Optional<ContainerHierarchyDependency> optionalProvideContainerHierarchyDependency = ContainerHierarchyModule.Companion.provideContainerHierarchyDependency(initialHierarchyPopulator);
        optionalProvideContainerHierarchyDependency.getClass();
        return optionalProvideContainerHierarchyDependency;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<ContainerHierarchyDependency> get() {
        return provideContainerHierarchyDependency((InitialHierarchyPopulator) this.initialHierarchyPopulatorProvider.get());
    }
}
