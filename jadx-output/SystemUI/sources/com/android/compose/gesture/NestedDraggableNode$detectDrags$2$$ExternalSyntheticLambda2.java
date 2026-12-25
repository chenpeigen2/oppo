package com.android.compose.gesture;

import androidx.compose.ui.input.pointer.PointerEventKt;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.util.VelocityTracker;
import com.android.compose.gesture.NestedDraggable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class NestedDraggableNode$detectDrags$2$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ NestedDraggableNode f$0;
    public /* synthetic */ NestedDraggable.Controller f$1;
    public /* synthetic */ VelocityTracker f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        NestedDraggableNode nestedDraggableNode = this.f$0;
        PointerInputChange pointerInputChange = (PointerInputChange) obj;
        NestedDraggableNode.access$onDrag(nestedDraggableNode, this.f$1, pointerInputChange, nestedDraggableNode.m4947toFloatk4lQ0M$1(PointerEventKt.positionChange(pointerInputChange)), this.f$2);
        pointerInputChange.consume();
        return Unit.INSTANCE;
    }
}
