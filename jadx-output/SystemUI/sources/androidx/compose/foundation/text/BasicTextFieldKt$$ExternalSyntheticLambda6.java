package androidx.compose.foundation.text;

import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BasicTextFieldKt$$ExternalSyntheticLambda6 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TextFieldSelectionState f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ BasicTextFieldKt$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                TextFieldSelectionState textFieldSelectionState = this.f$0;
                int i = this.f$1;
                ((Integer) obj2).intValue();
                BasicTextFieldKt.TextFieldSelectionHandles(textFieldSelectionState, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            default:
                TextFieldSelectionState textFieldSelectionState2 = this.f$0;
                int i2 = this.f$1;
                ((Integer) obj2).intValue();
                BasicTextFieldKt.TextFieldCursorHandle(textFieldSelectionState2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
