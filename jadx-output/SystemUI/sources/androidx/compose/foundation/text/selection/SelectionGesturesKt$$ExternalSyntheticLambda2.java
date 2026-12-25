package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.TextDragObserver;
import androidx.compose.ui.input.pointer.PointerEventKt;
import androidx.compose.ui.input.pointer.PointerInputChange;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SelectionGesturesKt$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                PointerInputChange pointerInputChange = (PointerInputChange) obj;
                ((TextDragObserver) obj2).mo762onDragk4lQ0M(PointerEventKt.positionChange(pointerInputChange));
                pointerInputChange.consume();
                break;
            case 1:
                PointerInputChange pointerInputChange2 = (PointerInputChange) obj;
                ((TextDragObserver) obj2).mo762onDragk4lQ0M(PointerEventKt.positionChange(pointerInputChange2));
                pointerInputChange2.consume();
                break;
            default:
                PointerInputChange pointerInputChange3 = (PointerInputChange) obj;
                if (((MouseSelectionObserver) obj2).mo916onExtendDragk4lQ0M(pointerInputChange3.m3776getPositionF1C5BW0())) {
                    pointerInputChange3.consume();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
