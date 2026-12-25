package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.DragEvent;
import androidx.compose.ui.geometry.Offset;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class DraggableNode$drag$2$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ DragScope f$0;
    public /* synthetic */ DraggableNode f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        DragScope dragScope = this.f$0;
        DraggableNode draggableNode = this.f$1;
        dragScope.dragBy(DraggableKt.m290toFloat3MmeM6k(Offset.m2836timestuRUvjQ(draggableNode.reverseDirection ? -1.0f : 1.0f, ((DragEvent.DragDelta) obj).m267getDeltaF1C5BW0()), draggableNode.orientation));
        return Unit.INSTANCE;
    }
}
