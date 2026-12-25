package com.android.compose.gesture;

import androidx.compose.ui.input.pointer.PointerInputChange;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class NestedDraggableNode$detectDrags$2$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ NestedDraggableNode f$0;
    public /* synthetic */ Ref$FloatRef f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        NestedDraggableNode nestedDraggableNode = this.f$0;
        Ref$FloatRef ref$FloatRef = this.f$1;
        PointerInputChange pointerInputChange = (PointerInputChange) obj;
        float fFloatValue = ((Float) obj2).floatValue();
        if (nestedDraggableNode.draggable.shouldStartDrag(pointerInputChange)) {
            pointerInputChange.consume();
            ref$FloatRef.element = fFloatValue;
        }
        return Unit.INSTANCE;
    }
}
