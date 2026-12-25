package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.DragEvent;
import androidx.compose.ui.geometry.Offset;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class Draggable2DNode$drag$2$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Drag2DScope f$0;
    public /* synthetic */ Draggable2DNode f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Drag2DScope drag2DScope = this.f$0;
        Draggable2DNode draggable2DNode = this.f$1;
        long jM267getDeltaF1C5BW0 = ((DragEvent.DragDelta) obj).m267getDeltaF1C5BW0();
        if (draggable2DNode.reverseDirection) {
            jM267getDeltaF1C5BW0 ^= -9223372034707292160L;
        }
        ((DefaultDraggable2DState$drag2DScope$1) drag2DScope).this$0.getOnDelta().invoke(Offset.m2828boximpl(jM267getDeltaF1C5BW0));
        return Unit.INSTANCE;
    }
}
