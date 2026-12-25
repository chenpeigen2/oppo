package androidx.compose.material3;

import androidx.compose.foundation.text.input.KeyboardActionHandler;
import androidx.compose.foundation.text.input.TextFieldState;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SearchBarDefaults$$ExternalSyntheticLambda7 implements KeyboardActionHandler {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ TextFieldState f$1;

    @Override // androidx.compose.foundation.text.input.KeyboardActionHandler
    public final void onKeyboardAction(Function0 function0) {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.invoke(this.f$1.getText().toString());
                break;
            default:
                this.f$0.invoke(this.f$1.getText().toString());
                break;
        }
    }
}
