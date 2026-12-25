package com.android.wm.shell.hierarchy.utils;

import android.window.WindowContainerToken;
import com.android.wm.shell.hierarchy.containers.Container;
import com.android.wm.shell.hierarchy.modes.Mode;
import com.android.wm.shell.hierarchy.properties.ContainerProperties;
import com.android.wm.shell.hierarchy.properties.DisplayAreaContainerProperties;
import com.android.wm.shell.hierarchy.properties.DisplayContainerProperties;
import com.android.wm.shell.hierarchy.properties.RootContainerProperties;
import com.android.wm.shell.hierarchy.properties.TaskContainerProperties;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class HierarchyUtils {
    public static final Companion Companion = new Companion(null);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        private final <T extends Container> void forEachContainer(Container container, Function1 function1, Function1 function12, List<T> list) {
            List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(container);
            for (int i = 0; i < listMutableListOf.size(); i++) {
                Container container2 = (Container) listMutableListOf.get(i);
                if (function12 == null || ((Boolean) function12.invoke(container2)).booleanValue()) {
                    function1.invoke(container2);
                    if (list != 0) {
                        list.add(container2);
                    }
                }
                listMutableListOf.addAll(container2.getChildren());
            }
        }

        public static /* synthetic */ void forEachContainer$default(Companion companion, Container container, Function1 function1, Function1 function12, List list, int i, Object obj) {
            if ((i & 4) != 0) {
                function12 = null;
            }
            if ((i & 8) != 0) {
                list = null;
            }
            companion.forEachContainer(container, function1, function12, list);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit getContainer$lambda$0(Container container) {
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean getContainer$lambda$1(WindowContainerToken windowContainerToken, Container container) {
            return Intrinsics.areEqual(container.getToken(), windowContainerToken);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit getDisplay$lambda$2(Container container) {
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean getDisplay$lambda$3(int i, Container container) {
            return container.isDisplay() && container.displayProps().getDisplayId() == i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit getTask$lambda$6(Container container) {
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean getTask$lambda$7(int i, Container container) {
            return container.isTask() && container.taskProps().getTaskId() == i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit getTaskDisplayArea$lambda$4(Container container) {
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean getTaskDisplayArea$lambda$5(int i, Container container) {
            if (!container.isDisplayArea()) {
                return false;
            }
            Container ancestorDisplay = HierarchyUtils.Companion.getAncestorDisplay(container);
            ancestorDisplay.getClass();
            return ancestorDisplay.displayProps().getDisplayId() == i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit toContainersList$lambda$8(Container container) {
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean toContainersList$lambda$9(Container container) {
            return true;
        }

        public final int findContainer(List<? extends Container> list, WindowContainerToken windowContainerToken) {
            Iterator<T> it = list.iterator();
            int i = 0;
            while (it.hasNext()) {
                int i2 = i + 1;
                if (Intrinsics.areEqual(((Container) it.next()).getToken(), windowContainerToken)) {
                    return i;
                }
                i = i2;
            }
            return -1;
        }

        public final Container getAncestorDisplay(Container container) {
            while (container != null) {
                if (container.isDisplay()) {
                    return container;
                }
                container = container.getParent();
            }
            return null;
        }

        public final Container getContainer(Container container, WindowContainerToken windowContainerToken) {
            ArrayList arrayList = new ArrayList();
            Function1 hierarchyUtils$Companion$$ExternalSyntheticLambda0 = new HierarchyUtils$Companion$$ExternalSyntheticLambda0(5);
            HierarchyUtils$Companion$$ExternalSyntheticLambda9 hierarchyUtils$Companion$$ExternalSyntheticLambda9 = new HierarchyUtils$Companion$$ExternalSyntheticLambda9();
            hierarchyUtils$Companion$$ExternalSyntheticLambda9.f$0 = windowContainerToken;
            VarHandle.storeStoreFence();
            forEachContainer(container, hierarchyUtils$Companion$$ExternalSyntheticLambda0, hierarchyUtils$Companion$$ExternalSyntheticLambda9, arrayList);
            return (Container) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
        }

        public final Container getDisplay(Container container, int i) {
            ArrayList arrayList = new ArrayList();
            Function1 hierarchyUtils$Companion$$ExternalSyntheticLambda0 = new HierarchyUtils$Companion$$ExternalSyntheticLambda0(4);
            HierarchyUtils$Companion$$ExternalSyntheticLambda1 hierarchyUtils$Companion$$ExternalSyntheticLambda1 = new HierarchyUtils$Companion$$ExternalSyntheticLambda1(2);
            hierarchyUtils$Companion$$ExternalSyntheticLambda1.f$0 = i;
            VarHandle.storeStoreFence();
            forEachContainer(container, hierarchyUtils$Companion$$ExternalSyntheticLambda0, hierarchyUtils$Companion$$ExternalSyntheticLambda1, arrayList);
            return (Container) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
        }

        public final Mode getMode(Container container) {
            while (container != null) {
                if (container.getMode() != null) {
                    return container.getMode();
                }
                container = container.getParent();
            }
            return null;
        }

        public final Container getModeContainer(Container container) {
            while (container != null) {
                if (container.getMode() != null) {
                    return container;
                }
                container = container.getParent();
            }
            return null;
        }

        public final List<Container> getRemovedDisplays(List<? extends Container> list, List<? extends Container> list2) {
            List listMinus = CollectionsKt___CollectionsKt.minus((Iterable) list, (Iterable) CollectionsKt___CollectionsKt.toSet(list2));
            ArrayList arrayList = new ArrayList();
            for (Object obj : listMinus) {
                if (((Container) obj).isDisplay()) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }

        public final Container getRoot(Container container) {
            while (true) {
                if ((container != null ? container.getParent() : null) == null) {
                    break;
                }
                container = container.getParent();
            }
            container.getClass();
            if (container.getProps() instanceof RootContainerProperties) {
                return container;
            }
            Path$$ExternalSyntheticBUOutline0.m("Expected root, but found a ".concat(container.getClass().getSimpleName()));
            return null;
        }

        public final Container getTask(Container container, int i) {
            ArrayList arrayList = new ArrayList();
            Function1 hierarchyUtils$Companion$$ExternalSyntheticLambda0 = new HierarchyUtils$Companion$$ExternalSyntheticLambda0(3);
            HierarchyUtils$Companion$$ExternalSyntheticLambda1 hierarchyUtils$Companion$$ExternalSyntheticLambda1 = new HierarchyUtils$Companion$$ExternalSyntheticLambda1(1);
            hierarchyUtils$Companion$$ExternalSyntheticLambda1.f$0 = i;
            VarHandle.storeStoreFence();
            forEachContainer(container, hierarchyUtils$Companion$$ExternalSyntheticLambda0, hierarchyUtils$Companion$$ExternalSyntheticLambda1, arrayList);
            return (Container) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
        }

        public final Container getTaskDisplayArea(Container container, int i) {
            ArrayList arrayList = new ArrayList();
            int i2 = 0;
            Function1 hierarchyUtils$Companion$$ExternalSyntheticLambda0 = new HierarchyUtils$Companion$$ExternalSyntheticLambda0(i2);
            HierarchyUtils$Companion$$ExternalSyntheticLambda1 hierarchyUtils$Companion$$ExternalSyntheticLambda1 = new HierarchyUtils$Companion$$ExternalSyntheticLambda1(i2);
            hierarchyUtils$Companion$$ExternalSyntheticLambda1.f$0 = i;
            VarHandle.storeStoreFence();
            forEachContainer(container, hierarchyUtils$Companion$$ExternalSyntheticLambda0, hierarchyUtils$Companion$$ExternalSyntheticLambda1, arrayList);
            return (Container) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
        }

        public final boolean hasTemporaryAnimatingContainers(Container container) {
            Iterator<Container> it = toContainersList(container).iterator();
            while (it.hasNext()) {
                if (it.next().isTemporaryAnimatingContainer()) {
                    return true;
                }
            }
            return false;
        }

        public final void removeAllTemporaryAnimatingContainers(Container container) {
            for (Container container2 : toContainersList(container)) {
                if (container2.isTemporaryAnimatingContainer()) {
                    container2.setParent(null);
                }
            }
        }

        public final Container resolveParentForContainer(Container container, Container container2, WindowContainerToken windowContainerToken, int i) {
            ContainerProperties props = container2.getProps();
            if (props instanceof RootContainerProperties) {
                return null;
            }
            return props instanceof DisplayContainerProperties ? container : props instanceof DisplayAreaContainerProperties ? getDisplay(container, i) : props instanceof TaskContainerProperties ? ((TaskContainerProperties) container2.getProps()).getTaskInfo().parentTaskId == -1 ? getTaskDisplayArea(container, ((TaskContainerProperties) container2.getProps()).getTaskInfo().displayId) : getTask(container, ((TaskContainerProperties) container2.getProps()).getTaskInfo().parentTaskId) : windowContainerToken != null ? getContainer(container, windowContainerToken) : i >= 0 ? getDisplay(container, i) : container2.getParent();
        }

        public final List<Container> toContainersList(Container container) {
            ArrayList arrayList = new ArrayList();
            forEachContainer(container, new HierarchyUtils$Companion$$ExternalSyntheticLambda0(1), new HierarchyUtils$Companion$$ExternalSyntheticLambda0(2), arrayList);
            return arrayList;
        }

        private Companion() {
        }

        public final Container getContainer(List<? extends Container> list, WindowContainerToken windowContainerToken) {
            for (Container container : list) {
                if (Intrinsics.areEqual(container.getToken(), windowContainerToken)) {
                    return container;
                }
            }
            return null;
        }
    }
}
