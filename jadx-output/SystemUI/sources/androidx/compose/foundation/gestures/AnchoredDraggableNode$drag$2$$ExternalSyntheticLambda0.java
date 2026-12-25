package androidx.compose.foundation.gestures;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.DragEvent;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AnchoredDraggableNode$drag$2$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AnchoredDraggableNode f$0;
    public /* synthetic */ AnchoredDraggableState$anchoredDragScope$1 f$1;

    public /* synthetic */ AnchoredDraggableNode$drag$2$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Failed to inline method: androidx.compose.foundation.gestures.AnchoredDraggableNode.access$toFloat-k-4lQ0M(androidx.compose.foundation.gestures.AnchoredDraggableNode, long):float */
    /* JADX WARN: Not passed register '(r0v3 androidx.compose.foundation.gestures.AnchoredDraggableNode)' in method call: androidx.compose.foundation.gestures.AnchoredDraggableNode.access$toFloat-k-4lQ0M(androidx.compose.foundation.gestures.AnchoredDraggableNode, long):float */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                AnchoredDraggableNode anchoredDraggableNode = this.f$0;
                AnchoredDraggableState$anchoredDragScope$1 anchoredDraggableState$anchoredDragScope$1 = this.f$1;
                float fM244access$toFloatk4lQ0M = AnchoredDraggableNode.m244access$toFloatk4lQ0M(anchoredDraggableNode, Offset.m2836timestuRUvjQ(anchoredDraggableNode.isReverseDirection$1() ? -1.0f : 1.0f, ((DragEvent.DragDelta) obj).m267getDeltaF1C5BW0()));
                if (anchoredDraggableNode.overscrollEffect == null) {
                    anchoredDraggableState$anchoredDragScope$1.dragTo(anchoredDraggableNode.state.newOffsetForDelta$foundation(fM244access$toFloatk4lQ0M), 0.0f);
                } else {
                    OverscrollEffect overscrollEffect = anchoredDraggableNode.overscrollEffect;
                    overscrollEffect.getClass();
                    long jM245access$toOffsettuRUvjQ = AnchoredDraggableNode.m245access$toOffsettuRUvjQ(anchoredDraggableNode, fM244access$toFloatk4lQ0M);
                    int iM3729getUserInputWNlRxjI = NestedScrollSource.Companion.m3729getUserInputWNlRxjI();
                    AnchoredDraggableNode$drag$2$$ExternalSyntheticLambda0 anchoredDraggableNode$drag$2$$ExternalSyntheticLambda0 = new AnchoredDraggableNode$drag$2$$ExternalSyntheticLambda0(1);
                    anchoredDraggableNode$drag$2$$ExternalSyntheticLambda0.f$0 = anchoredDraggableNode;
                    anchoredDraggableNode$drag$2$$ExternalSyntheticLambda0.f$1 = anchoredDraggableState$anchoredDragScope$1;
                    VarHandle.storeStoreFence();
                    Offset.m2828boximpl(overscrollEffect.mo123applyToScrollRhakbz0(jM245access$toOffsettuRUvjQ, iM3729getUserInputWNlRxjI, anchoredDraggableNode$drag$2$$ExternalSyntheticLambda0));
                }
                return Unit.INSTANCE;
            default:
                AnchoredDraggableNode anchoredDraggableNode2 = this.f$0;
                AnchoredDraggableState$anchoredDragScope$1 anchoredDraggableState$anchoredDragScope$12 = this.f$1;
                AnchoredDraggableState anchoredDraggableState = anchoredDraggableNode2.state;
                long j = ((Offset) obj).packedValue;
                float fNewOffsetForDelta$foundation = anchoredDraggableState.newOffsetForDelta$foundation(Float.intBitsToFloat((int) (anchoredDraggableNode2.orientation == Orientation.Vertical ? j & 4294967295L : j >> 32)));
                long jM245access$toOffsettuRUvjQ2 = AnchoredDraggableNode.m245access$toOffsettuRUvjQ(anchoredDraggableNode2, fNewOffsetForDelta$foundation - anchoredDraggableNode2.state.requireOffset());
                anchoredDraggableState$anchoredDragScope$12.dragTo(fNewOffsetForDelta$foundation, 0.0f);
                return Offset.m2828boximpl(jM245access$toOffsettuRUvjQ2);
        }
    }
}
