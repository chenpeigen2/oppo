package com.android.compose.gesture;

import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.util.VelocityTracker;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class NestedDraggableNode$trackWheelScroll$1 implements PointerInputEventHandler {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NestedDraggableNode this$0;

    public /* synthetic */ NestedDraggableNode$trackWheelScroll$1(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                Object objAwaitEachGesture = ForEachGestureKt.awaitEachGesture(pointerInputScope, new NestedDraggableNode$trackWheelScroll$3(this.this$0, null), continuation);
                if (objAwaitEachGesture != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objAwaitEachGesture = Unit.INSTANCE;
                }
                if (objAwaitEachGesture != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 1:
                Object objAwaitEachGesture2 = ForEachGestureKt.awaitEachGesture(pointerInputScope, new NestedDraggableNode$detectDrags$2(this.this$0, new VelocityTracker(), null), continuation);
                if (objAwaitEachGesture2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objAwaitEachGesture2 = Unit.INSTANCE;
                }
                if (objAwaitEachGesture2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                Object objAwaitEachGesture3 = ForEachGestureKt.awaitEachGesture(pointerInputScope, new NestedDraggableNode$trackDownPosition$2(this.this$0, null), continuation);
                if (objAwaitEachGesture3 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objAwaitEachGesture3 = Unit.INSTANCE;
                }
                if (objAwaitEachGesture3 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
