package androidx.compose.ui.draganddrop;

import androidx.compose.ui.geometry.Size;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AndroidDragAndDropManager$requestDragAndDropTransfer$dragAndDropSourceScope$1 implements DragAndDropStartTransferScope {
    public /* synthetic */ Ref$BooleanRef $isTransferStarted;
    public /* synthetic */ AndroidDragAndDropManager this$0;

    @Override // androidx.compose.ui.draganddrop.DragAndDropStartTransferScope
    /* renamed from: startDragAndDropTransfer-12SF9DM, reason: not valid java name */
    public final boolean mo2723startDragAndDropTransfer12SF9DM(DragAndDropTransferData dragAndDropTransferData, long j, Function1 function1) {
        Ref$BooleanRef ref$BooleanRef = this.$isTransferStarted;
        boolean zBooleanValue = ((Boolean) this.this$0.startDrag.invoke(dragAndDropTransferData, Size.m2871boximpl(j), function1)).booleanValue();
        ref$BooleanRef.element = zBooleanValue;
        return zBooleanValue;
    }
}
