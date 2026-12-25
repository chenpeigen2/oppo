package com.android.wm.shell.dagger.hierarchy;

import android.content.Context;
import android.hardware.devicestate.DeviceStateManager;
import android.os.Handler;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.hierarchy.ContainerHierarchy;
import com.android.wm.shell.hierarchy.modes.FormFactorModes;
import com.android.wm.shell.hierarchy.updates.HierarchyUpdater;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ContainerHierarchyModule_Companion_ProvideHierarchyUpdaterFactory implements Factory {
    private final Provider appContextProvider;
    private final Provider deviceStateManagerProvider;
    private final Provider displayInsetsControllerProvider;
    private final Provider formFactorModesProvider;
    private final Provider hierarchyProvider;
    private final Provider mainExectorProvider;
    private final Provider mainHandlerProvider;
    private final Provider shellControllerProvider;
    private final Provider shellInitProvider;
    private final Provider shellTaskOrganizerProvider;
    private final Provider transitionsProvider;

    private ContainerHierarchyModule_Companion_ProvideHierarchyUpdaterFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11) {
        this.appContextProvider = provider;
        this.shellControllerProvider = provider2;
        this.shellTaskOrganizerProvider = provider3;
        this.transitionsProvider = provider4;
        this.displayInsetsControllerProvider = provider5;
        this.deviceStateManagerProvider = provider6;
        this.hierarchyProvider = provider7;
        this.formFactorModesProvider = provider8;
        this.shellInitProvider = provider9;
        this.mainExectorProvider = provider10;
        this.mainHandlerProvider = provider11;
    }

    public static ContainerHierarchyModule_Companion_ProvideHierarchyUpdaterFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11) {
        return new ContainerHierarchyModule_Companion_ProvideHierarchyUpdaterFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11);
    }

    public static HierarchyUpdater provideHierarchyUpdater(Context context, ShellController shellController, ShellTaskOrganizer shellTaskOrganizer, Transitions transitions, DisplayInsetsController displayInsetsController, DeviceStateManager deviceStateManager, ContainerHierarchy containerHierarchy, FormFactorModes formFactorModes, ShellInit shellInit, ShellExecutor shellExecutor, Handler handler) {
        HierarchyUpdater hierarchyUpdaterProvideHierarchyUpdater = ContainerHierarchyModule.Companion.provideHierarchyUpdater(context, shellController, shellTaskOrganizer, transitions, displayInsetsController, deviceStateManager, containerHierarchy, formFactorModes, shellInit, shellExecutor, handler);
        hierarchyUpdaterProvideHierarchyUpdater.getClass();
        return hierarchyUpdaterProvideHierarchyUpdater;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public HierarchyUpdater get() {
        return provideHierarchyUpdater((Context) this.appContextProvider.get(), (ShellController) this.shellControllerProvider.get(), (ShellTaskOrganizer) this.shellTaskOrganizerProvider.get(), (Transitions) this.transitionsProvider.get(), (DisplayInsetsController) this.displayInsetsControllerProvider.get(), (DeviceStateManager) this.deviceStateManagerProvider.get(), (ContainerHierarchy) this.hierarchyProvider.get(), (FormFactorModes) this.formFactorModesProvider.get(), (ShellInit) this.shellInitProvider.get(), (ShellExecutor) this.mainExectorProvider.get(), (Handler) this.mainHandlerProvider.get());
    }
}
