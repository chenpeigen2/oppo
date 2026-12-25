package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import kotlinx.coroutines.flow.internal.NullSurrogateKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FlowKt__ReduceKt$singleOrNull$$inlined$collectWhile$1 implements FlowCollector {
    public /* synthetic */ Ref$ObjectRef $result$inlined;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, kotlinx.coroutines.internal.Symbol] */
    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        Ref$ObjectRef ref$ObjectRef = this.$result$inlined;
        T t = ref$ObjectRef.element;
        ?? r1 = NullSurrogateKt.NULL;
        if (t == r1) {
            ref$ObjectRef.element = obj;
            return Unit.INSTANCE;
        }
        ref$ObjectRef.element = r1;
        throw new AbortFlowException(this);
    }
}
