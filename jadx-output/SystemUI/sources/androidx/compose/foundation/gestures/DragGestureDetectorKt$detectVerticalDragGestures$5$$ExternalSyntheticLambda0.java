package androidx.compose.foundation.gestures;

import androidx.compose.ui.input.pointer.PointerInputChange;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class DragGestureDetectorKt$detectVerticalDragGestures$5$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Ref$FloatRef f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Ref$FloatRef ref$FloatRef = this.f$0;
        PointerInputChange pointerInputChange = (PointerInputChange) obj;
        float fFloatValue = ((Float) obj2).floatValue();
        switch (i) {
            case 0:
                pointerInputChange.consume();
                ref$FloatRef.element = fFloatValue;
                break;
            default:
                pointerInputChange.consume();
                ref$FloatRef.element = fFloatValue;
                break;
        }
        return Unit.INSTANCE;
    }
}
