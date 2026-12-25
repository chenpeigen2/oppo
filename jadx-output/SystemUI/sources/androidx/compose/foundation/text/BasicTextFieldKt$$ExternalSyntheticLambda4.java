package androidx.compose.foundation.text;

import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BasicTextFieldKt$$ExternalSyntheticLambda4 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TextFieldSelectionState f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        TextFieldSelectionState textFieldSelectionState = this.f$0;
        switch (i) {
            case 0:
                return textFieldSelectionState.getSelectionHandleState$foundation(true, false);
            case 1:
                return Boolean.valueOf(textFieldSelectionState.getCursorHandleState$foundation(false).getVisible());
            default:
                return textFieldSelectionState.getSelectionHandleState$foundation(false, false);
        }
    }
}
