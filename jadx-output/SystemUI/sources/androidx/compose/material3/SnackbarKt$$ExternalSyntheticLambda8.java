package androidx.compose.material3;

import androidx.compose.material3.SnackbarHostState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SnackbarKt$$ExternalSyntheticLambda8 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SnackbarData f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        SnackbarData snackbarData = this.f$0;
        switch (i) {
            case 0:
                ((SnackbarHostState.SnackbarDataImpl) snackbarData).performAction();
                break;
            default:
                ((SnackbarHostState.SnackbarDataImpl) snackbarData).dismiss();
                break;
        }
        return Unit.INSTANCE;
    }
}
