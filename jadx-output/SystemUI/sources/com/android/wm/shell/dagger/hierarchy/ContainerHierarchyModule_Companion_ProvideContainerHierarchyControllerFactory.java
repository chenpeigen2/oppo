package com.android.wm.shell.dagger.hierarchy;

import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.hierarchy.ContainerHierarchy;
import com.android.wm.shell.hierarchy.ContainerHierarchyController;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ContainerHierarchyModule_Companion_ProvideContainerHierarchyControllerFactory implements Factory {
    private final Provider displayControllerProvider;
    private final Provider hierarchyProvider;
    private final Provider shellCommandHandlerProvider;
    private final Provider shellInitProvider;

    private ContainerHierarchyModule_Companion_ProvideContainerHierarchyControllerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        this.shellInitProvider = provider;
        this.shellCommandHandlerProvider = provider2;
        this.displayControllerProvider = provider3;
        this.hierarchyProvider = provider4;
    }

    public static ContainerHierarchyModule_Companion_ProvideContainerHierarchyControllerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        return new ContainerHierarchyModule_Companion_ProvideContainerHierarchyControllerFactory(provider, provider2, provider3, provider4);
    }

    public static Optional<ContainerHierarchyController> provideContainerHierarchyController(ShellInit shellInit, ShellCommandHandler shellCommandHandler, DisplayController displayController, ContainerHierarchy containerHierarchy) {
        Optional<ContainerHierarchyController> optionalProvideContainerHierarchyController = ContainerHierarchyModule.Companion.provideContainerHierarchyController(shellInit, shellCommandHandler, displayController, containerHierarchy);
        optionalProvideContainerHierarchyController.getClass();
        return optionalProvideContainerHierarchyController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<ContainerHierarchyController> get() {
        return provideContainerHierarchyController((ShellInit) this.shellInitProvider.get(), (ShellCommandHandler) this.shellCommandHandlerProvider.get(), (DisplayController) this.displayControllerProvider.get(), (ContainerHierarchy) this.hierarchyProvider.get());
    }
}
