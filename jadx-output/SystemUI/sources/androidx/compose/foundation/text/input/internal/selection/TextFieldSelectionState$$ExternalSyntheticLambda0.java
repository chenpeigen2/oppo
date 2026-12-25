package androidx.compose.foundation.text.input.internal.selection;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextFieldSelectionState$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TextFieldSelectionState f$0;

    public /* synthetic */ TextFieldSelectionState$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        TextFieldSelectionState textFieldSelectionState = this.f$0;
        switch (i) {
            case 0:
                return textFieldSelectionState.getDerivedVisibleContentBounds$foundation();
            case 1:
                return TextFieldSelectionState.$r8$lambda$jxSVhbxSqwojClui0XKiWfYB4p4(textFieldSelectionState);
            case 2:
                return textFieldSelectionState.textFieldState.getVisualText();
            default:
                textFieldSelectionState.clearHandleDragging();
                return Unit.INSTANCE;
        }
    }
}
