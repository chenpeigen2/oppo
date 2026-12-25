package androidx.compose.material3;

import androidx.compose.material3.internal.PredictiveBackState;
import androidx.compose.material3.internal.PredictiveBackStateImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SearchBarKt$$ExternalSyntheticLambda31 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((Function1) obj).invoke(Boolean.FALSE);
                return Unit.INSTANCE;
            default:
                return ((PredictiveBackStateImpl) ((PredictiveBackState) obj)).getValue();
        }
    }
}
