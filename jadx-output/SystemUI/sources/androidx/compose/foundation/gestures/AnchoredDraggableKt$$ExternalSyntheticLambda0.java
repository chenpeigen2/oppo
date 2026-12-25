package androidx.compose.foundation.gestures;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AnchoredDraggableKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ AnchoredDraggableState$anchoredDragScope$1 f$0;
    public /* synthetic */ Ref$FloatRef f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        AnchoredDraggableState$anchoredDragScope$1 anchoredDraggableState$anchoredDragScope$1 = this.f$0;
        Ref$FloatRef ref$FloatRef = this.f$1;
        float fFloatValue = ((Float) obj).floatValue();
        anchoredDraggableState$anchoredDragScope$1.dragTo(fFloatValue, ((Float) obj2).floatValue());
        ref$FloatRef.element = fFloatValue;
        return Unit.INSTANCE;
    }
}
