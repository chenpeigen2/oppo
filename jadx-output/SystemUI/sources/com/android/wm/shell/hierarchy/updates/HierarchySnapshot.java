package com.android.wm.shell.hierarchy.updates;

import com.android.wm.shell.hierarchy.containers.Container;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class HierarchySnapshot {
    public static final int CHANGED_BOUNDS = 4;
    public static final int CHANGED_CHILDREN = 3;
    public static final int CHANGED_FOCUS = 201;
    public static final int CHANGED_INSETS = 301;
    public static final int CHANGED_IS_FOLDED = 205;
    public static final int CHANGED_KEYGUARD = 204;
    public static final int CHANGED_MODE = 2;
    public static final int CHANGED_PARENT = 1;
    public static final int CHANGED_PIP_PARAMS = 402;
    public static final int CHANGED_ROTATION = 5;
    public static final int CHANGED_TASK_DESCRIPTION = 401;
    public static final int CHANGED_USER = 202;
    public static final int CHANGED_USER_PROFILES = 203;
    public static final int CHANGED_VISIBILITY = 7;
    public static final int CHANGED_WINDOWING_MODE = 6;
    public static final int CUSTOM_CHANGE_OFFSET = 1000;
    public static final Companion Companion = new Companion(null);
    public static final int DISPLAY_CONTAINER_OFFSET = 300;
    public static final int ROOT_CONTAINER_OFFSET = 200;
    public static final int TASK_CONTAINER_OFFSET = 400;
    private final List<Container> preUpdateContainers;
    private final Map<Container, SavedContainerState> snapshots;

    /* JADX WARN: Multi-variable type inference failed */
    public HierarchySnapshot(List<? extends Container> list) {
        this.snapshots = new LinkedHashMap();
        this.preUpdateContainers = list;
        for (Container container : list) {
            this.snapshots.put(container, new SavedContainerState(container));
        }
    }

    private final boolean areInterestingChangesToChildren(HierarchyChangeFlags hierarchyChangeFlags) {
        return hierarchyChangeFlags.cardinality() >= 1 && !hierarchyChangeFlags.get(3);
    }

    public final List<Container> getChangedAncestors(Container container) {
        ArrayList arrayList = new ArrayList();
        for (Container parent = container.getParent(); parent != null; parent = parent.getParent()) {
            if (areInterestingChangesToChildren(getChanges(parent))) {
                arrayList.add(parent);
            }
        }
        return arrayList;
    }

    public final HierarchyChangeFlags getChanges(Container container) {
        HierarchyChangeFlags hierarchyChangeFlags = new HierarchyChangeFlags(new int[0]);
        if (this.snapshots.containsKey(container)) {
            ((SavedContainerState) MapsKt__MapsKt.getValue(this.snapshots, container)).diff(container, hierarchyChangeFlags);
        }
        return hierarchyChangeFlags;
    }

    public final List<Container> getPreUpdateContainers() {
        return this.preUpdateContainers;
    }

    public final Map<Container, SavedContainerState> getSnapshots() {
        return this.snapshots;
    }

    public final boolean hasChanges(Container container) {
        return !getChanges(container).isEmpty();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public HierarchySnapshot() {
        this.snapshots = new LinkedHashMap();
        this.preUpdateContainers = CollectionsKt__CollectionsKt.emptyList();
    }
}
