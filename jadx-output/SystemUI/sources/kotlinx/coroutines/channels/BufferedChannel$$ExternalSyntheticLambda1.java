package kotlinx.coroutines.channels;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class BufferedChannel$$ExternalSyntheticLambda1 implements Function3 {
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ Object f$1;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = BufferedChannel.$r8$clinit;
        OnUndeliveredElementKt.callUndeliveredElement(this.f$0, this.f$1, (CoroutineContext) obj3);
        return Unit.INSTANCE;
    }
}
