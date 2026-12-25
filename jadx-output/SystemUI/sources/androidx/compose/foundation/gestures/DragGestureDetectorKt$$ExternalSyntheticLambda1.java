package androidx.compose.foundation.gestures;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerEventKt;
import androidx.compose.ui.input.pointer.PointerInputChange;
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class DragGestureDetectorKt$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Function function = this.f$0;
        switch (i) {
            case 0:
                ((Function0) function).invoke();
                break;
            case 1:
                PointerInputChange pointerInputChange = (PointerInputChange) obj;
                ((Function2) function).invoke(pointerInputChange, Offset.m2828boximpl(PointerEventKt.positionChange(pointerInputChange)));
                pointerInputChange.consume();
                break;
            case 2:
                PointerInputChange pointerInputChange2 = (PointerInputChange) obj;
                ((Function2) function).invoke(pointerInputChange2, Float.valueOf(Float.intBitsToFloat((int) (PointerEventKt.positionChange(pointerInputChange2) >> 32))));
                pointerInputChange2.consume();
                break;
            default:
                PointerInputChange pointerInputChange3 = (PointerInputChange) obj;
                ((Function2) function).invoke(pointerInputChange3, Float.valueOf(Float.intBitsToFloat((int) (PointerEventKt.positionChange(pointerInputChange3) & 4294967295L))));
                pointerInputChange3.consume();
                break;
        }
        return Unit.INSTANCE;
    }
}
