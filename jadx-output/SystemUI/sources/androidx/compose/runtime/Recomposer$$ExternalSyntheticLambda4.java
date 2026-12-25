package androidx.compose.runtime;

import androidx.collection.MutableScatterSet;
import androidx.compose.runtime.Recomposer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class Recomposer$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ Recomposer$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                ControlledComposition controlledComposition = (ControlledComposition) this.f$0;
                MutableScatterSet mutableScatterSet = (MutableScatterSet) this.f$1;
                Recomposer.Companion companion = Recomposer.Companion;
                controlledComposition.recordWriteOf(obj);
                if (mutableScatterSet != null) {
                    mutableScatterSet.add(obj);
                }
                return Unit.INSTANCE;
            default:
                return Recomposer.$r8$lambda$jmcZyV8LtsSic2EMN7b9F59xiVM((Recomposer) this.f$0, (Throwable) this.f$1, (Throwable) obj);
        }
    }
}
