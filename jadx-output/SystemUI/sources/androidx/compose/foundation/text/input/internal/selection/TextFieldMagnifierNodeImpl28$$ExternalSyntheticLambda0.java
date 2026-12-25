package androidx.compose.foundation.text.input.internal.selection;

import androidx.compose.ui.unit.DpSize;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextFieldMagnifierNodeImpl28$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TextFieldMagnifierNodeImpl28 f$0;

    public /* synthetic */ TextFieldMagnifierNodeImpl28$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        TextFieldMagnifierNodeImpl28 textFieldMagnifierNodeImpl28 = this.f$0;
        switch (i) {
            case 0:
                return TextFieldMagnifierNodeImpl28.$r8$lambda$nm_dMJ317SA2Bc4idaZbrPGQ6As(textFieldMagnifierNodeImpl28);
            default:
                return TextFieldMagnifierNodeImpl28.$r8$lambda$b_CMnvzVCheFi_URcImLMqE_kqE(textFieldMagnifierNodeImpl28, (DpSize) obj);
        }
    }
}
