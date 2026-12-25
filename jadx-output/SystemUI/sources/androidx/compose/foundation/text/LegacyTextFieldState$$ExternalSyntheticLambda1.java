package androidx.compose.foundation.text;

import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.TextFieldValue;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LegacyTextFieldState$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LegacyTextFieldState f$0;

    public /* synthetic */ LegacyTextFieldState$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        LegacyTextFieldState legacyTextFieldState = this.f$0;
        switch (i) {
            case 0:
                return LegacyTextFieldState.$r8$lambda$MUEZJzDFhkYNx9WH_GtAMVgslWs(legacyTextFieldState, (TextFieldValue) obj);
            case 1:
                return LegacyTextFieldState.$r8$lambda$xnr1GkOwf8I_kdDtkhdgECWC4TQ(legacyTextFieldState, (ImeAction) obj);
            default:
                return Boolean.valueOf(LegacyTextFieldState.$r8$lambda$wB1FRRdhjdtE_Wi9w6lApyH2Xtk(legacyTextFieldState, (ImeAction) obj));
        }
    }
}
