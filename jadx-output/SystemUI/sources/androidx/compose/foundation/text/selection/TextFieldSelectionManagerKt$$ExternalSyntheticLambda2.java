package androidx.compose.foundation.text.selection;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextFieldSelectionManagerKt$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TextFieldSelectionManager f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        TextFieldSelectionManager textFieldSelectionManager = this.f$0;
        switch (i) {
            case 0:
                textFieldSelectionManager.cut$foundation();
                break;
            case 1:
                textFieldSelectionManager.copy$foundation(false);
                break;
            case 2:
                textFieldSelectionManager.paste$foundation();
                break;
            case 3:
                textFieldSelectionManager.selectAll$foundation();
                break;
            default:
                textFieldSelectionManager.autofill$foundation();
                break;
        }
        return Unit.INSTANCE;
    }
}
