package com.android.wm.shell.dagger.hierarchy;

import android.content.Context;
import android.hardware.devicestate.DeviceStateManager;
import android.os.Handler;
import com.android.wm.shell.RootDisplayAreaOrganizer;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.dagger.WMSingleton;
import com.android.wm.shell.hierarchy.ContainerHierarchy;
import com.android.wm.shell.hierarchy.ContainerHierarchyCommandHandler;
import com.android.wm.shell.hierarchy.ContainerHierarchyController;
import com.android.wm.shell.hierarchy.modes.FormFactorModes;
import com.android.wm.shell.hierarchy.updates.HierarchyUpdateRequester;
import com.android.wm.shell.hierarchy.updates.HierarchyUpdateRequesterImpl;
import com.android.wm.shell.hierarchy.updates.HierarchyUpdater;
import com.android.wm.shell.hierarchy.updates.InitialHierarchyPopulator;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import java.util.Optional;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class ContainerHierarchyModule {
    public static final Companion Companion = new Companion(null);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @WMSingleton
        public final ContainerHierarchy provideContainerHierarchy() {
            return new ContainerHierarchy();
        }

        @WMSingleton
        public final ContainerHierarchyCommandHandler provideContainerHierarchyCommandHandler(ContainerHierarchy containerHierarchy, FormFactorModes formFactorModes, ShellInit shellInit, ShellCommandHandler shellCommandHandler) {
            return new ContainerHierarchyCommandHandler(containerHierarchy, formFactorModes, shellInit, shellCommandHandler);
        }

        @WMSingleton
        public final Optional<ContainerHierarchyController> provideContainerHierarchyController(ShellInit shellInit, ShellCommandHandler shellCommandHandler, DisplayController displayController, ContainerHierarchy containerHierarchy) {
            return Optional.empty();
        }

        @WMSingleton
        public final Optional<ContainerHierarchyDependency> provideContainerHierarchyDependency(InitialHierarchyPopulator initialHierarchyPopulator) {
            return Optional.empty();
        }

        @WMSingleton
        public final HierarchyUpdateRequester provideHierarchyUpdateRequester(DisplayController displayController, Transitions transitions, ContainerHierarchy containerHierarchy, HierarchyUpdater hierarchyUpdater, ShellTaskOrganizer shellTaskOrganizer) {
            return new HierarchyUpdateRequesterImpl(displayController, transitions, containerHierarchy, hierarchyUpdater, shellTaskOrganizer);
        }

        @WMSingleton
        public final HierarchyUpdater provideHierarchyUpdater(Context context, ShellController shellController, ShellTaskOrganizer shellTaskOrganizer, Transitions transitions, DisplayInsetsController displayInsetsController, DeviceStateManager deviceStateManager, ContainerHierarchy containerHierarchy, FormFactorModes formFactorModes, ShellInit shellInit, @ShellMainThread ShellExecutor shellExecutor, @ShellMainThread Handler handler) {
            return new HierarchyUpdater(context, shellController, shellTaskOrganizer, transitions, displayInsetsController, deviceStateManager, containerHierarchy, formFactorModes, shellInit, shellExecutor, handler);
        }

        @ContainerHierarchyCreateTriggerOverride
        @WMSingleton
        public final Object provideIndependentContainerHierarchyComponentsToCreate(InitialHierarchyPopulator initialHierarchyPopulator, HierarchyUpdater hierarchyUpdater, HierarchyUpdateRequester hierarchyUpdateRequester, ContainerHierarchyCommandHandler containerHierarchyCommandHandler, Optional<ContainerHierarchyController> optional) {
            return new Object();
        }

        @WMSingleton
        public final InitialHierarchyPopulator provideInitialHierarchyPopulator(ShellTaskOrganizer shellTaskOrganizer, RootDisplayAreaOrganizer rootDisplayAreaOrganizer, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, ContainerHierarchy containerHierarchy, HierarchyUpdater hierarchyUpdater, ShellInit shellInit) {
            return new InitialHierarchyPopulator(shellTaskOrganizer, rootDisplayAreaOrganizer, rootTaskDisplayAreaOrganizer, containerHierarchy, hierarchyUpdater, shellInit);
        }

        private Companion() {
        }
    }
}
