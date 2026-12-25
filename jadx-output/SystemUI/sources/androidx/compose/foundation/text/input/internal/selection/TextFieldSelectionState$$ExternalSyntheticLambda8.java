package androidx.compose.foundation.text.input.internal.selection;

import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.selection.SelectionHandlesKt;
import androidx.compose.ui.geometry.Offset;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$LongRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextFieldSelectionState$$ExternalSyntheticLambda8 implements Function1 {
    public /* synthetic */ Ref$LongRef f$0;
    public /* synthetic */ TextFieldSelectionState f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ Handle f$3;
    public /* synthetic */ Ref$LongRef f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Ref$LongRef ref$LongRef = this.f$0;
        TextFieldSelectionState textFieldSelectionState = this.f$1;
        boolean z = this.f$2;
        Handle handle = this.f$3;
        Ref$LongRef ref$LongRef2 = this.f$4;
        long jM976getAdjustedCoordinatesk4lQ0M = SelectionHandlesKt.m976getAdjustedCoordinatesk4lQ0M(textFieldSelectionState.m910getHandlePositiontuRUvjQ(z));
        ref$LongRef.element = jM976getAdjustedCoordinatesk4lQ0M;
        textFieldSelectionState.m912updateHandleDraggingUv8p0NA(handle, jM976getAdjustedCoordinatesk4lQ0M);
        ref$LongRef2.element = Offset.Companion.m2843getZeroF1C5BW0();
        textFieldSelectionState.previousRawDragOffset = -1;
        return Unit.INSTANCE;
    }
}
