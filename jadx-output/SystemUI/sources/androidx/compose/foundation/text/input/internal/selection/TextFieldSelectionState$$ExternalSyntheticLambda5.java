package androidx.compose.foundation.text.input.internal.selection;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$LongRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextFieldSelectionState$$ExternalSyntheticLambda5 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Ref$LongRef f$0;
    public /* synthetic */ Ref$LongRef f$1;
    public /* synthetic */ TextFieldSelectionState f$2;

    public /* synthetic */ TextFieldSelectionState$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                TextFieldSelectionState.detectCursorHandleDragGestures$onDragStop(this.f$2, this.f$0, this.f$1);
                break;
            case 1:
                TextFieldSelectionState.detectSelectionHandleDragGestures$onDragStop(this.f$2, this.f$0, this.f$1);
                break;
            case 2:
                TextFieldSelectionState.detectCursorHandleDragGestures$onDragStop(this.f$2, this.f$0, this.f$1);
                break;
            default:
                TextFieldSelectionState.detectSelectionHandleDragGestures$onDragStop(this.f$2, this.f$0, this.f$1);
                break;
        }
        return Unit.INSTANCE;
    }
}
