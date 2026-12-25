package androidx.compose.material3;

import androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDragScope$1;
import androidx.compose.foundation.gestures.ScrollScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SheetState$anchoredDrag$2$scrollScope$1 implements ScrollScope {
    public /* synthetic */ AnchoredDraggableState$anchoredDragScope$1 $$this$anchoredDrag;
    public /* synthetic */ SheetState this$0;

    @Override // androidx.compose.foundation.gestures.ScrollScope
    public final float scrollBy(float f) {
        SheetState sheetState = this.this$0;
        float fNewOffsetForDelta$material3 = sheetState.newOffsetForDelta$material3(f);
        float offset$material3 = fNewOffsetForDelta$material3 - sheetState.getOffset$material3();
        this.$$this$anchoredDrag.dragTo(fNewOffsetForDelta$material3, 0.0f);
        return offset$material3;
    }
}
