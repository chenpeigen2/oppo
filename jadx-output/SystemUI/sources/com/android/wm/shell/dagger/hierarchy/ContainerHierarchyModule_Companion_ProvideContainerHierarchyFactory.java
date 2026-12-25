package com.android.wm.shell.dagger.hierarchy;

import com.android.wm.shell.hierarchy.ContainerHierarchy;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ContainerHierarchyModule_Companion_ProvideContainerHierarchyFactory implements Factory {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class InstanceHolder {
        static final ContainerHierarchyModule_Companion_ProvideContainerHierarchyFactory INSTANCE = new ContainerHierarchyModule_Companion_ProvideContainerHierarchyFactory();

        private InstanceHolder() {
        }
    }

    public static ContainerHierarchyModule_Companion_ProvideContainerHierarchyFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ContainerHierarchy provideContainerHierarchy() {
        ContainerHierarchy containerHierarchyProvideContainerHierarchy = ContainerHierarchyModule.Companion.provideContainerHierarchy();
        containerHierarchyProvideContainerHierarchy.getClass();
        return containerHierarchyProvideContainerHierarchy;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public ContainerHierarchy get() {
        return provideContainerHierarchy();
    }
}
