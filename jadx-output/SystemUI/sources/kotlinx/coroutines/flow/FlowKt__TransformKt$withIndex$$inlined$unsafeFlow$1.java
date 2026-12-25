package kotlinx.coroutines.flow;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Ref$IntRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_withIndex$inlined;

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                Ref$IntRef ref$IntRef = new Ref$IntRef();
                Flow flow = this.$this_withIndex$inlined;
                FlowKt__TransformKt$withIndex$1$1 flowKt__TransformKt$withIndex$1$1 = new FlowKt__TransformKt$withIndex$1$1();
                flowKt__TransformKt$withIndex$1$1.$this_flow = flowCollector;
                flowKt__TransformKt$withIndex$1$1.$index = ref$IntRef;
                VarHandle.storeStoreFence();
                Object objCollect = flow.collect(flowKt__TransformKt$withIndex$1$1, continuation);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                Flow flow2 = this.$this_withIndex$inlined;
                FlowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2 flowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2 = new FlowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2();
                flowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect2 = flow2.collect(flowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2, continuation);
                if (objCollect2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
