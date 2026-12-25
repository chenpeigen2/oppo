package kotlinx.coroutines.flow;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Ref$IntRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class FlowKt__LimitKt$drop$$inlined$unsafeFlow$1 implements Flow {
    public /* synthetic */ int $count$inlined;
    public /* synthetic */ Flow $this_drop$inlined;

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        Flow flow = this.$this_drop$inlined;
        int i = this.$count$inlined;
        FlowKt__LimitKt$drop$2$1 flowKt__LimitKt$drop$2$1 = new FlowKt__LimitKt$drop$2$1();
        flowKt__LimitKt$drop$2$1.$skipped = ref$IntRef;
        flowKt__LimitKt$drop$2$1.$count = i;
        flowKt__LimitKt$drop$2$1.$this_flow = flowCollector;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(flowKt__LimitKt$drop$2$1, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
