package androidx.compose.foundation.gestures;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TransformableNode$onPointerEvent$2 implements PointerInputEventHandler {
    public /* synthetic */ ScrollConfig $scrollConfig;
    public /* synthetic */ TransformableNode this$0;

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        Object objAwaitPointerEventScope = pointerInputScope.awaitPointerEventScope(new TransformableKt$detectNonTouchGestures$2(continuation.getContext(), this.$scrollConfig, this.this$0.channel, null), continuation);
        if (objAwaitPointerEventScope != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            objAwaitPointerEventScope = Unit.INSTANCE;
        }
        return objAwaitPointerEventScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitPointerEventScope : Unit.INSTANCE;
    }
}
