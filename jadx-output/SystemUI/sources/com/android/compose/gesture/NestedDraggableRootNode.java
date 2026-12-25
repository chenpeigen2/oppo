package com.android.compose.gesture;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.node.DelegatingNode;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class NestedDraggableRootNode extends DelegatingNode {
    private NestedDraggableNode delegateNode;

    public NestedDraggableRootNode(NestedDraggable nestedDraggable, Orientation orientation, OverscrollEffect overscrollEffect, boolean z, boolean z2) {
        this.delegateNode = z ? (NestedDraggableNode) delegate(new NestedDraggableNode(nestedDraggable, orientation, overscrollEffect, z2)) : null;
    }

    public final void update(NestedDraggable nestedDraggable, Orientation orientation, OverscrollEffect overscrollEffect, boolean z, boolean z2) {
        NestedDraggableNode nestedDraggableNode = this.delegateNode;
        if (!z) {
            if (nestedDraggableNode != null) {
                undelegate(nestedDraggableNode);
            }
            this.delegateNode = null;
        } else if (nestedDraggableNode == null) {
            this.delegateNode = (NestedDraggableNode) delegate(new NestedDraggableNode(nestedDraggable, orientation, overscrollEffect, z2));
        } else {
            nestedDraggableNode.update(nestedDraggable, orientation, overscrollEffect, z2);
        }
    }
}
