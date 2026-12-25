package kotlinx.coroutines.channels;

import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.selects.SelectInstance;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class BufferedChannel$$ExternalSyntheticLambda2 implements Function3 {
    public /* synthetic */ Object f$0;
    public /* synthetic */ BufferedChannel f$1;
    public /* synthetic */ SelectInstance f$2;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Object obj4 = this.f$0;
        BufferedChannel bufferedChannel = this.f$1;
        SelectInstance selectInstance = this.f$2;
        int i = BufferedChannel.$r8$clinit;
        if (obj4 != BufferedChannelKt.getCHANNEL_CLOSED()) {
            OnUndeliveredElementKt.callUndeliveredElement(bufferedChannel.onUndeliveredElement, obj4, selectInstance.getContext());
        }
        return Unit.INSTANCE;
    }
}
