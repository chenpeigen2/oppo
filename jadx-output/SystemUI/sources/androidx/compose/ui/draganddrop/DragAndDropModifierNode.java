package androidx.compose.ui.draganddrop;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.DelegatableNode;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface DragAndDropModifierNode extends DelegatableNode, DragAndDropTarget {
    boolean acceptDragAndDropTransfer(DragAndDropEvent dragAndDropEvent);

    @Deprecated
    /* renamed from: drag-12SF9DM, reason: not valid java name */
    void mo2724drag12SF9DM(DragAndDropTransferData dragAndDropTransferData, long j, Function1 function1);

    @Override // androidx.compose.ui.node.DelegatableNode
    /* synthetic */ Modifier.Node getNode();

    @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
    /* bridge */ /* synthetic */ default void onChanged(DragAndDropEvent dragAndDropEvent) {
        super.onChanged(dragAndDropEvent);
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
    /* synthetic */ boolean onDrop(DragAndDropEvent dragAndDropEvent);

    @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
    /* bridge */ /* synthetic */ default void onEnded(DragAndDropEvent dragAndDropEvent) {
        super.onEnded(dragAndDropEvent);
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
    /* bridge */ /* synthetic */ default void onEntered(DragAndDropEvent dragAndDropEvent) {
        super.onEntered(dragAndDropEvent);
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
    /* bridge */ /* synthetic */ default void onExited(DragAndDropEvent dragAndDropEvent) {
        super.onExited(dragAndDropEvent);
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
    /* bridge */ /* synthetic */ default void onMoved(DragAndDropEvent dragAndDropEvent) {
        super.onMoved(dragAndDropEvent);
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
    /* bridge */ /* synthetic */ default void onStarted(DragAndDropEvent dragAndDropEvent) {
        super.onStarted(dragAndDropEvent);
    }
}
