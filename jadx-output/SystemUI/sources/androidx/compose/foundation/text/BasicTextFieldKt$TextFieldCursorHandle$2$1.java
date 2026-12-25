package androidx.compose.foundation.text;

import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BasicTextFieldKt$TextFieldCursorHandle$2$1 implements PointerInputEventHandler {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TextFieldSelectionState $selectionState;

    public /* synthetic */ BasicTextFieldKt$TextFieldCursorHandle$2$1(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                Object objCursorHandleGestures = this.$selectionState.cursorHandleGestures(pointerInputScope, continuation);
                if (objCursorHandleGestures != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 1:
                Object objSelectionHandleGestures = this.$selectionState.selectionHandleGestures(pointerInputScope, true, continuation);
                if (objSelectionHandleGestures != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                Object objSelectionHandleGestures2 = this.$selectionState.selectionHandleGestures(pointerInputScope, false, continuation);
                if (objSelectionHandleGestures2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
