package kotlinx.coroutines.flow;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class FlowKt__MergeKt$flattenConcat$$inlined$unsafeFlow$1 implements Flow {
    public /* synthetic */ Flow $this_flattenConcat$inlined;

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow flow = this.$this_flattenConcat$inlined;
        FlowKt__MergeKt$flattenConcat$1$1 flowKt__MergeKt$flattenConcat$1$1 = new FlowKt__MergeKt$flattenConcat$1$1();
        flowKt__MergeKt$flattenConcat$1$1.$this_flow = flowCollector;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(flowKt__MergeKt$flattenConcat$1$1, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
