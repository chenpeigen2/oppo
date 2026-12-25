package com.android.wm.shell.hierarchy;

import android.window.WindowContainerToken;
import com.android.wm.shell.hierarchy.containers.Container;
import com.android.wm.shell.hierarchy.properties.RootContainerProperties;
import com.android.wm.shell.hierarchy.updates.HierarchyUpdateRequester;
import com.android.wm.shell.hierarchy.utils.HierarchyUtils;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ContainerHierarchy {
    private Container root = new Container(WindowContainerToken.createProxy(":root"), new RootContainerProperties(), null, 4, null);
    private HierarchyUpdateRequester update = new NoOpUpdateRequester();

    public final Container getContainer(WindowContainerToken windowContainerToken) {
        return HierarchyUtils.Companion.getContainer(this.root, windowContainerToken);
    }

    public final Container getDisplay(int i) {
        return HierarchyUtils.Companion.getDisplay(this.root, i);
    }

    public final Container getRoot() {
        return this.root;
    }

    public final Container getTask(int i) {
        return HierarchyUtils.Companion.getTask(this.root, i);
    }

    public final Container getTaskDisplayArea(int i) {
        return HierarchyUtils.Companion.getTaskDisplayArea(this.root, i);
    }

    public final HierarchyUpdateRequester getUpdate() {
        return this.update;
    }

    public final void setRoot(Container container) {
        this.root = container;
    }

    public final void setUpdate(HierarchyUpdateRequester hierarchyUpdateRequester) {
        this.update = hierarchyUpdateRequester;
    }

    public final List<Container> toContainerList() {
        return HierarchyUtils.Companion.toContainersList(this.root);
    }
}
