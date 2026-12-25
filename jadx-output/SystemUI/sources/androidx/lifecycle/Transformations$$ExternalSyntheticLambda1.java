package androidx.lifecycle;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class Transformations$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediatorLiveData f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ Transformations$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.setValue(((Function1) this.f$1).invoke(obj));
                break;
            default:
                MediatorLiveData mediatorLiveData = this.f$0;
                Ref$BooleanRef ref$BooleanRef = (Ref$BooleanRef) this.f$1;
                Object value = mediatorLiveData.getValue();
                if (ref$BooleanRef.element || ((value == null && obj != null) || (value != null && !value.equals(obj)))) {
                    ref$BooleanRef.element = false;
                    mediatorLiveData.setValue(obj);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
