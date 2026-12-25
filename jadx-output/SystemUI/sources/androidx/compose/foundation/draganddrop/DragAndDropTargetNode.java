package androidx.compose.foundation.draganddrop;

import androidx.compose.ui.draganddrop.DragAndDropNodeKt;
import androidx.compose.ui.draganddrop.DragAndDropTarget;
import androidx.compose.ui.draganddrop.DragAndDropTargetModifierNode;
import androidx.compose.ui.node.DelegatingNode;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DragAndDropTargetNode extends DelegatingNode {
    private DragAndDropTargetModifierNode dragAndDropNode;
    private Function1 shouldStartDragAndDrop;
    private DragAndDropTarget target;

    public DragAndDropTargetNode(Function1 function1, DragAndDropTarget dragAndDropTarget) {
        this.shouldStartDragAndDrop = function1;
        this.target = dragAndDropTarget;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        DragAndDropTargetNode$$ExternalSyntheticLambda0 dragAndDropTargetNode$$ExternalSyntheticLambda0 = new DragAndDropTargetNode$$ExternalSyntheticLambda0();
        dragAndDropTargetNode$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.dragAndDropNode = (DragAndDropTargetModifierNode) delegate(DragAndDropNodeKt.DragAndDropTargetModifierNode(dragAndDropTargetNode$$ExternalSyntheticLambda0, this.target));
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        DragAndDropTargetModifierNode dragAndDropTargetModifierNode = this.dragAndDropNode;
        dragAndDropTargetModifierNode.getClass();
        undelegate(dragAndDropTargetModifierNode);
    }

    public final void update(Function1 function1, DragAndDropTarget dragAndDropTarget) {
        this.shouldStartDragAndDrop = function1;
        if (Intrinsics.areEqual(dragAndDropTarget, this.target)) {
            return;
        }
        DragAndDropTargetModifierNode dragAndDropTargetModifierNode = this.dragAndDropNode;
        if (dragAndDropTargetModifierNode != null) {
            undelegate(dragAndDropTargetModifierNode);
        }
        this.target = dragAndDropTarget;
        DragAndDropTargetNode$$ExternalSyntheticLambda0 dragAndDropTargetNode$$ExternalSyntheticLambda0 = new DragAndDropTargetNode$$ExternalSyntheticLambda0();
        dragAndDropTargetNode$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.dragAndDropNode = (DragAndDropTargetModifierNode) delegate(DragAndDropNodeKt.DragAndDropTargetModifierNode(dragAndDropTargetNode$$ExternalSyntheticLambda0, dragAndDropTarget));
    }
}
