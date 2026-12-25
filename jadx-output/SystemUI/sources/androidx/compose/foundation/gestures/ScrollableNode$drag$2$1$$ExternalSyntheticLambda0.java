package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.DragEvent;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ScrollableNode$drag$2$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ ScrollingLogic$nestedScrollScope$1 f$0;
    public /* synthetic */ ScrollingLogic f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        DragEvent.DragDelta dragDelta = (DragEvent.DragDelta) obj;
        this.f$0.m328scrollByWithOverscrollOzD1aCk(NestedScrollSource.Companion.m3729getUserInputWNlRxjI(), Offset.m2836timestuRUvjQ(dragDelta.isIndirectPointerEvent ? -1.0f : 1.0f, this.f$1.m323singleAxisOffsetMKHz9U(dragDelta.m267getDeltaF1C5BW0())));
        return Unit.INSTANCE;
    }
}
