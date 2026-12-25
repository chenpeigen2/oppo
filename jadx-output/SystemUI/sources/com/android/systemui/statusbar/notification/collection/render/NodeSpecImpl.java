package com.android.systemui.statusbar.notification.collection.render;

import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NodeSpecImpl implements NodeSpec {
    private final List<NodeSpec> children = new ArrayList();
    private final NodeController controller;
    public boolean keepGone;
    private final NodeSpec parent;

    public NodeSpecImpl(NodeSpec nodeSpec, NodeController nodeController) {
        this.parent = nodeSpec;
        this.controller = nodeController;
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeSpec
    public List<NodeSpec> getChildren() {
        return this.children;
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeSpec
    public NodeController getController() {
        return this.controller;
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeSpec
    public boolean getKeepGone() {
        return this.keepGone;
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeSpec
    public NodeSpec getParent() {
        return this.parent;
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeSpec
    public void setKeepGone(boolean z) {
        this.keepGone = z;
    }
}
