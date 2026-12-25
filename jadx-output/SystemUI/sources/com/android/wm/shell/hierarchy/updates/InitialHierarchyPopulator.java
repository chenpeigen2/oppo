package com.android.wm.shell.hierarchy.updates;

import android.app.ActivityManager;
import android.util.Pair;
import android.view.SurfaceControl;
import android.window.DisplayAreaInfo;
import com.android.wm.shell.RootDisplayAreaOrganizer;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.hierarchy.ContainerHierarchy;
import com.android.wm.shell.hierarchy.containers.Container;
import com.android.wm.shell.hierarchy.modes.Mode;
import com.android.wm.shell.hierarchy.properties.DisplayAreaContainerProperties;
import com.android.wm.shell.hierarchy.properties.DisplayContainerProperties;
import com.android.wm.shell.hierarchy.properties.TaskContainerProperties;
import com.android.wm.shell.hierarchy.utils.HierarchyUtils;
import com.android.wm.shell.sysui.ShellInit;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class InitialHierarchyPopulator {
    private final ContainerHierarchy hierarchy;
    private final RootDisplayAreaOrganizer rootDisplayAreaOrganizer;
    private final ShellTaskOrganizer shellTaskOrganizer;
    private final RootTaskDisplayAreaOrganizer taskDisplayAreaOrganizer;
    private final HierarchyUpdater updater;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.hierarchy.updates.InitialHierarchyPopulator$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    final /* synthetic */ class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            InitialHierarchyPopulator.this.onInit();
        }
    }

    public InitialHierarchyPopulator(ShellTaskOrganizer shellTaskOrganizer, RootDisplayAreaOrganizer rootDisplayAreaOrganizer, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, ContainerHierarchy containerHierarchy, HierarchyUpdater hierarchyUpdater, ShellInit shellInit) {
        this.shellTaskOrganizer = shellTaskOrganizer;
        this.rootDisplayAreaOrganizer = rootDisplayAreaOrganizer;
        this.taskDisplayAreaOrganizer = rootTaskDisplayAreaOrganizer;
        this.hierarchy = containerHierarchy;
        this.updater = hierarchyUpdater;
    }

    public final void addInitialRootDisplayAreas(List<? extends Pair<DisplayAreaInfo, SurfaceControl>> list) {
        for (Pair<DisplayAreaInfo, SurfaceControl> pair : list) {
            DisplayAreaInfo displayAreaInfo = (DisplayAreaInfo) pair.first;
            DisplayContainerProperties displayContainerProperties = new DisplayContainerProperties(displayAreaInfo.displayId);
            displayContainerProperties.setConfig(displayAreaInfo.configuration);
            Container container = new Container(displayAreaInfo.token, displayContainerProperties, null, 4, null);
            container.setLeash((SurfaceControl) pair.second);
            container.setParent(this.hierarchy.getRoot());
        }
    }

    public final void addInitialTaskDisplayAreas(List<? extends Pair<DisplayAreaInfo, SurfaceControl>> list) {
        for (Pair<DisplayAreaInfo, SurfaceControl> pair : list) {
            DisplayAreaInfo displayAreaInfo = (DisplayAreaInfo) pair.first;
            DisplayAreaContainerProperties displayAreaContainerProperties = new DisplayAreaContainerProperties(displayAreaInfo.featureId);
            displayAreaContainerProperties.setConfig(displayAreaInfo.configuration);
            Container container = new Container(displayAreaInfo.token, displayAreaContainerProperties, null, 4, null);
            container.setLeash((SurfaceControl) pair.second);
            container.setParent(this.hierarchy.getDisplay(displayAreaInfo.displayId));
        }
    }

    public final void addInitialTasks(List<? extends Pair<ActivityManager.RunningTaskInfo, SurfaceControl>> list) {
        ArrayList arrayList = new ArrayList();
        for (Pair<ActivityManager.RunningTaskInfo, SurfaceControl> pair : list) {
            ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) pair.first;
            runningTaskInfo.getClass();
            TaskContainerProperties taskContainerProperties = new TaskContainerProperties(runningTaskInfo);
            taskContainerProperties.setConfig(runningTaskInfo.configuration);
            Container container = new Container(runningTaskInfo.token, taskContainerProperties, null, 4, null);
            container.setLeash((SurfaceControl) pair.second);
            arrayList.add(container);
        }
        CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new Comparator() { // from class: com.android.wm.shell.hierarchy.updates.InitialHierarchyPopulator.addInitialTasks.1
            @Override // java.util.Comparator
            public final int compare(Container container2, Container container3) {
                int i = container2.taskProps().getTaskInfo().parentTaskId;
                return -container3.taskProps().getTaskInfo().parentTaskId;
            }
        });
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Container container2 = (Container) obj;
            container2.setParent(HierarchyUtils.Companion.resolveParentForContainer(this.hierarchy.getRoot(), container2, null, container2.taskProps().getTaskInfo().displayId));
        }
    }

    public final void onInit() {
        HierarchySnapshot hierarchySnapshot = new HierarchySnapshot(this.hierarchy.toContainerList());
        addInitialRootDisplayAreas(this.rootDisplayAreaOrganizer.getInitialRootDisplayAreas());
        addInitialTaskDisplayAreas(this.taskDisplayAreaOrganizer.getInitialTaskDisplayAreas());
        addInitialTasks(this.shellTaskOrganizer.getInitialTasks());
        HierarchyUpdater.notifyModes$default(this.updater, new Mode.UpdateContext("Initial population", null, null, 6, null), hierarchySnapshot, null, 4, null);
    }
}
