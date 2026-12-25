package com.android.wm.shell.dagger.hierarchy;

import com.android.wm.shell.hierarchy.ContainerHierarchy;
import com.android.wm.shell.hierarchy.ContainerHierarchyCommandHandler;
import com.android.wm.shell.hierarchy.modes.FormFactorModes;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ContainerHierarchyModule_Companion_ProvideContainerHierarchyCommandHandlerFactory implements Factory {
    private final Provider formFactorModesProvider;
    private final Provider hierarchyProvider;
    private final Provider shellCommandHandlerProvider;
    private final Provider shellInitProvider;

    private ContainerHierarchyModule_Companion_ProvideContainerHierarchyCommandHandlerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        this.hierarchyProvider = provider;
        this.formFactorModesProvider = provider2;
        this.shellInitProvider = provider3;
        this.shellCommandHandlerProvider = provider4;
    }

    public static ContainerHierarchyModule_Companion_ProvideContainerHierarchyCommandHandlerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        return new ContainerHierarchyModule_Companion_ProvideContainerHierarchyCommandHandlerFactory(provider, provider2, provider3, provider4);
    }

    public static ContainerHierarchyCommandHandler provideContainerHierarchyCommandHandler(ContainerHierarchy containerHierarchy, FormFactorModes formFactorModes, ShellInit shellInit, ShellCommandHandler shellCommandHandler) {
        ContainerHierarchyCommandHandler containerHierarchyCommandHandlerProvideContainerHierarchyCommandHandler = ContainerHierarchyModule.Companion.provideContainerHierarchyCommandHandler(containerHierarchy, formFactorModes, shellInit, shellCommandHandler);
        containerHierarchyCommandHandlerProvideContainerHierarchyCommandHandler.getClass();
        return containerHierarchyCommandHandlerProvideContainerHierarchyCommandHandler;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public ContainerHierarchyCommandHandler get() {
        return provideContainerHierarchyCommandHandler((ContainerHierarchy) this.hierarchyProvider.get(), (FormFactorModes) this.formFactorModesProvider.get(), (ShellInit) this.shellInitProvider.get(), (ShellCommandHandler) this.shellCommandHandlerProvider.get());
    }
}
