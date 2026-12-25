package androidx.compose.ui.draganddrop;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.node.LayoutAwareModifierNode;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface DragAndDropTargetModifierNode extends LayoutAwareModifierNode {
    @Override // androidx.compose.ui.node.LayoutAwareModifierNode, androidx.compose.ui.node.MeasuredSizeAwareModifierNode, androidx.compose.ui.node.DelegatableNode
    /* synthetic */ Modifier.Node getNode();

    @Override // androidx.compose.ui.node.LayoutAwareModifierNode
    /* bridge */ /* synthetic */ default void onPlaced(LayoutCoordinates layoutCoordinates) {
        super.onPlaced(layoutCoordinates);
    }
}
