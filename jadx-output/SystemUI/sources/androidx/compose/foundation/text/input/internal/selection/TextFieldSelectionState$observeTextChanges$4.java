package androidx.compose.foundation.text.input.internal.selection;

import androidx.compose.ui.geometry.Rect;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextFieldSelectionState$observeTextChanges$4 implements FlowCollector {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TextFieldSelectionState this$0;

    public /* synthetic */ TextFieldSelectionState$observeTextChanges$4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                TextFieldSelectionState textFieldSelectionState = this.this$0;
                textFieldSelectionState.setShowCursorHandle(false);
                textFieldSelectionState.updateTextToolbarState(TextToolbarState.None);
                break;
            default:
                Rect rect = (Rect) obj;
                TextFieldSelectionState textFieldSelectionState2 = this.this$0;
                if (rect == null) {
                    textFieldSelectionState2.hideTextToolbar();
                    break;
                } else {
                    Unit unitAccess$showTextToolbar = TextFieldSelectionState.access$showTextToolbar(textFieldSelectionState2);
                    if (unitAccess$showTextToolbar != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        break;
                    }
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
