package com.android.wm.shell.hierarchy.updates;

import android.window.WindowContainerToken;
import com.android.wm.shell.hierarchy.containers.Container;
import com.android.wm.shell.hierarchy.modes.Mode;
import com.android.wm.shell.hierarchy.properties.ContainerProperties;
import com.android.wm.shell.hierarchy.utils.HierarchyUtils;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SavedContainerState {
    private final List<Container> children;
    private final Mode mode;
    private final Container modeContainer;
    private final WindowContainerToken parentToken;
    private final ContainerProperties props;

    public SavedContainerState(Container container) {
        Container modeContainer = HierarchyUtils.Companion.getModeContainer(container);
        this.modeContainer = modeContainer;
        this.mode = modeContainer != null ? modeContainer.getMode() : null;
        this.props = container.getProps().copy();
        Container parent = container.getParent();
        this.parentToken = parent != null ? parent.getToken() : null;
        this.children = CollectionsKt___CollectionsKt.toList(container.getChildren());
    }

    public final void diff(Container container, HierarchyChangeFlags hierarchyChangeFlags) {
        this.props.diff(container.getProps(), hierarchyChangeFlags);
        hierarchyChangeFlags.compareAndSet(this.mode, HierarchyUtils.Companion.getMode(container), 2);
        WindowContainerToken windowContainerToken = this.parentToken;
        Container parent = container.getParent();
        hierarchyChangeFlags.compareAndSet(windowContainerToken, parent != null ? parent.getToken() : null, 1);
        hierarchyChangeFlags.compareAndSet(this.children, container.getChildren(), 3);
    }

    public final List<Container> getChildren() {
        return this.children;
    }

    public final Mode getMode() {
        return this.mode;
    }

    public final Container getModeContainer() {
        return this.modeContainer;
    }

    public final WindowContainerToken getParentToken() {
        return this.parentToken;
    }

    public final ContainerProperties getProps() {
        return this.props;
    }
}
