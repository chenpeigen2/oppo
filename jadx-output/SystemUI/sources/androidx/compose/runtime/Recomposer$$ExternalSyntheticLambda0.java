package androidx.compose.runtime;

import androidx.compose.runtime.Recomposer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class Recomposer$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ Recomposer$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                Recomposer.Companion companion = Recomposer.Companion;
                ((ControlledComposition) obj2).recordReadOf(obj);
                return Unit.INSTANCE;
            default:
                return Recomposer.$r8$lambda$pPhCxr3Z23Vutd2UklWUunXH7fY((Recomposer) obj2, (Throwable) obj);
        }
    }
}
