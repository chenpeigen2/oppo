package androidx.compose.foundation.text.selection;

import androidx.compose.ui.input.pointer.PointerInputChange;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SelectionGesturesKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ MouseSelectionObserver f$0;
    public /* synthetic */ SelectionAdjustment f$1;
    public /* synthetic */ Ref$BooleanRef f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MouseSelectionObserver mouseSelectionObserver = this.f$0;
        SelectionAdjustment selectionAdjustment = this.f$1;
        Ref$BooleanRef ref$BooleanRef = this.f$2;
        PointerInputChange pointerInputChange = (PointerInputChange) obj;
        if (mouseSelectionObserver.mo914onDrag3MmeM6k(pointerInputChange.m3776getPositionF1C5BW0(), selectionAdjustment)) {
            pointerInputChange.consume();
            ref$BooleanRef.element = true;
        }
        return Unit.INSTANCE;
    }
}
