package androidx.compose.material3;

import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.focus.FocusStateImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SearchBarDefaults$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function1 f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Function1 function1 = this.f$0;
        FocusState focusState = (FocusState) obj;
        switch (i) {
            case 0:
                if (((FocusStateImpl) focusState).isFocused()) {
                    function1.invoke(Boolean.TRUE);
                }
                break;
            default:
                if (((FocusStateImpl) focusState).isFocused()) {
                    function1.invoke(Boolean.TRUE);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
