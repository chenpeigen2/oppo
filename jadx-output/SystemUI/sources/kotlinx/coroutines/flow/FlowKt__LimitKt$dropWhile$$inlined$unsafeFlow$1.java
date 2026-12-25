package kotlinx.coroutines.flow;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class FlowKt__LimitKt$dropWhile$$inlined$unsafeFlow$1 implements Flow {
    public /* synthetic */ Function2 $predicate$inlined;
    public /* synthetic */ Flow $this_dropWhile$inlined;

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        Flow flow = this.$this_dropWhile$inlined;
        Function2 function2 = this.$predicate$inlined;
        FlowKt__LimitKt$dropWhile$1$1 flowKt__LimitKt$dropWhile$1$1 = new FlowKt__LimitKt$dropWhile$1$1();
        flowKt__LimitKt$dropWhile$1$1.$matched = ref$BooleanRef;
        flowKt__LimitKt$dropWhile$1$1.$this_flow = flowCollector;
        flowKt__LimitKt$dropWhile$1$1.$predicate = function2;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(flowKt__LimitKt$dropWhile$1$1, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
