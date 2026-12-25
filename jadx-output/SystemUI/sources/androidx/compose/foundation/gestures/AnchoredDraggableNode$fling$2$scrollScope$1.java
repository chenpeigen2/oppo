package androidx.compose.foundation.gestures;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AnchoredDraggableNode$fling$2$scrollScope$1 implements ScrollScope {
    public /* synthetic */ AnchoredDraggableState$anchoredDragScope$1 $$this$anchoredDrag;
    public /* synthetic */ AnchoredDraggableNode this$0;

    @Override // androidx.compose.foundation.gestures.ScrollScope
    public final float scrollBy(float f) {
        AnchoredDraggableNode anchoredDraggableNode = this.this$0;
        float fNewOffsetForDelta$foundation = anchoredDraggableNode.state.newOffsetForDelta$foundation(f);
        float offset = fNewOffsetForDelta$foundation - anchoredDraggableNode.state.getOffset();
        this.$$this$anchoredDrag.dragTo(fNewOffsetForDelta$foundation, 0.0f);
        return offset;
    }
}
